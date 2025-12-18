package com.example.ligaBalonmano.jugador.infraestructure.rest;

import com.example.ligaBalonmano.jugador.application.JugadorUseCases;
import com.example.ligaBalonmano.jugador.domain.Jugador;
import com.example.ligaBalonmano.jugador.infraestructure.db.JugadorRepositoryPostgres;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class JugadorRestController {

    private JugadorUseCases jugadorUseCases;

    public JugadorRestController(){
        this.jugadorUseCases = new JugadorUseCases(new JugadorRepositoryPostgres());
    }

    @GetMapping("/getJugadores")
    List<Jugador> mostrarJugadores(){
       return this.jugadorUseCases.mostrarJugadores();
    }

}
