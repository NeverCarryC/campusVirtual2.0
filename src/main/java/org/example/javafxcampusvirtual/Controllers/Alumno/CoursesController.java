package org.example.javafxcampusvirtual.Controllers.Alumno;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.Initializable;
import javafx.scene.control.ListView;
import org.example.javafxcampusvirtual.Core.AppState;
import org.example.javafxcampusvirtual.Models.Course;
import org.example.javafxcampusvirtual.Controllers.Alumno.ListCell.CourseCell;

import java.net.URL;
import java.util.ResourceBundle;

public class CoursesController implements Initializable {
    public ListView<Course> courses;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        // System.out.println(AppState.getInstance().getAllCourses());
        if(AppState.getInstance().getAllCourses().isEmpty()) {
            AppState.getInstance().setAllCourses(); }
            // System.out.println(AppState.getInstance().getAllCourses());
            // 1. 创建数据源
            // ObservableList<String> items = FXCollections.observableArrayList("数学分析", "大学物理", "数据结构", "Java程序设计");
            //1.1 从数据库找出数据，然后转化为ObservableList<Course>
            ObservableList<Course> items = FXCollections.observableArrayList(AppState.getInstance().getAllCourses());


        // 2. 绑定到ListView
        courses.setItems(items);
        // 3. 监听选择事件
        courses.getSelectionModel().selectionModeProperty().addListener((observableValue, selectionMode, t1) -> {
            System.out.println("当前选中了: " + t1);
        });

        courses.setCellFactory(e -> new CourseCell());
    }

    private void CousesToModel() {
       // ResultSet resultSet =
    }


}
