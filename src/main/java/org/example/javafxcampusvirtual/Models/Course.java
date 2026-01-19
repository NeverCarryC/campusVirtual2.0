package org.example.javafxcampusvirtual.Models;

public class Course {
    private final String nombre;
    private final String descripcion;
    private final int id;

    public Course(String nombre, String descripcion, int id){
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.id = id;
    }

    /* getter */

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return "Course{" +
                "nombre='" + nombre + '\'' +
                ", descripcion='" + descripcion + '\'' +
                ", id=" + id +
                '}';
    }
}
