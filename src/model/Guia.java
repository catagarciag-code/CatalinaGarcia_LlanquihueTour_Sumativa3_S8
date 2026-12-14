/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Catalina García Santana
 */
public class Guia implements Registrable{
    private  String nombre;
    private  String especialidad;

    //Constructor vacío
    public Guia() {
    }

    //Constructor con parámetros
    public Guia(String nombre, String especialidad) {
        this.nombre = nombre;
        this.especialidad = especialidad;
    }

    //Getters & setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }
    
    //Override
    @Override
    public String mostrarResumen() {
        return "[GUÍA] Nombre: " + nombre + " | Especialidad: " + especialidad;
    }
    
}
