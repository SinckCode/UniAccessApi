# UniAccess iOS App - Plan Completo para Implementacion

## Contexto del Proyecto

**Proyecto:** UniAccess - Portal de Servicios Academicos
**Materia:** Desarrollo Movil iOS, grupo 612, Universidad La Salle Bajio
**Fecha de entrega:** 17 de junio de 2026
**Equipo:** Giorgio Tellez, Angel Onesto, Samuel Guzman, Guillermo Hernandez

**Que es UniAccess:** Una app iOS (SwiftUI) que funciona como portal academico institucional. Permite a alumnos, profesores, directivos y staff acceder a informacion academica. La app consume una API REST ya desplegada en Azure.

---

## API REST (Ya Construida y Desplegada)

### Base URL
```
http://<IP_DEL_SERVIDOR>:8080/api
```
> La IP cambia cada vez que se recrea la infraestructura con Terraform. Debe ser configurable en la app.

### 6 Entidades con CRUD Completo (30 endpoints)

Cada entidad tiene 5 endpoints con el mismo patron:

| Metodo | Ruta | Descripcion |
|--------|------|-------------|
| GET | `/{entidad}/getAll` | Obtener todos los registros |
| GET | `/{entidad}/get/{id}` | Obtener un registro por ID |
| POST | `/{entidad}/save` | Crear un nuevo registro |
| PUT | `/{entidad}/update` | Actualizar un registro existente |
| DELETE | `/{entidad}/delete/{id}` | Eliminar un registro por ID |

Las 6 entidades son: `carreras`, `profesores`, `alumnos`, `materias`, `directivos`, `staff`

### Modelos de Datos (campos exactos del JSON)

#### Carrera
```json
{
  "idCarrera": 1,
  "nombre": "Ingenieria en Sistemas",
  "descripcion": "ISC",
  "duracionSemestres": 9,
  "facultad": "Ingenieria"
}
```

#### Profesor
```json
{
  "idProfesor": 1,
  "nombre": "Roberto",
  "apellidoPaterno": "Almanza",
  "apellidoMaterno": "Garcia",
  "correo": "r.almanza@uniaccess.edu",
  "telefono": "5555001234",
  "especialidad": "Ingenieria Civil",
  "estatus": "activo"
}
```

#### Alumno (FK: idCarrera -> carreras)
```json
{
  "idAlumno": 1,
  "nombre": "Alejandro",
  "apellidoPaterno": "Mendoza",
  "apellidoMaterno": "Ruiz",
  "matricula": "202104593",
  "correo": "a.mendoza@uniaccess.edu",
  "telefono": "5512345678",
  "semestre": 6,
  "idCarrera": 1,
  "fechaIngreso": "2021-08-15",
  "estatus": "activo"
}
```

#### Materia (FK: idCarrera -> carreras, idProfesor -> profesores)
```json
{
  "idMateria": 1,
  "nombre": "Calculo Integral",
  "clave": "MAT-201",
  "creditos": 8,
  "semestre": 3,
  "idCarrera": 1,
  "idProfesor": 1
}
```

#### Directivo
```json
{
  "idDirectivo": 1,
  "nombre": "Carlos",
  "apellidoPaterno": "Lopez",
  "apellidoMaterno": "Fernandez",
  "puesto": "Director de Facultad",
  "correo": "c.lopez@uniaccess.edu",
  "telefono": "5555004321"
}
```

#### Staff
```json
{
  "idStaff": 1,
  "nombre": "Maria",
  "apellidoPaterno": "Gonzalez",
  "apellidoMaterno": "Perez",
  "area": "Servicios Escolares",
  "puesto": "Coordinadora",
  "correo": "m.gonzalez@uniaccess.edu",
  "telefono": "5555009876"
}
```

### Notas sobre la API
- Content-Type: `application/json`
- Los endpoints POST (`save`) y PUT (`update`) reciben el JSON en el body
- Para `update`, el JSON DEBE incluir el campo ID (idCarrera, idAlumno, etc.)
- Para `delete`, el ID va en la URL: `/delete/{id}`
- `getAll` devuelve un array JSON (puede ser `[]` si no hay registros)
- `get/{id}` devuelve un objeto JSON unico
- No hay autenticacion (no hay login endpoint en la API)
- Los campos nullable pueden omitirse o enviarse como null

---

## Requerimientos de la Rubrica (OBLIGATORIOS)

### A. Estructura y Navegacion
- [ ] **NavigationView/NavigationStack** con al menos **6 vistas principales** interconectadas
- [ ] **Pantalla de detalle** accesible desde una lista principal
- [ ] **Flujo modal** (sheet) para agregar un nuevo registro

### B. Componentes y Reutilizacion
- [ ] Al menos **3 componentes SwiftUI personalizados y reutilizables** (ej: CardView, InputTextField, PrimaryButton)
- [ ] Uso de **Text**, **Image**
- [ ] Al menos **4 tipos de control** diferentes: **TextField**, **Button**, **Toggle**, **Picker**

### C. Diseno y Maquetacion
- [ ] Uso de **VStack**, **HStack**, **ZStack** para layouts complejos
- [ ] Al menos una **List** o **ScrollView** para colecciones de datos

### D. Gestion de Datos
- [ ] Uso de **@State** para estado local
- [ ] Consumo de **API REST** para almacenamiento remoto
- [ ] (Opcional) SwiftData para configuraciones locales

### E. Rubrica de Calificacion
| Criterio | Pts |
|----------|-----|
| Formularios con operaciones CRUD (minimo 6) | 3 |
| Documentacion | 1 |
| Presentacion ejecutiva | 1 |
| *(API REST + despliegue ya estan hechos = 4 pts)* | - |

**Lo que falta construir es la app iOS (3 pts por los 6 formularios CRUD) y conectarla con la API.**

---

## Arquitectura de la App

### Patron: MVVM (Model-View-ViewModel)

```
UniAccess/
├── UniAccessApp.swift              # Entry point
├── Config/
│   └── APIConfig.swift             # Base URL configurable
├── Models/
│   ├── Carrera.swift
│   ├── Profesor.swift
│   ├── Alumno.swift
│   ├── Materia.swift
│   ├── Directivo.swift
│   └── Staff.swift
├── Services/
│   ├── APIService.swift            # Cliente HTTP generico (GET, POST, PUT, DELETE)
│   ├── CarreraService.swift
│   ├── ProfesorService.swift
│   ├── AlumnoService.swift
│   ├── MateriaService.swift
│   ├── DirectivoService.swift
│   └── StaffService.swift
├── ViewModels/
│   ├── CarreraViewModel.swift
│   ├── ProfesorViewModel.swift
│   ├── AlumnoViewModel.swift
│   ├── MateriaViewModel.swift
│   ├── DirectivoViewModel.swift
│   └── StaffViewModel.swift
├── Views/
│   ├── Main/
│   │   ├── SplashView.swift
│   │   ├── LoginView.swift
│   │   └── MainTabView.swift
│   ├── Dashboard/
│   │   └── DashboardView.swift
│   ├── Carreras/
│   │   ├── CarreraListView.swift
│   │   ├── CarreraDetailView.swift
│   │   └── CarreraFormView.swift   # Crear/Editar (modal sheet)
│   ├── Profesores/
│   │   ├── ProfesorListView.swift
│   │   ├── ProfesorDetailView.swift
│   │   └── ProfesorFormView.swift
│   ├── Alumnos/
│   │   ├── AlumnoListView.swift
│   │   ├── AlumnoDetailView.swift
│   │   └── AlumnoFormView.swift
│   ├── Materias/
│   │   ├── MateriaListView.swift
│   │   ├── MateriaDetailView.swift
│   │   └── MateriaFormView.swift
│   ├── Directivos/
│   │   ├── DirectivoListView.swift
│   │   ├── DirectivoDetailView.swift
│   │   └── DirectivoFormView.swift
│   ├── Staff/
│   │   ├── StaffListView.swift
│   │   ├── StaffDetailView.swift
│   │   └── StaffFormView.swift
│   └── Settings/
│       └── SettingsView.swift
├── Components/                     # 3+ componentes reutilizables
│   ├── CardView.swift
│   ├── StyledTextField.swift
│   ├── PrimaryButton.swift
│   ├── StatCard.swift
│   └── StatusBadge.swift
└── Assets.xcassets/
    └── (colores, iconos, logo)
```

---

## Modelos Swift (Codable)

Cada modelo debe conformar `Codable` e `Identifiable` para uso con SwiftUI:

```swift
struct Carrera: Codable, Identifiable {
    var id: Int { idCarrera }
    var idCarrera: Int?
    var nombre: String
    var descripcion: String
    var duracionSemestres: Int
    var facultad: String
}

struct Profesor: Codable, Identifiable {
    var id: Int { idProfesor }
    var idProfesor: Int?
    var nombre: String
    var apellidoPaterno: String
    var apellidoMaterno: String?
    var correo: String
    var telefono: String?
    var especialidad: String?
    var estatus: String?
}

struct Alumno: Codable, Identifiable {
    var id: Int { idAlumno }
    var idAlumno: Int?
    var nombre: String
    var apellidoPaterno: String
    var apellidoMaterno: String?
    var matricula: String
    var correo: String
    var telefono: String?
    var semestre: Int
    var idCarrera: Int
    var fechaIngreso: String
    var estatus: String?
}

struct Materia: Codable, Identifiable {
    var id: Int { idMateria }
    var idMateria: Int?
    var nombre: String
    var clave: String
    var creditos: Int
    var semestre: Int
    var idCarrera: Int
    var idProfesor: Int
}

struct Directivo: Codable, Identifiable {
    var id: Int { idDirectivo }
    var idDirectivo: Int?
    var nombre: String
    var apellidoPaterno: String
    var apellidoMaterno: String?
    var puesto: String
    var correo: String
    var telefono: String?
}

struct Staff: Codable, Identifiable {
    var id: Int { idStaff }
    var idStaff: Int?
    var nombre: String
    var apellidoPaterno: String
    var apellidoMaterno: String?
    var area: String
    var puesto: String
    var correo: String
    var telefono: String?
}
```

> **IMPORTANTE:** Los campos `id*` (idCarrera, idAlumno, etc.) deben ser opcionales (`Int?`) para las operaciones de creacion (POST), ya que la BD asigna el ID con AUTO_INCREMENT. Para update (PUT) el ID es obligatorio.

---

## Servicio API (Capa de Red)

### APIConfig.swift
```swift
struct APIConfig {
    // CAMBIAR esta IP cada vez que se recree la infraestructura
    static let baseURL = "http://4.154.190.50:8080/api"
}
```

### APIService.swift (Cliente HTTP Generico)
Implementar un servicio generico con `URLSession` y `async/await`:

```swift
class APIService {
    static let shared = APIService()

    func getAll<T: Codable>(endpoint: String) async throws -> [T]
    func getById<T: Codable>(endpoint: String, id: Int) async throws -> T
    func save<T: Codable>(endpoint: String, body: T) async throws
    func update<T: Codable>(endpoint: String, body: T) async throws
    func delete(endpoint: String, id: Int) async throws
}
```

Cada entidad tiene su propio Service que usa APIService internamente:
```swift
class CarreraService {
    private let endpoint = "carreras"

    func getAll() async throws -> [Carrera]
    func getById(id: Int) async throws -> Carrera
    func save(_ carrera: Carrera) async throws
    func update(_ carrera: Carrera) async throws
    func delete(id: Int) async throws
}
```

> **Info.plist:** Se requiere configurar `App Transport Security Settings` > `Allow Arbitrary Loads = YES` porque la API usa HTTP (no HTTPS).

---

## ViewModels (ObservableObject)

Cada entidad tiene un ViewModel que maneja el estado:

```swift
@MainActor
class CarreraViewModel: ObservableObject {
    @Published var carreras: [Carrera] = []
    @Published var isLoading = false
    @Published var errorMessage: String?
    @Published var showError = false

    private let service = CarreraService()

    func fetchAll() async { ... }
    func save(_ carrera: Carrera) async { ... }
    func update(_ carrera: Carrera) async { ... }
    func delete(id: Int) async { ... }
}
```

---

## Diseno Visual y Paleta de Colores

### Colores (extraidos de los disenos Figma)
| Nombre | Hex | Uso |
|--------|-----|-----|
| Primary Dark Blue | `#1B2A4A` | Headers, textos principales, barra superior |
| Primary Green | `#2E7D32` | Botones primarios, badges "Aprobado", acentos |
| Teal/Accent | `#00897B` | Cards secundarias, iconos |
| Background | `#F5F5F7` | Fondo general de la app |
| Card White | `#FFFFFF` | Fondo de tarjetas |
| Text Primary | `#1A1A1A` | Texto principal |
| Text Secondary | `#6B7280` | Subtitulos, texto gris |
| Danger Red | `#D32F2F` | Badges urgentes, errores, eliminar |
| Warning Amber | `#F9A825` | Alertas, "En curso" |

### Tipografia
- Titulos grandes: `.largeTitle` bold
- Titulos de seccion: `.title2` o `.title3` bold
- Body: `.body` regular
- Captions: `.caption` color gris

### Iconos
Usar SF Symbols nativos de iOS:
- `house.fill` - Inicio
- `calendar` - Horario
- `doc.text.fill` - Notas
- `bell.fill` - Avisos
- `person.fill` - Perfil
- `magnifyingglass` - Buscar
- `plus` - Agregar
- `pencil` - Editar
- `trash` - Eliminar
- `graduationcap.fill` - Carrera
- `person.3.fill` - Alumnos
- `person.text.rectangle` - Profesores
- `briefcase.fill` - Staff/Directivos
- `book.fill` - Materias
- `gearshape.fill` - Ajustes

---

## Vistas Detalladas

### 1. SplashView
- Logo de UniAccess centrado (usar Image del asset catalog o un icono de SF Symbol `graduationcap.circle.fill`)
- Texto "UniAccess" en dark blue, bold, .largeTitle
- Subtitulo "Portal de Servicios Academicos" en gris
- Texto de version "v2.4.1" en caption abajo
- Fondo blanco/claro
- Transicion automatica a LoginView despues de 2 segundos (usar `.task` con `try await Task.sleep`)
- **Stacks:** ZStack (logo sobre fondo), VStack (logo + textos)

### 2. LoginView
- Logo UniAccess arriba
- Texto "Portal Academico Institucional"
- Campo de texto: "Matricula o Correo institucional" (TextField)
- Campo de contrasena: "Contrasena" (SecureField) con boton de ojo para mostrar/ocultar (@State toggle)
- Enlace "Olvide mi contrasena" (texto azul)
- Boton verde "Iniciar Sesion" (PrimaryButton component, ancho completo)
- Divider "O ingresa con"
- Boton secundario "Biometria / FaceID" con icono faceid
- **NOTA:** No hay API de autenticacion. El login es solo UI. Al presionar "Iniciar Sesion", navegar directamente al MainTabView. Guardar nombre de usuario en @State o @AppStorage para mostrarlo en el dashboard.
- **Controles usados:** TextField, SecureField, Button, Toggle (show/hide password)
- **Stacks:** VStack principal, HStack para divider

### 3. MainTabView
TabView con 5 tabs (como en los disenos):
```
Inicio | Horario | Notas | Avisos | Perfil
```
Cada tab tiene un icono de SF Symbols y un label.
- Inicio -> DashboardView
- Horario -> (vista placeholder o lista de materias)
- Notas -> (vista placeholder o lista de materias con info)
- Avisos -> (vista placeholder)
- Perfil -> ProfileMenuView (lleva a los CRUD)

> **Importante:** Los 6 CRUD (carreras, profesores, alumnos, materias, directivos, staff) se acceden desde el tab "Perfil" o desde un menu de administracion dentro del Dashboard, NO cada uno en un tab separado.

### 4. DashboardView (Tab Inicio)
- Saludo: "Hola, {nombre}" con la fecha actual
- Card principal: "Gestion Academica" con icono, color dark blue (StatCard component)
- Grid de 2 columnas con accesos rapidos (CardView components):
  - Carreras (graduationcap.fill)
  - Profesores (person.text.rectangle)
  - Alumnos (person.3.fill)
  - Materias (book.fill)
  - Directivos (briefcase.fill)
  - Staff (wrench.and.screwdriver.fill)
- Cada card navega a la ListView correspondiente usando NavigationLink
- **Stacks:** VStack, LazyVGrid(columns: 2), HStack dentro de cards
- **Componentes reutilizados:** CardView, StatCard

### 5-10. Vistas CRUD (x6 entidades - PATRON IDENTICO)

Cada entidad tiene 3 vistas con el mismo patron:

#### EntityListView (Lista principal)
- NavigationStack con titulo de la entidad
- Barra de busqueda (searchable modifier)
- Boton "+" en la toolbar para agregar (abre FormView como sheet modal)
- List con ForEach mostrando cada registro en un CardView
- Cada fila es un NavigationLink al DetailView
- Swipe action para eliminar (.swipeActions con boton rojo "Eliminar")
- Pull to refresh (.refreshable)
- Estado de carga (ProgressView)
- Estado vacio (texto "No hay registros")
- **Componentes:** CardView para cada fila
- **Stacks:** VStack dentro de cada card, HStack para campos en linea

#### EntityDetailView (Detalle)
- ScrollView con la informacion completa del registro
- Campos mostrados en secciones con labels en gris y valores en negro
- Boton "Editar" en la toolbar (abre FormView como sheet con datos precargados)
- Boton "Eliminar" al final (con confirmacion alert)
- Para Alumno: mostrar nombre de la carrera (no solo el ID)
- Para Materia: mostrar nombre de carrera y profesor
- **Stacks:** VStack principal, HStack para label-valor, dividers entre secciones

#### EntityFormView (Crear/Editar - MODAL SHEET)
- Usado tanto para crear como para editar (recibe entidad opcional)
- Form con Sections agrupando campos
- Campos con TextField para texto, Picker para selecciones (ej: carrera en alumno, profesor en materia), Toggle para estatus
- Boton "Guardar" (PrimaryButton) que llama save o update segun corresponda
- Boton "Cancelar" en la toolbar
- Validacion basica: campos obligatorios no vacios
- **Controles usados:** TextField, Picker, Toggle, Button, SecureField (donde aplique)

### Campos por formulario:

#### CarreraFormView
| Campo | Control | Requerido |
|-------|---------|-----------|
| Nombre | TextField | Si |
| Descripcion | TextField (multiline) | Si |
| Duracion (semestres) | Picker (1-12) o Stepper | Si |
| Facultad | TextField | Si |

#### ProfesorFormView
| Campo | Control | Requerido |
|-------|---------|-----------|
| Nombre | TextField | Si |
| Apellido Paterno | TextField | Si |
| Apellido Materno | TextField | No |
| Correo | TextField (.emailAddress) | Si |
| Telefono | TextField (.phonePad) | No |
| Especialidad | TextField | No |
| Estatus | Toggle (activo/inactivo) | Si |

#### AlumnoFormView
| Campo | Control | Requerido |
|-------|---------|-----------|
| Nombre | TextField | Si |
| Apellido Paterno | TextField | Si |
| Apellido Materno | TextField | No |
| Matricula | TextField | Si |
| Correo | TextField (.emailAddress) | Si |
| Telefono | TextField (.phonePad) | No |
| Semestre | Picker (1-12) | Si |
| Carrera | Picker (datos del API /carreras/getAll) | Si |
| Fecha de Ingreso | DatePicker | Si |
| Estatus | Toggle (activo/inactivo) | Si |

#### MateriaFormView
| Campo | Control | Requerido |
|-------|---------|-----------|
| Nombre | TextField | Si |
| Clave | TextField | Si |
| Creditos | Picker (1-12) o Stepper | Si |
| Semestre | Picker (1-12) | Si |
| Carrera | Picker (datos del API) | Si |
| Profesor | Picker (datos del API) | Si |

#### DirectivoFormView
| Campo | Control | Requerido |
|-------|---------|-----------|
| Nombre | TextField | Si |
| Apellido Paterno | TextField | Si |
| Apellido Materno | TextField | No |
| Puesto | TextField | Si |
| Correo | TextField (.emailAddress) | Si |
| Telefono | TextField (.phonePad) | No |

#### StaffFormView
| Campo | Control | Requerido |
|-------|---------|-----------|
| Nombre | TextField | Si |
| Apellido Paterno | TextField | Si |
| Apellido Materno | TextField | No |
| Area | TextField | Si |
| Puesto | TextField | Si |
| Correo | TextField (.emailAddress) | Si |
| Telefono | TextField (.phonePad) | No |

### 11. SettingsView (desde Perfil)
- Lista de opciones: Cuenta, Notificaciones, Privacidad
- Seccion Accesibilidad: Tamano de texto (Picker), Contraste (Picker)
- Idioma: Picker (Espanol)
- Boton "Cerrar Sesion" (rojo, navega de regreso a LoginView)
- Version de la app al fondo: "v2.4.1"

---

## Componentes Reutilizables (minimo 3, se proponen 5)

### 1. CardView
Tarjeta blanca con sombra ligera y esquinas redondeadas. Recibe contenido generico via `@ViewBuilder`:
```swift
struct CardView<Content: View>: View {
    let content: Content
    init(@ViewBuilder content: () -> Content) {
        self.content = content()
    }
    var body: some View {
        VStack(alignment: .leading) { content }
            .padding()
            .background(Color.white)
            .cornerRadius(12)
            .shadow(color: .black.opacity(0.05), radius: 5, y: 2)
    }
}
```
**Uso:** En todas las ListViews, en el Dashboard, en DetailViews.

### 2. StyledTextField
Campo de texto estilizado con label, placeholder e icono:
```swift
struct StyledTextField: View {
    let label: String
    let placeholder: String
    let icon: String
    @Binding var text: String
    var keyboardType: UIKeyboardType = .default
}
```
**Uso:** En todos los FormViews (6 formularios x multiples campos = ~30 usos).

### 3. PrimaryButton
Boton verde ancho con texto blanco, esquinas redondeadas:
```swift
struct PrimaryButton: View {
    let title: String
    let action: () -> Void
    var isLoading: Bool = false
}
```
**Uso:** LoginView ("Iniciar Sesion"), todos los FormViews ("Guardar"), acciones principales.

### 4. StatCard
Tarjeta con icono, valor numerico grande y label pequeno (como las del dashboard):
```swift
struct StatCard: View {
    let icon: String
    let value: String
    let label: String
    let color: Color
}
```
**Uso:** DashboardView (grid de accesos rapidos), podria usarse en DetailViews.

### 5. StatusBadge
Chip/badge de estado con color segun el valor:
```swift
struct StatusBadge: View {
    let text: String
    let color: Color // verde=activo, rojo=inactivo, amarillo=en curso
}
```
**Uso:** En ListViews y DetailViews para mostrar estatus de alumnos, profesores.

---

## Flujo de Navegacion

```
SplashView (2s)
  └─> LoginView
        └─> MainTabView
              ├─ Tab 1: DashboardView
              │    ├─> CarreraListView -> CarreraDetailView
              │    │                       └─> CarreraFormView (sheet, editar)
              │    │    └─> CarreraFormView (sheet, crear)
              │    ├─> ProfesorListView -> ProfesorDetailView
              │    │    └─> ProfesorFormView (sheet)
              │    ├─> AlumnoListView -> AlumnoDetailView
              │    │    └─> AlumnoFormView (sheet)
              │    ├─> MateriaListView -> MateriaDetailView
              │    │    └─> MateriaFormView (sheet)
              │    ├─> DirectivoListView -> DirectivoDetailView
              │    │    └─> DirectivoFormView (sheet)
              │    └─> StaffListView -> StaffDetailView
              │         └─> StaffFormView (sheet)
              ├─ Tab 2: (Horario placeholder o MateriaListView)
              ├─ Tab 3: (Notas placeholder o AlumnoListView)
              ├─ Tab 4: (Avisos placeholder)
              └─ Tab 5: SettingsView
                         └─> Cerrar Sesion -> LoginView
```

**Total de vistas principales: 21+** (muy por encima del minimo de 6)
**Vistas con NavigationLink (detalle desde lista): 6**
**Flujos modales (sheet para crear/editar): 6**

---

## Checklist de Cumplimiento de Rubrica

### Formularios con operaciones CRUD (minimo 6) - 3 pts
- [ ] Carrera: List + Detail + Form (Create, Read, Update, Delete)
- [ ] Profesor: List + Detail + Form (Create, Read, Update, Delete)
- [ ] Alumno: List + Detail + Form (Create, Read, Update, Delete)
- [ ] Materia: List + Detail + Form (Create, Read, Update, Delete)
- [ ] Directivo: List + Detail + Form (Create, Read, Update, Delete)
- [ ] Staff: List + Detail + Form (Create, Read, Update, Delete)

### Requerimientos SwiftUI
- [ ] NavigationStack con 6+ vistas: Dashboard + 6 ListViews + 6 DetailViews + Settings = 14+
- [ ] Pantalla de detalle desde lista: 6 DetailViews accesibles via NavigationLink
- [ ] Flujo modal: 6 FormViews presentados como .sheet()
- [ ] 3+ componentes reutilizables: CardView, StyledTextField, PrimaryButton, StatCard, StatusBadge
- [ ] TextField: en LoginView, en todos los FormViews, searchable
- [ ] Button: en todos lados (guardar, eliminar, navegacion)
- [ ] Toggle: estatus activo/inactivo en ProfesorForm, AlumnoForm; show password en Login
- [ ] Picker: semestre, carrera, profesor en FormViews; opciones en Settings
- [ ] VStack/HStack/ZStack: en todos los layouts
- [ ] List o ScrollView: en todas las ListViews y DetailViews
- [ ] @State: en FormViews (campos), en LoginView (credenciales)
- [ ] @ObservableObject / @StateObject: en ViewModels
- [ ] API REST: consumo de los 30 endpoints

---

## Instrucciones de Implementacion

### Orden recomendado de implementacion:

1. **Crear el proyecto Xcode** (iOS App, SwiftUI, nombre: UniAccess)
2. **Config/APIConfig.swift** - URL base
3. **Models/** - Los 6 modelos Codable
4. **Services/APIService.swift** - Cliente HTTP generico
5. **Services/** - Los 6 servicios especificos
6. **Components/** - CardView, StyledTextField, PrimaryButton, StatCard, StatusBadge
7. **ViewModels/** - Los 6 ViewModels
8. **Views/Main/** - SplashView, LoginView, MainTabView
9. **Views/Dashboard/** - DashboardView
10. **Views/Carreras/** - ListCarreraView, CarreraDetailView, CarreraFormView (primera entidad completa como referencia)
11. **Replicar el patron** para las otras 5 entidades
12. **Views/Settings/** - SettingsView
13. **Info.plist** - Allow Arbitrary Loads
14. **Assets** - Colores custom, logo

### Notas tecnicas importantes:

1. **HTTP en vez de HTTPS:** Agregar en Info.plist:
   ```xml
   <key>NSAppTransportSecurity</key>
   <dict>
       <key>NSAllowsArbitraryLoads</key>
       <true/>
   </dict>
   ```

2. **Async/await:** Usar `Task { }` en los view lifecycle (`.task`, `.refreshable`, button actions) para llamar funciones async del ViewModel.

3. **@MainActor:** Marcar los ViewModels con `@MainActor` para que las actualizaciones de `@Published` ocurran en el hilo principal.

4. **Picker con datos del API:** Para AlumnoFormView y MateriaFormView, cargar la lista de carreras/profesores al aparecer el form (`.task`) para poblar los Pickers.

5. **Manejo de errores:** Mostrar alerts con el mensaje de error cuando falle una llamada al API.

6. **ID opcional en creacion:** Al crear (POST), no enviar el campo ID en el JSON (es AUTO_INCREMENT). Al actualizar (PUT), si incluirlo.

7. **Formato de fecha:** El campo `fechaIngreso` de Alumno es un String con formato `"YYYY-MM-DD"`. Usar DatePicker en el form y formatear a String antes de enviar.

8. **IP del servidor:** La IP actual es `4.154.190.50` pero puede cambiar. Hacerla facilmente configurable en APIConfig.swift.

---

## Diseno de Pantallas - Referencia Visual

A continuacion se describe lo que muestran los mockups de Figma para referencia visual. **La app REAL solo necesita implementar los 6 CRUDs, el dashboard, login, splash y settings.** Las demas vistas de los mockups (horario detallado, calificaciones con parciales, avisos con filtros, busqueda global, etc.) son aspiracionales y NO son necesarias para cumplir la rubrica.

### Splash Screen (IMPLEMENTAR)
- Fondo claro, logo centrado con icono de birrete
- "UniAccess" grande, bold, dark blue
- "Portal de Servicios Academicos" subtitulo gris
- "v2.4.1" version al fondo

### Login Screen (IMPLEMENTAR)
- Logo y titulo "Portal Academico Institucional"
- Input matricula/correo con icono
- Input contrasena con toggle ojo
- Link "Olvide mi contrasena"
- Boton verde "Iniciar Sesion" ancho completo
- Divider "O ingresa con"
- Boton de biometria (solo visual)

### Dashboard (IMPLEMENTAR - adaptado)
- Saludo personalizado con fecha
- Grid de accesos rapidos a las 6 entidades
- Cada acceso es un CardView con icono y nombre de entidad

### Student Profile (REFERENCIA para AlumnoDetailView)
- Foto placeholder, nombre, ID
- Secciones: Datos Personales, Contacto, Carrera, Seguridad
- Campos: nombre, fecha nacimiento, correo, telefono, facultad, programa, estatus
- Boton "Cerrar Sesion"

### Professor Profile (REFERENCIA para ProfesorDetailView)
- Foto, nombre, titulo y departamento
- Chips de especialidades
- Botones Mensaje y Tutoria (solo visual)
- Contacto: despacho, correo, horario atencion
- Lista de asignaturas actuales

### Admin Student Record (REFERENCIA para AlumnoDetailView con mas detalle)
- Foto, nombre, ID, carrera, estatus badge, semestre
- Toggle de estado activo/inactivo
- Datos generales: fecha nacimiento, CURP, correo, telefono, direccion, contacto emergencia
- Historial academico: creditos, situacion, materias del semestre
- Documentos (solo visual)

### Admin Professor Record (REFERENCIA para ProfesorDetailView)
- Foto, nombre, titulo, departamento
- Botones enviar correo/mensaje (solo visual)
- Info: ID empleado, correo, telefono, oficina
- Materias asignadas del semestre con horarios
- Historial academico (grados obtenidos)

### Career Overview (REFERENCIA para CarreraDetailView)
- Nombre carrera, facultad
- Tabs: Vista General, Materias, Docentes
- Banner acreditacion
- Stats: estudiantes activos, tasa graduacion, promedio general
- Materias criticas con badges

### Settings Screen (IMPLEMENTAR)
- Secciones: Cuenta, Notificaciones, Privacidad
- Accesibilidad: Tamano texto (Picker), Contraste (Picker)
- Idioma (Picker)
- Boton "Cerrar sesion" rojo
- Version al fondo

### Vistas NO necesarias para la rubrica (solo en Figma):
- Academic Status (creditos por area, porcentaje avance)
- Grades Screen (calificaciones parciales, promedio)
- Schedule Screen (horario semanal con bloques de color)
- Notices Screen (avisos con filtros y categorias)
- Notification Center (alertas push)
- Global Search (busqueda multi-entidad)
- Director Dashboard (estadisticas institucionales)
- Professor Dashboard (proxima clase, materias activas)
- Staff Dashboard (busqueda, incidencias)
- Professor Subject Detail (lista alumnos, notas, asistencia)

---

## Resumen Ejecutivo

| Concepto | Cantidad |
|----------|----------|
| Vistas principales | 21+ |
| Formularios CRUD | 6 (uno por entidad) |
| Endpoints consumidos | 30 (5 por entidad) |
| Componentes reutilizables | 5 |
| Tipos de control | 6 (TextField, SecureField, Button, Toggle, Picker, DatePicker) |
| Modelos de datos | 6 |
| ViewModels | 6 |
| Services | 7 (1 generico + 6 especificos) |

**Con esta implementacion se cumplen TODOS los requerimientos de la rubrica para la parte iOS.**
