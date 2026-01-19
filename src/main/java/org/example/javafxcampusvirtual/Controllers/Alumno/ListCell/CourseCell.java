package org.example.javafxcampusvirtual.Controllers.Alumno.ListCell;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.layout.AnchorPane;
import org.example.javafxcampusvirtual.Controllers.Alumno.MainController;
import org.example.javafxcampusvirtual.Core.AppState;
import org.example.javafxcampusvirtual.Models.Course;

import java.io.IOException;

public class CourseCell extends ListCell<Course> {
    private FXMLLoader loader;
    private Node root;
    @FXML
    private Label courseName; // 对应 CourseCell.fxml 里的 ID
    @FXML
    private Button abreBtn;
    @Override
    protected void updateItem(Course course, boolean empty) {
        super.updateItem(course, empty);
        if(empty || course == null){
            setText(null);
            setGraphic(null);
        } else {
            if(loader == null){
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/Fxml/Alumno/Cell/CourseCell.fxml"));
                loader.setController(this); // 把自己设为 Controller
                try {
                    root = loader.load();
                    // listener function
                    abreBtn.setOnAction(e -> {
                        onAbir();
                    });
                } catch (IOException e) {throw new RuntimeException(e);}
            }

            courseName.setText(course.getNombre());
            setGraphic(root);


        }
    }

    private void onAbir() {
        Course currentCourse = getItem();

//        if (currentCourse != null) {
//            System.out.println("Clicked " + currentCourse.getNombre());
//        }

        AnchorPane courseDetalleView = AppState.getInstance().getViewFactory().getCourseDetalleView(currentCourse);
        MainController mainController = AppState.getInstance().getViewFactory().getMainController();
        if (mainController != null) {
            mainController.mainContainer.setCenter(courseDetalleView);
        }
    }
}
