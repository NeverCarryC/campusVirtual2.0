module org.example.javafxcampusvirtual {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires javafx.graphics;
    // add the line
    requires de.jensd.fx.glyphs.fontawesome;
    requires java.sql;
    requires jdk.compiler;


    opens org.example.javafxcampusvirtual to javafx.fxml;
    exports org.example.javafxcampusvirtual;


    // change to:
    exports org.example.javafxcampusvirtual.Controllers;
    // exports org.example.javafxcampusvirtual.Controllers.Admin;
    // exports org.example.javafxcampusvirtual.Client;
    exports org.example.javafxcampusvirtual.Utils;
    exports org.example.javafxcampusvirtual.Controllers.Alumno;
    exports org.example.javafxcampusvirtual.Models;

    // ============== 关键修改 ==============
    // 允许 javafx.fxml 模块通过反射访问这个包下的类（MainController, MenuController 等）
    opens org.example.javafxcampusvirtual.Controllers.Alumno to javafx.fxml;
    opens org.example.javafxcampusvirtual.Utils to javafx.fxml;
    exports org.example.javafxcampusvirtual.Controllers.Alumno.ListCell;
    opens org.example.javafxcampusvirtual.Controllers.Alumno.ListCell to javafx.fxml;
    // 如果你有其他的 Controller 包（比如 Controllers.Profesor），也需要类似地打开
    // opens org.example.javafxcampusvirtual.Controllers.Profesor to javafx.fxml;
}