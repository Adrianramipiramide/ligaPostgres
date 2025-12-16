package com.example.ligaBalonmano.equipo.domain;

import com.example.ligaBalonmano.jugador.domain.Jugador;

import java.util.List;

public interface EquipoRepository {

    public void mostrarEquipos();

    public List<Jugador> mostrarJugadoresDeUnEquipo(String nombreEquipo);


}
