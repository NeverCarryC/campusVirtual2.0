package org.example.javafxcampusvirtual.Controllers.Alumno;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import org.example.javafxcampusvirtual.Core.AppState;

import java.net.URL;
import java.util.ResourceBundle;

public class MainController implements Initializable {
    public BorderPane mainContainer;

    // 约定大于配置 Convention over Configuration
    // Main.fxml里面写了 <fx:include fx:id="menu" source="Menu.fxml" />
    // 因此当我们想调用Menu.fxml对应的controller的时候
    // 变量名是 fx:id + Controller， 即menuController
    // 变量类型是MenuController

// 图解：
// MainView.fxml
// <fx:include fx:id="menu" source="Menu.fxml" />
//             │
//             └────┐
//                  │ (1. 决定变量名)
//                  ▼
    //@FXML
    // private MenuController menuController;
//             ▲                ▲
//             │                │
//             │ (2. 决定类型)   │
//             └────────────────┘
//           (由 Menu.fxml 里的 fx:controller 决定)

    @FXML
    private MenuController menuController;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        AppState.getInstance().getViewFactory().setMainController(this);
        menuController.selectedMenuItemProperty().addListener((observableValue, menuItem, t1) -> {
            switch (t1){
                case Courses -> {
                    AnchorPane coursesView =  AppState.getInstance().getViewFactory().getCoursesView();
                    mainContainer.setCenter(coursesView);
                }

                case Tareas -> {
                    AnchorPane tareasView = AppState.getInstance().getViewFactory().getTareasView();
                    mainContainer.setCenter(tareasView);
                }

                case Historial -> {
                    AnchorPane historialView = AppState.getInstance().getViewFactory().getHistorialView();

                    mainContainer.setCenter(historialView);

                }

                case Tablero -> {
                    AnchorPane tableroView = AppState.getInstance().getViewFactory().getTableroView();
                    mainContainer.setCenter(tableroView);
                }

                case Perfil -> {
                    AnchorPane perfilView =  AppState.getInstance().getViewFactory().getPerfilView();
                    mainContainer.setCenter(perfilView);
                }

            }
        });
    }


}
