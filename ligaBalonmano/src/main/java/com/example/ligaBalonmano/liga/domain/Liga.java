package com.example.ligaBalonmano.liga.domain;

import com.example.ligaBalonmano.equipo.domain.Equipo;

import java.util.ArrayList;
import java.util.List;

public class Liga {

    String nombre;
    List<Equipo> listaEquipos = new ArrayList<>();

    public Liga(String nombre, List<Equipo> listaEquipos) {
        this.nombre = nombre;
        this.listaEquipos = listaEquipos;
    }

    public Liga(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }
}
