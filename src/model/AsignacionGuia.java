/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Catalina García Santana
 */
public class AsignacionGuia implements Registrable {
     
    //Constructor vacío
    private String sector;

    //Constructor con parámetros
    public AsignacionGuia(String sector) {
        this.sector = sector;
    }

    //Getters & setters
    public String getSector() {
        return sector;
    }

    public void setSector(String sector) {
        this.sector = sector;
    }
    
    //Override
    @Override
    public String mostrarResumen() {
        return "[ASIGNACIÓN GUÍA] Sector: " + sector;
    }
}

