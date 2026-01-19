package org.example.javafxcampusvirtual.Controllers;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.example.javafxcampusvirtual.Core.AppState;
import org.example.javafxcampusvirtual.Utils.AccountType;

import java.net.URL;
import java.util.ResourceBundle;

public class LoginController implements Initializable {
    public ChoiceBox<AccountType> cargoChoiceBox;
    public TextField cuentaField;
    public PasswordField passwordField;
    public Button loginBtn;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        ObservableList<AccountType> items = FXCollections.observableArrayList(AccountType.ALUMNO, AccountType.PROFESOR);
        cargoChoiceBox.setItems(items);
        cargoChoiceBox.setValue(AccountType.ALUMNO);
        loginBtn.setOnAction(e -> onLogin());
    }

    private void onLogin() {
        Stage stage = (Stage) cargoChoiceBox.getScene().getWindow();
        // 跳转页面到老师/学生界面
        AppState.getInstance().getViewFactory().showClientWindow();
        AppState.getInstance().getViewFactory().closeStage(stage);
    }


}
