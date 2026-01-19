package org.example.javafxcampusvirtual.Core;

import org.example.javafxcampusvirtual.Models.Course;

import java.sql.*;
import java.util.ArrayList;

public class DatabaseDriver {
    private Connection conn;

    public DatabaseDriver(){
        try {
            this.conn = DriverManager.getConnection("jdbc:sqlite:campusVirtual.db");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    /*
     * Course Section
    * */
//    public ResultSet getCourses(){
//        Statement statement;
//        ResultSet resultSet = null;
//
//        try {
//            statement = this.conn.createStatement();
//            resultSet = statement.executeQuery("SELECT * FROM course");
//        } catch (SQLException e) {
//            throw new RuntimeException(e);
//        }
//        return resultSet;
//    }

    public ArrayList<Course> getCourses(){
        Statement statement;
        ResultSet resultSet = null;
        ArrayList<Course> course = new ArrayList<>();
        try {
            statement = this.conn.createStatement();
            resultSet = statement.executeQuery("SELECT * FROM course");
            while(resultSet.next()){
                String nombre = resultSet.getString("nombre");
                String descripcion = resultSet.getString("descripcion");
                int id = resultSet.getInt("id");
                course.add(new Course(nombre,descripcion,id));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return course;
    }
}
