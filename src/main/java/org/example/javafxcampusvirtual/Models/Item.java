package org.example.javafxcampusvirtual.Models;

public class Item {
    String name;
    String type; // "课件" 或 "作业"
    public Item(String name, String type) { this.name = name; this.type = type; }
    public String getName() { return name; }
    public String getType() { return type; }
}
