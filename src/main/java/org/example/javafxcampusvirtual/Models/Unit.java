package org.example.javafxcampusvirtual.Models;

import java.util.ArrayList;
import java.util.List;

public class Unit {
    private String unitName;
    private List<Item> coursewares = new ArrayList<>();
    private List<Item> assignments = new ArrayList<>();

    public Unit(String unitName) {
        this.unitName = unitName;
    }

    public void addCourseware(String name) {
        coursewares.add(new Item(name, "课件"));
    }

    public void addAssignment(String name) {
        assignments.add(new Item(name, "作业"));
    }

    public String getUnitName() { return unitName; }
    public List<Item> getCoursewares() { return coursewares; }
    public List<Item> getAssignments() { return assignments; }
}
