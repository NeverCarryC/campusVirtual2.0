package org.example.javafxcampusvirtual.Controllers.Alumno;

import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import org.example.javafxcampusvirtual.Utils.MenuItem;

import java.net.URL;
import java.util.ResourceBundle;

public class MenuController implements Initializable {
    public Button coursesBtn;
    public Button tareaBtn;
    public Button logoutBtn;
    public Button historialBtn;
    public Button tableroBtn;
    public Button perfilBtn;

    private final ObjectProperty<MenuItem> selectedMenuItem = new SimpleObjectProperty<>();
    public ObjectProperty<MenuItem> selectedMenuItemProperty() {return selectedMenuItem;}


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        coursesBtn.setOnAction(e -> selectedMenuItem.set(MenuItem.Courses));
        tareaBtn.setOnAction(e -> selectedMenuItem.set(MenuItem.Tareas));
        historialBtn.setOnAction((e -> selectedMenuItem.set(MenuItem.Historial)));
        tableroBtn.setOnAction(e -> selectedMenuItem.set(MenuItem.Tablero));
        perfilBtn.setOnAction(e -> selectedMenuItem.set(MenuItem.Perfil));
    }


}
