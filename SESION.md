# UniAccess API - Sesion de Desarrollo

## Fecha: 2 de junio de 2026

---

## Proyecto

Proyecto final de la materia Desarrollo Movil iOS, grupo 612, Universidad La Salle Bajio.

**Equipo:**
- Giorgio Lissandro Tellez Barron
- Angel David Onesto Frias
- Samuel Yoshua Guzman Gutierres
- Guillermo Hernandez Perez

**Fecha de entrega:** 17 de junio de 2026

---

## Rubrica (10 pts)

| Criterio | Pts |
|---|---|
| Trabajo en equipo | 1 |
| Despliegue en la nube (AWS, Azure, etc.) | 1 |
| Formularios con operaciones CRUD (minimo 6) | 3 |
| API REST con Java y MySQL (6 tablas minimo) | 3 |
| Documentacion (prototipos, problematica, guia de estilo, repo) | 1 |
| Presentacion ejecutiva (no mezclilla ni tenis) | 1 |

---

## Lo que se hizo en esta sesion

### 1. Analisis
- Se analizo la rubrica del proyecto (`ProyectoFinalSwiftUI2026_612.pdf`)
- Se analizo la propuesta del equipo (`IOs Proyecto (1).pdf`) — app "UniAccess", portal academico
- Se analizo el proyecto Java de referencia en `PARCIAL1/PruebaRest-612` (Jersey + Gson + MySQL, solo tenia 1 tabla con Create y Read)
- Se analizo el proyecto de infraestructura de referencia en `GEO_REFERENCIADOS/PARCIAL3/612-IncidentAPI-Infrastructure` (Terraform + Ansible en Azure con PostgreSQL, Redis, WireGuard)

### 2. API Java creada desde cero
- **Tecnologias:** Maven, Jersey 4.0.0 (JAX-RS), Gson 2.11.0, MySQL Connector 8.0.33, Tomcat 10.1
- **Paquete:** `org.lasalle.uniaccess`
- **Arquitectura:** 3 capas (model / controller / rest)
- **6 entidades con CRUD completo (30 endpoints):**

| Entidad | Tabla MySQL | Endpoints |
|---|---|---|
| Carrera | carreras | GET getAll, GET get/{id}, POST save, PUT update, DELETE delete/{id} |
| Profesor | profesores | mismos 5 |
| Directivo | directivos | mismos 5 |
| Staff | staff | mismos 5 |
| Alumno | alumnos (FK -> carreras) | mismos 5 |
| Materia | materias (FK -> carreras, profesores) | mismos 5 |

- **ConnectionMysql.java** lee credenciales de variables de entorno (DB_HOST, DB_PORT, DB_NAME, DB_USER, DB_PASSWORD)
- **Dockerfile** multi-stage: maven build -> tomcat deploy como ROOT.war en puerto 8080

### 3. Terraform creado desde cero
- **Proveedor:** Azure (azurerm 4.70.0)
- **Suscripcion:** 874e92ec-5b5a-41ec-a527-3f07919d17da
- **Recursos creados:**
  - Resource Group: `612-uniaccess-rg-dev`
  - VNet: `10.0.0.0/16`, Subnet: `10.0.2.0/24`
  - IP publica estatica
  - Security Group: puertos 22 (SSH), 80 (HTTP), 443 (HTTPS), 8080 (API)
  - VM Linux: Ubuntu 22.04 LTS, `Standard_D2alds_v7`, SSH key
  - Cloud-init: instala Docker + Docker Compose
- **SSH Keys** generadas en `terraform/keys/uniaccess_key`

### 4. Ansible creado desde cero
- **4 roles:** folder, docker-config, mysql, api
- **MySQL 8.0** en Docker, BD `uniaccessdb`, sin puerto expuesto al exterior (solo red Docker interna)
- **init.sql** crea las 6 tablas con foreign keys en orden correcto
- **API** se copia a la VM, se buildea la imagen Docker ahi, se levanta con docker-compose
- Red Docker compartida `api-network` conecta ambos contenedores
- Se ejecuto desde WSL (Ubuntu-22.04) porque Ansible no esta en Windows nativo
- Key SSH se copio a `~/.uniaccess_key` en WSL con permisos 600

### 5. Despliegue exitoso
- `terraform apply` -> 8 recursos creados
- `ansible-playbook deploy.yml` -> ok=16, changed=15, failed=0
- API respondiendo en `http://4.154.190.50:8080/api/`

---

## Estado actual

### API online: `http://4.154.190.50:8080/api/`

Endpoints disponibles:
```
GET    http://4.154.190.50:8080/api/carreras/getAll
GET    http://4.154.190.50:8080/api/carreras/get/{id}
POST   http://4.154.190.50:8080/api/carreras/save
PUT    http://4.154.190.50:8080/api/carreras/update
DELETE http://4.154.190.50:8080/api/carreras/delete/{id}

(mismos para: profesores, alumnos, materias, directivos, staff)
```

### CRUD verificado con carreras:
- POST save -> creo registro con id=1
- GET get/1 -> devolvio el registro
- GET getAll -> devolvio lista con 1 elemento
- PUT update -> actualizo nombre y descripcion
- DELETE delete/1 -> elimino el registro
- GET getAll -> devolvio lista vacia

---

## Estructura de archivos

```
E:\Universidad\SEMESTRE6\DESARROLLO_MOVIL_IOS\PARCIAL3\
├── .gitignore
├── PLAN.md
├── SESION.md
├── terraform/
│   ├── providers.tf
│   ├── main.tf
│   ├── variables.tf
│   ├── terraform.tfvars
│   ├── network.tf
│   ├── compute.tf
│   ├── outputs.tf
│   ├── keys/uniaccess_key + .pub
│   └── scripts/docker-install.tpl
├── ansible/
│   ├── deploy.yml
│   ├── inventory/hosts.ini
│   ├── variables/variables.yml
│   ├── variables/secrets.yml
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
└── api/
    ├── pom.xml
    ├── Dockerfile
    └── src/main/
        ├── java/org/lasalle/uniaccess/
        │   ├── connection/ConnectionMysql.java
        │   ├── model/        (Alumno, Carrera, Directivo, Materia, Profesor, Staff)
        │   ├── controller/   (ControllerAlumno, ..., ControllerStaff)
        │   └── rest/         (RestAlumno, ..., RestStaff)
        └── webapp/WEB-INF/web.xml
```

---

## Comandos utiles

### Destruir infraestructura
```bash
cd E:\Universidad\SEMESTRE6\DESARROLLO_MOVIL_IOS\PARCIAL3\terraform
terraform destroy -auto-approve
```

### Recrear infraestructura
```bash
# 1. Crear VM
cd E:\Universidad\SEMESTRE6\DESARROLLO_MOVIL_IOS\PARCIAL3\terraform
terraform apply -auto-approve
# Anotar la nueva IP del output

# 2. Actualizar IP en ansible/inventory/hosts.ini

# 3. Copiar key a WSL (si no esta)
wsl -d Ubuntu-22.04 -- bash -c "cp /mnt/e/Universidad/SEMESTRE6/DESARROLLO_MOVIL_IOS/PARCIAL3/terraform/keys/uniaccess_key ~/.uniaccess_key && chmod 600 ~/.uniaccess_key"

# 4. Correr Ansible desde WSL
wsl -d Ubuntu-22.04 -- bash -c "cd /mnt/e/Universidad/SEMESTRE6/DESARROLLO_MOVIL_IOS/PARCIAL3/ansible && ansible-playbook deploy.yml -i inventory/hosts.ini"
```

### SSH a la VM
```bash
ssh -i terraform/keys/uniaccess_key adminuser@4.154.190.50
```

### Probar endpoints
```bash
# GET todos
curl http://4.154.190.50:8080/api/carreras/getAll

# POST crear
curl -X POST http://4.154.190.50:8080/api/carreras/save \
  -H "Content-Type: application/json" \
  -d '{"nombre":"Ingenieria en Sistemas","descripcion":"ISC","duracionSemestres":9,"facultad":"Ingenieria"}'

# GET por ID
curl http://4.154.190.50:8080/api/carreras/get/1

# PUT actualizar
curl -X PUT http://4.154.190.50:8080/api/carreras/update \
  -H "Content-Type: application/json" \
  -d '{"idCarrera":1,"nombre":"ISC Actualizado","descripcion":"Actualizado","duracionSemestres":10,"facultad":"Ingenieria"}'

# DELETE eliminar
curl -X DELETE http://4.154.190.50:8080/api/carreras/delete/1
```

---

## Pendientes para completar la rubrica

| Pendiente | Pts | Estado |
|---|---|---|
| App SwiftUI (6+ vistas, componentes, navegacion, controles) | - | Falta |
| Conectar SwiftUI con la API REST | - | Falta |
| Documentacion (prototipos Figma, problematica, guia estilo, repo) | 1 | Parcial (tienen Figma) |
| Presentacion ejecutiva | 1 | Falta |
| Subir proyecto a repositorio Git | - | Falta |

---

## Notas tecnicas

- Ansible se ejecuta desde **WSL Ubuntu-22.04**, no desde Windows nativo
- La key SSH se copia a `~/.uniaccess_key` en WSL con `chmod 600` porque NTFS no soporta permisos Unix
- MySQL NO esta expuesto al exterior (no hay puerto 3306 en el Security Group), solo accesible via la red Docker interna `api-network`
- Los datos persisten entre reinicios de contenedores/VM, pero **se pierden con `terraform destroy`** (los volumes estan en el disco de la VM)
- El `init.sql` recrea el schema vacio automaticamente en cada despliegue nuevo
