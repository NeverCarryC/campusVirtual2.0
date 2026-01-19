package org.example.javafxcampusvirtual;

import javafx.application.Application;
import javafx.stage.Stage;
import org.example.javafxcampusvirtual.Core.AppState;

public class App extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        AppState.getInstance().getViewFactory().showLoginWindow();
    }
}
