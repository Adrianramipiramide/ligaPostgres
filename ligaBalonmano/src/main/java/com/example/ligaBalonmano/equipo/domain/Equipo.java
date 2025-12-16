package com.example.ligaBalonmano.equipo.domain;

public class Equipo {

    String nombre;
    String localidad;
    String liga;

    public Equipo(String nombre, String localidad,String liga) {
        this.nombre = nombre;
        this.localidad = localidad;
        this.liga = liga;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getLocalidad() {
        return localidad;
    }

    public void setLocalidad(String localidad) {
        this.localidad = localidad;
    }

    @Override
    public String toString() {
        return "Equipo{" +
                "nombre='" + nombre + '\'' +
                ", localidad='" + localidad + '\'' +
                '}';
    }
}
