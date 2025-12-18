package com.example.ligaBalonmano.jugador.application;

import com.example.ligaBalonmano.jugador.domain.Jugador;
import com.example.ligaBalonmano.jugador.domain.JugadorRepository;

import java.util.List;

public class JugadorUseCases {
    private JugadorRepository jugadorRepository;

    public JugadorUseCases(JugadorRepository jugadorRepository){
        this.jugadorRepository = jugadorRepository;
    }

    public List<Jugador> mostrarJugadores(){
        return this.jugadorRepository.mostrarJugadores();
    }

}
