package com.example.ligaBalonmano.equipo.infraestructure.rest;

import com.example.ligaBalonmano.equipo.application.EquipoUseCases;
import com.example.ligaBalonmano.equipo.domain.Equipo;
import com.example.ligaBalonmano.equipo.infraestructure.db.EquipoRepositoryPostgres;
import com.example.ligaBalonmano.jugador.domain.Jugador;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class EquipoRestController {

    private EquipoUseCases equipoUseCases;


    public EquipoRestController(){
        this.equipoUseCases = new EquipoUseCases(new EquipoRepositoryPostgres());
    }

    @GetMapping("/getEquipos")
    List<Equipo> getEquipos(){

      return this.equipoUseCases.getEquipos();

    }

    @PostMapping("/jugadores/{equipo}")
    List<Jugador> listaJugadoresdeUnEquipoo(@PathVariable String equipo){

        return this.equipoUseCases.getJugadoresEquipo(equipo);

    }
}
