# 📐 Análisis Arquitectónico Profundo - Campus Virtual JavaFX

## 🏗️ 1. ARQUITECTURA GENERAL

### 1.1 Patrón Arquitectónico Principal
**MVC (Model-View-Controller) con Singleton State Management**

```
┌─────────────────────────────────────────────────────────────┐
│                    CAPA DE PRESENTACIÓN                      │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐     │
│  │   FXML Views │  │ Controllers  │  │  CustomCells │     │
│  └──────────────┘  └──────────────┘  └──────────────┘     │
└─────────────────────────────────────────────────────────────┘
                          ↕
┌─────────────────────────────────────────────────────────────┐
│                    CAPA DE NEGOCIO                           │
│  ┌──────────────────────────────────────────────────────┐   │
│  │         AppState (Singleton)                         │   │
│  │  - ViewFactory (Gestión de vistas)                   │   │
│  │  - DatabaseDriver (Acceso a datos)                   │   │
│  │  - Estado de la aplicación                           │   │
│  │  - datos section                                     │   │
│  └──────────────────────────────────────────────────────┘   │
└─────────────────────────────────────────────────────────────┘
                          ↕
┌─────────────────────────────────────────────────────────────┐
│                    CAPA DE DATOS                            │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐     │
│  │   Models     │  │ SQLite DB    │  │  MockData    │     │
│  │  (Course,    │  │ (campusVirtual│  │  (Testing)   │     │
│  │   Unit, Item)│  │    .db)      │  │              │     │
│  └──────────────┘  └──────────────┘  └──────────────┘     │
└─────────────────────────────────────────────────────────────┘
```

### 1.2 Estructura de Paquetes
```
org.example.javafxcampusvirtual
├── App.java                    # Punto de entrada
├── Core/                       # Núcleo de la aplicación
│   ├── AppState.java          # Singleton - Estado global
│   ├── ViewFactory.java       # Factory Pattern - Creación de vistas
│   └── DatabaseDriver.java    # DAO Pattern - Acceso a datos
├── Models/                     # Modelos de dominio
│   ├── Course.java
│   ├── Unit.java
│   └── Item.java
├── Controllers/                # Controladores MVC
│   ├── LoginController.java
│   └── Alumno/
│       ├── MainController.java      # Controller principal
│       ├── MenuController.java      # Navegación lateral
│       ├── CoursesController.java
│       ├── CourseDetalleController.java
│       └── [Otros controllers...]
└── Utils/                      # Utilidades
    ├── AccountType.java       # Enum
    └── MenuItem.java          # Enum
```

---

## 🎯 2. PATRONES DE DISEÑO IDENTIFICADOS

### 2.1 Singleton Pattern
**Ubicación**: `AppState.java`

```java
public class AppState {
    private static AppState instance;
    
    public static synchronized AppState getInstance() {
        if(instance == null) instance = new AppState();
        return instance;
    }
}
```

**Propósito**: 
- Garantizar una única instancia del estado de la aplicación
- Centralizar acceso a `ViewFactory` y `DatabaseDriver`
- Evitar múltiples conexiones a la base de datos

**Ventajas**:
✅ Acceso global controlado
✅ Lazy initialization
✅ Thread-safe con `synchronized`

**Consideraciones**:
⚠️ Puede dificultar testing (dependencias globales)
⚠️ Acoplamiento fuerte entre componentes

---

### 2.2 Factory Pattern
**Ubicación**: `ViewFactory.java`

```java
public AnchorPane getCoursesView() {
    if(CoursesView == null) {
        CoursesView = new FXMLLoader(...).load();
    }
    return CoursesView;
}
```

**Propósito**:
- Centralizar creación de vistas FXML
- Implementar caché de vistas (Singleton por vista)
- Desacoplar creación de vistas de los controladores

**Características**:
- **Lazy Loading**: Las vistas se cargan solo cuando se necesitan
- **Caché**: Vistas reutilizables se almacenan (excepto `CourseDetalleView`)
- **Inyección de datos**: `getCourseDetalleView(Course)` recibe parámetros

---

### 2.3 MVC Pattern
**Separación de responsabilidades**:

| Capa | Responsabilidad | Ejemplo |
|------|----------------|---------|
| **Model** | Lógica de negocio y datos | `Course`, `Unit`, `Item` |
| **View** | Presentación (FXML) | `Login.fxml`, `Main.fxml` |
| **Controller** | Coordinación entre Model y View | `LoginController`, `MainController` |

**Flujo MVC**:
```
User Action → Controller → Model/AppState → View Update
     ↑                                              ↓
     └──────────────────────────────────────────────┘
```

---

### 2.4 Observer Pattern
**Ubicación**: `MenuController.java` y `MainController.java`

```java
// MenuController emite eventos
private final ObjectProperty<MenuItem> selectedMenuItem = new SimpleObjectProperty<>();

// MainController observa cambios
menuController.selectedMenuItemProperty().addListener((obs, old, newVal) -> {
    switch(newVal) {
        case Courses -> { /* actualizar vista */ }
        // ...
    }
});
```

**Propósito**:
- Desacoplar navegación del menú de la actualización de vistas
- Comunicación reactiva entre componentes
- Uso de JavaFX Properties para binding reactivo

---

### 2.5 Custom ListCell Pattern
**Ubicación**: `CourseCell.java`

```java
public class CourseCell extends ListCell<Course> {
    @Override
    protected void updateItem(Course course, boolean empty) {
        // Renderizado personalizado con FXML
    }
}
```

**Características**:
- Renderizado personalizado de items en `ListView`
- Uso de FXML para diseño visual
- Manejo de eventos dentro de la celda

---

## 🔄 3. FLUJO DE DATOS Y NAVEGACIÓN

### 3.1 Flujo de Inicio de Aplicación
```
App.start()
    ↓
AppState.getInstance()
    ↓
ViewFactory.showLoginWindow()
    ↓
Login.fxml + LoginController
    ↓
[Usuario hace login]
    ↓
ViewFactory.showClientWindow()
    ↓
Main.fxml + MainController
    ├── Menu.fxml + MenuController (sidebar)
    └── Courses.fxml + CoursesController (vista inicial)
```

### 3.2 Flujo de Navegación entre Vistas
```
MenuController (botón click)
    ↓
selectedMenuItem.set(MenuItem.Courses)
    ↓
[Observer Pattern]
    ↓
MainController (listener)
    ↓
ViewFactory.getCoursesView()
    ↓
MainController.mainContainer.setCenter(coursesView)
```

### 3.3 Flujo de Datos desde Base de Datos
```
CoursesController.initialize()
    ↓
AppState.setAllCourses()
    ↓
DatabaseDriver.getCourses()
    ↓
SQL Query: "SELECT * FROM course"
    ↓
ResultSet → ArrayList<Course>
    ↓
AppState.allCourses (almacenado)
    ↓
CoursesController: ObservableList<Course>
    ↓
ListView.setItems()
    ↓
CourseCell.render() (cada item)
```

### 3.4 Flujo de Navegación a Detalle de Curso
```
CourseCell.onAbir() [click en botón]
    ↓
ViewFactory.getCourseDetalleView(currentCourse)
    ↓
CourseDetalleController.setCourseData(course)
    ↓
MainController.mainContainer.setCenter(courseDetalleView)
```

---

## 🧩 4. COMPONENTES PRINCIPALES

### 4.1 AppState (Singleton)
**Responsabilidades**:
- ✅ Gestión del estado global de la aplicación
- ✅ Proporcionar acceso a `ViewFactory` y `DatabaseDriver`
- ✅ Cachear datos de cursos (`allCourses`)

**Dependencias**:
- `ViewFactory`
- `DatabaseDriver`

**Dependientes**:
- Todos los controllers
- `ViewFactory`

---

### 4.2 ViewFactory
**Responsabilidades**:
- ✅ Crear y gestionar vistas FXML
- ✅ Implementar caché de vistas
- ✅ Manejar navegación entre ventanas
- ✅ Configurar Stages (ventanas)

**Patrones aplicados**:
- Factory Pattern
- Singleton por vista (caché)

**Vistas gestionadas**:
```java
- CoursesView          (caché)
- CourseDetalleView    (sin caché - dinámico)
- HistorialView        (caché)
- PerfilView          (caché)
- TableroView         (caché)
- TareasView          (caché)
```

**Métodos clave**:
- `getCoursesView()`: Vista de lista de cursos
- `getCourseDetalleView(Course)`: Vista de detalle (dinámico)
- `showLoginWindow()`: Ventana de login
- `showClientWindow()`: Ventana principal del cliente

---

### 4.3 DatabaseDriver
**Responsabilidades**:
- ✅ Gestión de conexión SQLite
- ✅ Ejecución de queries
- ✅ Transformación ResultSet → Modelos

**Patrón**: DAO (Data Access Object)

**Métodos actuales**:
```java
getCourses(): ArrayList<Course>
```

**Características**:
- Conexión persistente durante la vida de la aplicación
- Manejo básico de errores (RuntimeException)

**Áreas de mejora**:
⚠️ No hay manejo de transacciones
⚠️ No hay prepared statements (riesgo SQL injection)
⚠️ Conexión no se cierra explícitamente

---

### 4.4 MainController
**Responsabilidades**:
- ✅ Coordinar vistas principales
- ✅ Gestionar navegación central
- ✅ Observar cambios en el menú

**Patrón**: Controller principal (Master Controller)

**Comunicación**:
- **Recibe**: Referencia a `MenuController` vía FXML injection
- **Observa**: `selectedMenuItemProperty()` del `MenuController`
- **Actualiza**: `mainContainer.setCenter()` según selección

**Inyección FXML**:
```xml
<!-- Main.fxml -->
<fx:include fx:id="menu" source="Menu.fxml" />
```
```java
// MainController.java
@FXML
private MenuController menuController; // Nombre: fx:id + "Controller"
```

---

### 4.5 MenuController
**Responsabilidades**:
- ✅ Gestionar navegación lateral
- ✅ Emitir eventos de selección
- ✅ Manejar botones del menú

**Patrón**: Observer (emisor de eventos)

**Comunicación**:
- **Emite**: `selectedMenuItemProperty()` (ObjectProperty<MenuItem>)
- **Escuchado por**: `MainController`

---

## 📊 5. MODELOS DE DATOS

### 5.1 Course
```java
public class Course {
    private final String nombre;
    private final String descripcion;
    private final int id;
}
```

**Características**:
- ✅ Inmutable (final fields)
- ✅ Simple POJO
- ✅ Override de `toString()`

**Relaciones**:
- Uno a muchos con `Unit` (implícito)

---

### 5.2 Unit
```java
public class Unit {
    private String unitName;
    private List<Item> coursewares;
    private List<Item> assignments;
}
```

**Propósito**: Representar una unidad/módulo de un curso

**Relaciones**:
- Contiene múltiples `Item` (coursewares y assignments)

---

### 5.3 Item
```java
public class Item {
    String name;
    String type; // "Asignatura" o "Tarea"
}
```

**Propósito**: Representar elementos dentro de una unidad

**Tipos**:
- `"Asignatura"` 
- `"Tarea"` 

---

## 🔌 6. COMUNICACIÓN ENTRE COMPONENTES

### 6.1 Inyección de Dependencias
**Método**: FXML Injection + Manual

**FXML Injection**:
```xml
<!-- FXML -->
<fx:include fx:id="menu" source="Menu.fxml" />
```
```java
// Controller
@FXML
private MenuController menuController;
```

**Manual Injection**:
```java
// ViewFactory
public void setMainController(MainController mainController) {
    this.mainController = mainController;
}
```

---

### 6.2 Comunicación Reactiva
**JavaFX Properties + Listeners**:
```java
// Emisor
ObjectProperty<MenuItem> selectedMenuItem = new SimpleObjectProperty<>();

// Receptor
selectedMenuItem.addListener((obs, old, newVal) -> { /* ... */ });
```

**Ventajas**:
- ✅ Desacoplamiento
- ✅ Reactividad automática
- ✅ Binding bidireccional posible

---

### 6.3 Acceso Global (Singleton)
**Patrón**: AppState como punto central

```java
AppState.getInstance().getViewFactory().getCoursesView();
AppState.getInstance().getDatabaseDriver().getCourses();
```

**Ventajas**:
- ✅ Acceso fácil desde cualquier lugar
- ✅ Estado centralizado

**Desventajas**:
- ⚠️ Dificulta testing
- ⚠️ Acoplamiento fuerte
- ⚠️ Ocultamiento de dependencias

---

## 🎨 7. GESTIÓN DE VISTAS (FXML)

### 7.1 Estructura de Vistas
```
Fxml/
├── Login.fxml                    # Ventana independiente
└── Alumno/
    ├── Main.fxml                 # Layout principal (BorderPane)
    │   ├── Menu.fxml            # Sidebar (incluido)
    │   └── Courses.fxml         # Vista inicial (incluido)
    ├── Courses.fxml              # Lista de cursos
    ├── CourseDetalle.fxml        # Detalle de curso
    ├── Tareas.fxml
    ├── Historial.fxml
    ├── Tablero.fxml
    ├── Perfil.fxml
    └── Cell/
        ├── CourseCell.fxml       # Celda personalizada
        └── ModuloCell.fxml
```

### 7.2 Estrategia de Carga
**Lazy Loading con Caché**:
```java
public AnchorPane getCoursesView() {
    if(CoursesView == null) {  // Primera carga
        CoursesView = new FXMLLoader(...).load();
    }
    return CoursesView;  // Reutilización
}
```

**Excepción**: `CourseDetalleView`
- Sin caché (se recrea cada vez)
- Recibe datos dinámicos (`Course`)

---

## 🗄️ 8. GESTIÓN DE BASE DE DATOS

### 8.1 Estrategia Actual
- **Tipo**: SQLite (archivo local)
- **Conexión**: Persistente durante la vida de la app
- **Driver**: `org.xerial.sqlite-jdbc`

### 8.2 Estructura de Tablas (Inferida)
```sql
-- Tabla: course
CREATE TABLE course (
    id INTEGER PRIMARY KEY,
    nombre TEXT,
    descripcion TEXT
);
```

### 8.3 Acceso a Datos
**Patrón**: DAO simplificado

**Flujo**:
```
DatabaseDriver.getCourses()
    ↓
Statement.executeQuery("SELECT * FROM course")
    ↓
while(resultSet.next())
    ↓
new Course(nombre, descripcion, id)
    ↓
ArrayList<Course>
```

---

## ✅ 9. FORTALEZAS DE LA ARQUITECTURA

1. **✅ Separación clara de responsabilidades**
   - MVC bien definido
   - Models, Views, Controllers separados

2. **✅ Patrones bien aplicados**
   - Singleton para estado global
   - Factory para creación de vistas
   - Observer para comunicación reactiva

3. **✅ Modularidad**
   - Paquetes organizados por función
   - Controllers agrupados por rol (Alumno)

4. **✅ Reutilización de vistas**
   - Caché de vistas reduce overhead
   - FXML permite diseño visual separado

5. **✅ JavaFX Properties**
   - Uso correcto de binding reactivo
   - Comunicación desacoplada entre componentes

6. **✅ Custom ListCell**
   - Renderizado personalizado bien implementado
   - Separación de lógica de presentación

---

## ⚠️ 10. ÁREAS DE MEJORA Y CONSIDERACIONES

### 10.1 Gestión de Base de Datos
**Problemas identificados**:
- ❌ No hay prepared statements (riesgo SQL injection)
- ❌ Conexión nunca se cierra explícitamente
- ❌ No hay manejo de transacciones
- ❌ Manejo de errores básico (RuntimeException)

**Mejoras sugeridas**:
```java
// Usar PreparedStatement
PreparedStatement stmt = conn.prepareStatement(
    "SELECT * FROM course WHERE id = ?"
);
stmt.setInt(1, courseId);

// Cerrar recursos con try-with-resources
try (Connection conn = ...) {
    // ...
}

// Manejo de errores específico
catch (SQLException e) {
    logger.error("Error accessing database", e);
    // ...
}
```

---

### 10.2 Testing
**Problemas**:
- ❌ Singleton dificulta unit testing
- ❌ Dependencias globales (AppState)
- ❌ No hay mocks para DatabaseDriver

**Soluciones**:
- Inyección de dependencias en lugar de Singleton
- Interfaces para DatabaseDriver (permite mocks)
- Test doubles para ViewFactory

---

### 10.3 Manejo de Errores
**Estado actual**:
```java
catch (IOException e) {
    throw new RuntimeException(e);  // ❌ Muy genérico
}
```

**Mejoras**:
- Excepciones personalizadas
- Logging adecuado
- Mensajes de error user-friendly

---

### 10.4 Controllers Vacíos
**Estado actual**:
```java
public class TareasController {}
public class TableroController {}
public class HistorialController {}
public class PerfilController {}
```

**Acción requerida**: Implementar lógica de negocio

---

### 10.5 Seguridad
**Problemas**:
- ❌ Login no valida credenciales reales
- ❌ No hay encriptación de contraseñas
- ❌ SQL injection posible (sin prepared statements)

---

### 10.6 Acoplamiento
**Problemas**:
- ⚠️ AppState como dependencia global
- ⚠️ ViewFactory accedido directamente desde controllers
- ⚠️ MainController accedido directamente desde CourseCell

**Mejoras**:
- Dependency Injection framework (Spring, Guice)
- Interfaces para desacoplar implementaciones

---

### 10.7 Gestión de Estado
**Problemas**:
- ⚠️ Estado de usuario no persistido
- ⚠️ No hay sesión de usuario
- ⚠️ AccountType seleccionado pero no usado

---

## 🔄 11. FLUJOS DE NAVEGACIÓN DETALLADOS

### 11.1 Login → Dashboard
```
1. App.start()
   └─> ViewFactory.showLoginWindow()
       └─> Login.fxml + LoginController

2. Usuario completa formulario
   └─> LoginController.onLogin()
       ├─> ViewFactory.showClientWindow()
       │   └─> Main.fxml + MainController
       │       ├─> Menu.fxml + MenuController
       │       └─> Courses.fxml + CoursesController (vista inicial)
       └─> ViewFactory.closeStage(loginStage)
```

### 11.2 Navegación Lateral
```
1. Usuario click en botón del menú
   └─> MenuController: coursesBtn.setOnAction()
       └─> selectedMenuItem.set(MenuItem.Courses)

2. Observer Pattern activado
   └─> MainController: listener detecta cambio
       └─> switch(MenuItem.Courses)
           └─> ViewFactory.getCoursesView()
               └─> mainContainer.setCenter(coursesView)
```

### 11.3 Selección de Curso
```
1. Usuario click en botón "Abrir" de CourseCell
   └─> CourseCell.onAbir()
       ├─> getItem() → Course actual
       ├─> ViewFactory.getCourseDetalleView(course)
       │   ├─> FXMLLoader.load(CourseDetalle.fxml)
       │   └─> CourseDetalleController.setCourseData(course)
       └─> MainController.mainContainer.setCenter(courseDetalleView)
```

---

## 📈 12. ESCALABILIDAD Y MANTENIBILIDAD

### 12.1 Escalabilidad Actual
**✅ Bien diseñado para**:
- Agregar nuevas vistas (solo crear FXML + Controller)
- Agregar nuevos tipos de cuenta (extender AccountType)
- Agregar nuevos modelos (crear clases en Models/)

**⚠️ Limitaciones**:
- Singleton puede ser cuello de botella en multi-threading
- Base de datos SQLite no escalable para múltiples usuarios concurrentes

### 12.2 Mantenibilidad
**✅ Fortalezas**:
- Código organizado por paquetes
- Separación clara MVC
- FXML separado de lógica

**⚠️ Debilidades**:
- Dependencias globales dificultan cambios
- Falta documentación en métodos complejos
- Controllers vacíos (tareas pendientes)

---

## 🎯 13. RECOMENDACIONES ARQUITECTÓNICAS

### 13.1 Corto Plazo
1. **Implementar controllers vacíos**
2. **Agregar prepared statements en DatabaseDriver**
3. **Implementar validación de login real**
4. **Agregar logging (SLF4J + Logback)**

### 13.2 Mediano Plazo
1. **Refactorizar a Dependency Injection**
2. **Crear interfaces para DatabaseDriver**
3. **Implementar manejo de errores robusto**
4. **Agregar tests unitarios**

### 13.3 Largo Plazo
1. **Migrar a arquitectura más desacoplada**
2. **Considerar Service Layer** (separar lógica de negocio)
3. **Implementar Repository Pattern** para acceso a datos
4. **Agregar capa de persistencia más robusta**

---

## 📝 14. RESUMEN EJECUTIVO

### Arquitectura General
- **Patrón**: MVC con Singleton State Management
- **Calidad**: Buena base, necesita refinamiento
- **Escalabilidad**: Media (SQLite limita concurrencia)
- **Mantenibilidad**: Buena estructura, mejorable con DI

### Puntos Fuertes
✅ Separación MVC clara
✅ Patrones bien aplicados
✅ Código organizado
✅ JavaFX Properties usado correctamente

### Puntos Débiles
⚠️ Dependencias globales (Singleton)
⚠️ Base de datos sin prepared statements
⚠️ Controllers sin implementar
⚠️ Falta manejo de errores robusto

### Prioridades
1. 🔴 **Alta**: Implementar controllers vacíos
2. 🔴 **Alta**: Agregar prepared statements
3. 🟡 **Media**: Refactorizar dependencias
4. 🟢 **Baja**: Mejorar documentación

---

*Análisis generado el: $(date)*
*Proyecto: JavaFX Campus Virtual*
*Versión: 1.0-SNAPSHOT*
