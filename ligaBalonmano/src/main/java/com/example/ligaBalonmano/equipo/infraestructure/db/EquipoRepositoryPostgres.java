package com.example.ligaBalonmano.equipo.infraestructure.db;

import com.example.ligaBalonmano.equipo.domain.EquipoRepository;
import com.example.ligaBalonmano.jugador.domain.Jugador;

import java.util.List;

public class EquipoRepositoryPostgres implements EquipoRepository {
    @Override
    public void mostrarEquipos() {

    }

    @Override
    public List<Jugador> mostrarJugadoresDeUnEquipo(String nombreEquipo) {
        return List.of();
    }
}
