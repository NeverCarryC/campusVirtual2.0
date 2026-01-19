package org.example.javafxcampusvirtual.Core;


import org.example.javafxcampusvirtual.Models.Course;

import java.util.ArrayList;

public class AppState {
    private static AppState instance;
    private final ViewFactory viewFactory;
    private final DatabaseDriver databaseDriver;
    /*
    * Alumno datos section
    * */
    private ArrayList<Course> allCourses;




    /* Alumno menthods */
    public void setAllCourses(){
        allCourses = databaseDriver.getCourses();
    }

    public ArrayList<Course> getAllCourses() {
        return allCourses;
    }

    // constructor
    private AppState(){
        this.viewFactory = new ViewFactory();
        this.databaseDriver = new DatabaseDriver();
        allCourses = new ArrayList<>();
    }


    /* getter */
    public ViewFactory getViewFactory() {
        return viewFactory;
    }
    public DatabaseDriver getDatabaseDriver() { return databaseDriver;}
    /* instance */
    public static synchronized AppState getInstance(){
        if(instance == null) instance = new AppState();
        return instance;
    }
}
