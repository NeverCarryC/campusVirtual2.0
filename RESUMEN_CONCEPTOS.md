# 📚 Resumen Rápido de Conceptos - Campus Virtual JavaFX

## 🎯 CONCEPTOS CLAVE EN 5 MINUTOS

### 1. ARQUITECTURA GENERAL
```
MVC Pattern + Singleton State Management
```
- **Model**: `Course`, `Unit`, `Item` (datos)
- **View**: Archivos `.fxml` (interfaz visual)
- **Controller**: Clases `*Controller.java` (lógica)

---

## 🏛️ COMPONENTES PRINCIPALES

### AppState (Singleton)
- **Qué es**: Estado global de la aplicación
- **Qué hace**: Centraliza acceso a `ViewFactory` y `DatabaseDriver`
- **Cómo usarlo**: `AppState.getInstance().getViewFactory()`

### ViewFactory
- **Qué es**: Factory para crear vistas FXML
- **Qué hace**: Carga y cachea vistas, gestiona navegación
- **Patrón**: Factory + Singleton por vista

### DatabaseDriver
- **Qué es**: Acceso a base de datos SQLite
- **Qué hace**: Ejecuta queries y convierte a modelos
- **Patrón**: DAO (Data Access Object)

---

## 🔄 FLUJOS PRINCIPALES

### Inicio de App
```
App → AppState → ViewFactory → Login.fxml
```

### Login → Dashboard
```
LoginController → ViewFactory.showClientWindow() → Main.fxml
```

### Navegación Lateral
```
MenuController (click) → selectedMenuItem.set() 
→ MainController (observer) → ViewFactory.getXXXView() 
→ mainContainer.setCenter()
```

### Ver Detalle de Curso
```
CourseCell (click) → ViewFactory.getCourseDetalleView(course) 
→ MainController.mainContainer.setCenter()
```

---

## 📦 PATRONES DE DISEÑO

| Patrón | Dónde | Propósito |
|--------|-------|-----------|
| **Singleton** | `AppState` | Una sola instancia global |
| **Factory** | `ViewFactory` | Crear vistas FXML |
| **MVC** | Todo el proyecto | Separar Model/View/Controller |
| **Observer** | `MenuController` → `MainController` | Comunicación reactiva |
| **Custom ListCell** | `CourseCell` | Renderizado personalizado |

---

## 🗂️ ESTRUCTURA DE PAQUETES

```
org.example.javafxcampusvirtual
├── App.java              # Punto de entrada
├── Core/                 # Núcleo (AppState, ViewFactory, DatabaseDriver)
├── Models/               # Modelos de datos (Course, Unit, Item)
├── Controllers/          # Controladores MVC
│   ├── LoginController
│   └── Alumno/          # Controllers de estudiante
└── Utils/                # Utilidades (Enums)
```

---

## 🎨 VISTAS (FXML)

### Jerarquía
```
Main.fxml (BorderPane)
├── Menu.fxml (sidebar izquierdo)
└── Center: Cambia según navegación
    ├── Courses.fxml
    ├── CourseDetalle.fxml
    ├── Tareas.fxml
    ├── Historial.fxml
    ├── Tablero.fxml
    └── Perfil.fxml
```

### Carga de Vistas
- **Lazy Loading**: Se cargan solo cuando se necesitan
- **Caché**: Vistas reutilizables se guardan (excepto CourseDetalle)
- **Inyección FXML**: `@FXML` para conectar elementos

---

## 💾 BASE DE DATOS

- **Tipo**: SQLite (archivo local `campusVirtual.db`)
- **Tabla principal**: `course` (id, nombre, descripcion)
- **Acceso**: `DatabaseDriver.getCourses()` → `ArrayList<Course>`

---

## 🔌 COMUNICACIÓN ENTRE COMPONENTES

### 1. FXML Injection
```xml
<fx:include fx:id="menu" source="Menu.fxml" />
```
```java
@FXML
private MenuController menuController;
```

### 2. JavaFX Properties (Observer)
```java
// Emisor
ObjectProperty<MenuItem> selectedMenuItem = new SimpleObjectProperty<>();

// Receptor
selectedMenuItem.addListener((obs, old, newVal) -> { /* ... */ });
```

### 3. Singleton Global
```java
AppState.getInstance().getViewFactory().getCoursesView();
```

---

## 📋 MODELOS DE DATOS

### Course
```java
Course {
    nombre: String
    descripcion: String
    id: int
}
```

### Unit
```java
Unit {
    unitName: String
    coursewares: List<Item>
    assignments: List<Item>
}
```

### Item
```java
Item {
    name: String
    type: String  // "课件" o "作业"
}
```

---

## 🎯 ENUMS

### AccountType
```java
ALUMNO, PROFESOR, ADMIN
```

### MenuItem
```java
Courses, Tareas, Perfil, Tablero, Historial
```

---

## ⚡ CONCEPTOS JAVA FX ESPECÍFICOS

### Initializable
- Interface para controllers que necesitan inicialización
- Método: `initialize(URL, ResourceBundle)`

### ListCell
- Clase base para renderizado personalizado en ListView
- Método clave: `updateItem(T item, boolean empty)`

### FXMLLoader
- Carga archivos FXML y crea la jerarquía de nodos
- Puede inyectar controllers automáticamente

### ObjectProperty
- JavaFX Property para binding reactivo
- Permite listeners y binding bidireccional

---

## 🚀 QUICK REFERENCE

### Crear nueva vista
1. Crear `Vista.fxml` en `resources/Fxml/`
2. Crear `VistaController.java`
3. Agregar método en `ViewFactory.getVistaView()`
4. Agregar caso en `MainController` switch

### Agregar nuevo modelo
1. Crear clase en `Models/`
2. Agregar método en `DatabaseDriver`
3. Agregar en `AppState` si es necesario

### Navegar entre vistas
```java
// Desde cualquier controller
AnchorPane nuevaVista = AppState.getInstance()
    .getViewFactory()
    .getVistaView();
    
MainController main = AppState.getInstance()
    .getViewFactory()
    .getMainController();
    
main.mainContainer.setCenter(nuevaVista);
```

---

## ⚠️ PUNTOS IMPORTANTES

1. **AppState es Singleton**: Una sola instancia en toda la app
2. **ViewFactory cachea vistas**: Excepto CourseDetalle (dinámico)
3. **FXML Injection**: Nombre = `fx:id` + "Controller"
4. **Observer Pattern**: MenuController emite, MainController escucha
5. **DatabaseDriver**: Conexión persistente durante la vida de la app

---

## 🔍 CHECKLIST RÁPIDO

- [ ] ¿Entiendo el flujo Login → Dashboard?
- [ ] ¿Sé cómo agregar una nueva vista?
- [ ] ¿Comprendo el patrón Observer entre Menu y Main?
- [ ] ¿Sé cómo acceder a la base de datos?
- [ ] ¿Entiendo la inyección FXML?

---

*Resumen creado para referencia rápida*
*Para análisis detallado, ver: ANALISIS_ARQUITECTONICO.md*
