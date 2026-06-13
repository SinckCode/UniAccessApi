# Plan: UniAccess API + Infraestructura

## Contexto

Proyecto final de iOS (UniAccess): API REST con Java/MySQL desplegada en Azure.
Todo se crea desde cero en esta carpeta. Los archivos existentes (terraform/, ansible/, peer1.conf) son solo referencia de otro proyecto.

**Fecha de entrega: 17 de junio de 2026**

---

## Estructura del proyecto (desde cero)

```
612-IncidentAPI-Infrastructure/
├── PLAN.md
├── .gitignore
├── terraform/
│   ├── providers.tf
│   ├── main.tf
│   ├── variables.tf
│   ├── terraform.tfvars
│   ├── network.tf
│   ├── compute.tf
│   ├── outputs.tf
│   ├── keys/   (uniaccess_key + .pub, generadas con ssh-keygen)
│   └── scripts/
│       └── docker-install.tpl
├── ansible/
│   ├── deploy.yml
│   ├── inventory/
│   │   └── hosts.ini
│   ├── variables/
│   │   ├── variables.yml
│   │   └── secrets.yml
│   └── roles/
│       ├── folder/tasks/main.yml
│       ├── docker-config/tasks/main.yml
│       ├── mysql/
│       │   ├── tasks/main.yml
│       │   ├── templates/docker-compose.yml.j2
│       │   ├── templates/.env.j2
│       │   └── files/init.sql
│       └── api/
│           ├── tasks/main.yml
│           ├── templates/docker-compose.yml.j2
│           └── templates/.env.j2
└── api/   (proyecto Maven)
    ├── pom.xml
    ├── Dockerfile
    └── src/main/
        ├── java/org/lasalle/uniaccess/
        │   ├── connection/ConnectionMysql.java
        │   ├── model/
        │   │   ├── Alumno.java
        │   │   ├── Profesor.java
        │   │   ├── Carrera.java
        │   │   ├── Materia.java
        │   │   ├── Directivo.java
        │   │   └── Staff.java
        │   ├── controller/
        │   │   ├── ControllerAlumno.java
        │   │   ├── ControllerProfesor.java
        │   │   ├── ControllerCarrera.java
        │   │   ├── ControllerMateria.java
        │   │   ├── ControllerDirectivo.java
        │   │   └── ControllerStaff.java
        │   └── rest/
        │       ├── RestAlumno.java
        │       ├── RestProfesor.java
        │       ├── RestCarrera.java
        │       ├── RestMateria.java
        │       ├── RestDirectivo.java
        │       └── RestStaff.java
        └── webapp/WEB-INF/web.xml
```

**~41 archivos en total**

---

## Decisiones clave

| Decision | Eleccion | Razon |
|---|---|---|
| Build tool Java | **Maven** | Dockerfile limpio con multi-stage build, dependencias declarativas |
| Framework REST | **Jersey (JAX-RS)** | Mismo patron que ya conocen de clase |
| JSON | **Gson** | Mismo que usaron en PruebaRest-612 |
| BD | **MySQL 8.0** | Requisito de la rubrica |
| Servidor app | **Tomcat 10.1** | Compatible con Jakarta EE / Jersey 4 |
| Nube | **Azure** | Misma suscripcion que ya tienen |
| Puerto API | **8080** | Puerto default de Tomcat |
| MySQL expuesto | **No** | Solo accesible via red Docker interna |
| WireGuard | **No incluir** | No es requisito, simplifica el proyecto |
| Redis | **No incluir** | No hay requisito de cache |
| Persistencia | Docker volumes en la VM | Datos sobreviven reinicios, pero NO terraform destroy |

---

## Parte 1: API Java (Maven + Jersey + Gson + MySQL)

### pom.xml - Dependencias
- `jersey-container-servlet` 4.0.0
- `jersey-hk2` 4.0.0
- `gson` 2.11.0
- `mysql-connector-j` 8.0.33
- Packaging: `war`, nombre final: `uniaccess-api`

### ConnectionMysql.java
Lee credenciales de **variables de entorno** (no hardcodeadas):
```java
String host = System.getenv("DB_HOST");       // "MySQL" (nombre contenedor Docker)
String port = System.getenv("DB_PORT");       // "3306"
String dbName = System.getenv("DB_NAME");     // "uniaccessdb"
String user = System.getenv("DB_USER");
String password = System.getenv("DB_PASSWORD");
```

### web.xml
Jersey ServletContainer mapeado a `/api/*`, paquete `org.lasalle.uniaccess.rest`

### 6 Entidades - CRUD completo (30 endpoints)

Cada entidad: Model (POJO) + Controller (JDBC) + Rest (JAX-RS)

| Entidad | Endpoints |
|---|---|
| Carreras | `GET /api/carreras/getAll`, `GET /api/carreras/get/{id}`, `POST /api/carreras/save`, `PUT /api/carreras/update`, `DELETE /api/carreras/delete/{id}` |
| Profesores | Mismo patron con `/api/profesores/...` |
| Alumnos | Mismo patron con `/api/alumnos/...` |
| Materias | Mismo patron con `/api/materias/...` |
| Directivos | Mismo patron con `/api/directivos/...` |
| Staff | Mismo patron con `/api/staff/...` |

### Orden de implementacion (por dependencias FK)
1. Carreras (sin FK)
2. Profesores (sin FK)
3. Directivos (sin FK)
4. Staff (sin FK)
5. Alumnos (FK -> carreras)
6. Materias (FK -> carreras, profesores)

### Dockerfile (multi-stage)
```
Stage 1: maven:3.9-eclipse-temurin-21 -> mvn package -> WAR
Stage 2: tomcat:10.1-jdk21 -> deploy ROOT.war -> puerto 8080
```

---

## Parte 2: Terraform (Azure)

### Recursos a crear
- Resource Group: `612-uniaccess-rg-dev`
- Virtual Network: `10.0.0.0/16`
- Subnet: `10.0.2.0/24`
- Public IP: estatica
- NIC
- Security Group: puertos 22 (SSH), 80 (HTTP), 443 (HTTPS), 8080 (API)
- VM Linux: Ubuntu 22.04 LTS, `Standard_D2alds_v7`, SSH key
- Cloud-init script: instala Docker + Docker Compose

### Outputs
- `ip`: IP publica de la VM

---

## Parte 3: Ansible

### Playbook (deploy.yml)
4 roles en orden: `folder` -> `docker-config` -> `mysql` -> `api`

### Role: folder
Crear: `/containers/mysql`, `/containers/api`

### Role: docker-config
Crear red Docker bridge `api-network`

### Role: mysql
- Imagen: `mysql:8.0`
- Container name: `MySQL`
- BD: `uniaccessdb`
- Sin puertos expuestos al exterior
- Volume: `./data:/var/lib/mysql` (persistencia)
- Mount: `./init:/docker-entrypoint-initdb.d` (schema auto en primer arranque)
- Red: `api-network`

### Role: api
1. Copiar codigo fuente `api/` a `/containers/api/source/`
2. Build Docker image: `docker build -t uniaccess-api:latest`
3. Arrancar con docker-compose
4. Puerto: `8080:8080`
5. Env vars: `DB_HOST=MySQL`, `DB_PORT=3306`, `DB_NAME=uniaccessdb`, etc.
6. Red: `api-network`

### init.sql (6 tablas, orden por FK)
1. `carreras` (id_carrera PK, nombre, descripcion, duracion_semestres, facultad)
2. `profesores` (id_profesor PK, nombre, apellido_paterno, apellido_materno, correo, telefono, especialidad, estatus)
3. `directivos` (id_directivo PK, nombre, apellido_paterno, apellido_materno, puesto, correo, telefono)
4. `staff` (id_staff PK, nombre, apellido_paterno, apellido_materno, area, puesto, correo, telefono)
5. `alumnos` (id_alumno PK, ..., id_carrera FK -> carreras)
6. `materias` (id_materia PK, ..., id_carrera FK -> carreras, id_profesor FK -> profesores)

---

## Flujo de despliegue

```bash
# 1. Generar llaves SSH (una sola vez)
cd terraform/keys && ssh-keygen -t rsa -b 4096 -f uniaccess_key -N ""

# 2. Crear infraestructura en Azure
cd terraform && terraform init && terraform apply
# Anotar la IP del output

# 3. Actualizar inventory con la IP
# Editar ansible/inventory/hosts.ini con la nueva IP

# 4. Esperar ~2-3 min (cloud-init instala Docker en la VM)

# 5. Desplegar con Ansible
cd ansible && ansible-playbook deploy.yml -i inventory/hosts.ini

# 6. Verificar
curl http://<IP>:8080/api/carreras/getAll   # -> []
```

## Destruir y recrear
```bash
terraform destroy   # Borra TODO (VM, IP, red, datos)
terraform apply     # Crea todo nuevo con IP nueva
# Actualizar hosts.ini
ansible-playbook deploy.yml -i inventory/hosts.ini
```

**Nota:** Los datos se pierden con `terraform destroy` (los volumes Docker viven en el disco de la VM). El `init.sql` recrea el schema vacio automaticamente.

---

## Verificacion

1. `terraform apply` exitoso, IP publica asignada
2. SSH funciona: `ssh -i keys/uniaccess_key adminuser@<IP>`
3. `ansible-playbook` sin errores
4. `curl http://<IP>:8080/api/carreras/getAll` -> `[]`
5. POST para crear registro, luego GET para confirmar persistencia
6. Reiniciar VM -> datos siguen ahi
7. `terraform destroy` exitoso
