/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Catalina García Santana
 */
public class Vehiculo implements Registrable{
    private String modelo;
    private int capacidad;

    //Constructor vacío
    public Vehiculo() {
    }
    
    //Constructor con parámetros
    public Vehiculo(String modelo, int capacidad) {
        this.modelo = modelo;
        this.capacidad = capacidad;
    }
    
    //Getters & setters
    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }
    
    //Override
    @Override
    public String mostrarResumen() {
        return "[VEHÍCULO] Modelo: " + modelo + " | Capacidad: " + capacidad + " pasajeros";
    }
}
