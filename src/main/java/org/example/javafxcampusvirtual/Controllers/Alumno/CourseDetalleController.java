package org.example.javafxcampusvirtual.Controllers.Alumno;

import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Accordion;
import javafx.scene.control.Button;
import javafx.scene.control.TitledPane;
import javafx.scene.layout.*;
import javafx.scene.control.Label;
import org.example.javafxcampusvirtual.Models.Course;
import org.example.javafxcampusvirtual.Models.Item;
import org.example.javafxcampusvirtual.Models.Unit;

import java.util.ArrayList;
import java.util.List;

public class CourseDetalleController {


    public Accordion unitAccordion;
    @FXML
    public void initialize() {
        // 模拟从数据库或 API 获取的数据
        List<Unit> units = MockData.getUnits();
        renderStaticData();
        // renderData(units);
    }

    private void renderStaticData() {

    }


    public void setCourseData(Course course){
        // 在这里根据 ID 去数据库查询更多详情，或者直接显示
        // titleLabel.setText(course.getNombre());
    }

    private void renderData(List<Unit> units) {
        unitAccordion.getPanes().clear(); // 清空旧数据

        for (Unit unit : units) {
            VBox contentBox = new VBox(5);
            contentBox.setStyle("-fx-padding: 10; -fx-background-color: #ffffff;");

            // 渲染课件
            if (!unit.getCoursewares().isEmpty()) {
                contentBox.getChildren().add(new Label("📚 课件列表"));
                for (Item item : unit.getCoursewares()) {
                    contentBox.getChildren().add(createItemRow(item));
                }
            }

            // 渲染作业
            if (!unit.getAssignments().isEmpty()) {
                // 加点间距
                Label assignmentTitle = new Label("📝 作业列表");
                VBox.setMargin(assignmentTitle, new javafx.geometry.Insets(10, 0, 0, 0));
                contentBox.getChildren().add(assignmentTitle);

                for (Item item : unit.getAssignments()) {
                    contentBox.getChildren().add(createItemRow(item));
                }
            }

            TitledPane pane = new TitledPane(unit.getUnitName(), contentBox);
            unitAccordion.getPanes().add(pane);
        }
    }

    private HBox createItemRow(Item item) {
        HBox row = new HBox(10);
        row.setAlignment(Pos.CENTER_LEFT);
        row.setStyle("-fx-border-color: #f0f0f0; -fx-border-width: 0 0 1 0; -fx-padding: 8;");

        Label nameLabel = new Label(item.getName());
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        String btnText = item.getType().equals("课件") ? "下载" : "去完成";
        Button actionBtn = new Button(btnText);

        // 简单的按钮样式切换
        if(item.getType().equals("作业")) {
            actionBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;");
        }

        actionBtn.setOnAction(e -> {
            System.out.println("正在处理 " + item.getType() + ": " + item.getName());
        });

        row.getChildren().addAll(nameLabel, spacer, actionBtn);
        return row;
    }

}
class MockData {
    public static List<Unit> getUnits() {
        List<Unit> units = new ArrayList<>();

        // 单元 1
        Unit unit1 = new Unit("第一单元：JavaFX 基础入门");
        unit1.addCourseware("01. JavaFX 环境搭建指南.pdf");
        unit1.addCourseware("02. 常用布局组件介绍.mp4");
        unit1.addAssignment("练习题：创建一个登录界面");
        unit1.addAssignment("思考题：FXML 与 Java 代码的区别");
        units.add(unit1);

        // 单元 2
        Unit unit2 = new Unit("第二单元：事件处理与数据绑定");
        unit2.addCourseware("03. 深入理解 Scene Builder.docx");
        unit2.addCourseware("04. 按钮点击事件的多种写法.pptx");
        unit2.addAssignment("实战项目：简单的计算器实现");
        units.add(unit2);

        // 单元 3 (只有课件，测试容错性)
        Unit unit3 = new Unit("第三单元：进阶 CSS 样式美化");
        unit3.addCourseware("05. 如何通过 CSS 修改按钮颜色.css");
        unit3.addCourseware("06. 制作圆角和阴影效果.pdf");
        units.add(unit3);

        return units;
    }
}