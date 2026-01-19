package org.example.javafxcampusvirtual.Core;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import org.example.javafxcampusvirtual.Controllers.Alumno.CourseDetalleController;
import org.example.javafxcampusvirtual.Controllers.Alumno.MainController;
import org.example.javafxcampusvirtual.Models.Course;

import java.io.IOException;

public class ViewFactory {
    private MainController mainController;
    // 存储Alumno视图
    private AnchorPane CoursesView;
    private AnchorPane CourseDetalleView;
    private AnchorPane HistorialView;
    private AnchorPane PerfilView;
    private AnchorPane TableroView;
    private AnchorPane TareasView;

    public void setMainController(MainController mainController) {
        this.mainController = mainController;
    }

    public MainController getMainController() {
        return mainController;
    }

    /**
     * Seccion del Alumno view
     */
    public AnchorPane getCoursesView(){
        if(CoursesView == null){
            try {
                CoursesView = new FXMLLoader(getClass().getResource("/Fxml/Alumno/Courses.fxml")).load();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        return CoursesView;
    }

    public AnchorPane getCourseDetalleView(Course course){
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/Fxml/Alumno/CourseDetalle.fxml"));
                CourseDetalleView = loader.load();
                CourseDetalleController controller = loader.getController();
                controller.setCourseData(course);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

        return CourseDetalleView;
    }

    public AnchorPane getHistorialView() {
        if(HistorialView == null){
            try {
                HistorialView = new FXMLLoader(getClass().getResource("/Fxml/Alumno/Historial.fxml")).load();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        return HistorialView;
    }

    public AnchorPane getPerfilView() {
        if(PerfilView == null){
            try {
                PerfilView = new FXMLLoader(getClass().getResource("/Fxml/Alumno/Perfil.fxml")).load();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        return PerfilView;
    }

    public AnchorPane getTableroView() {
        if(TableroView == null){
            try {
                TableroView = new FXMLLoader(getClass().getResource("/Fxml/Alumno/Tablero.fxml")).load();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        return TableroView;
    }

    public AnchorPane getTareasView() {
        if(TareasView == null){
            try {
                TareasView = new FXMLLoader(getClass().getResource("/Fxml/Alumno/Tareas.fxml")).load();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        return TareasView;
    }

    // 渲染login界面
    public void showLoginWindow(){
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/Fxml/Login.fxml"));
        createStage(loader);
    }

    public void showClientWindow(){
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/Fxml/Alumno/Main.fxml"));
        createStage(loader);
    }


    private void createStage(FXMLLoader loader) {
        Scene scene = null;
        try {
            scene = new Scene(loader.load());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        Stage stage = new Stage();
        stage.getIcons().add(new Image(String.valueOf(getClass().getResource("/Images/icon.jpg"))));
        stage.setResizable(false);
        stage.setTitle("Campus virtual");
        stage.setScene(scene);
        stage.show();
    }

    public void closeStage(Stage stage){
        stage.close();
    }
}
