package com.example.ligaBalonmano.jugador.domain;

import java.sql.Date;

public class Jugador {
    String dni;
    String nombre;
    Date fechaNacimiento;
    String condicionFisica;
    String nombreEquipo;

    public Jugador(String dni, String nombre, Date fechaNacimiento, String condicionFisica,String nombreEquipo) {
        this.dni = dni;
        this.nombre = nombre;
        this.fechaNacimiento = fechaNacimiento;
        this.condicionFisica = condicionFisica;
        this.nombreEquipo = nombreEquipo;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Date getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(Date fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getCondicionFisica() {
        return condicionFisica;
    }

    public void setCondicionFisica(String condicionFisica) {
        this.condicionFisica = condicionFisica;
    }

    @Override
    public String toString() {
        return "Jugador{" +
                "dni='" + dni + '\'' +
                ", nombre='" + nombre + '\'' +
                ", fechaNacimiento=" + fechaNacimiento +
                ", condicionFisica='" + condicionFisica + '\'' +
                '}';
    }
}
