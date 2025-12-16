package com.example.ligaBalonmano.jugador.infraestructure.db;

import com.example.ligaBalonmano.jugador.domain.Jugador;
import com.example.ligaBalonmano.jugador.domain.JugadorRepository;

import java.util.List;

public class JugadorRepositoryPostgres implements JugadorRepository {
    @Override
    public List<Jugador> mostrarJugadores() {
        return List.of();
    }
}
