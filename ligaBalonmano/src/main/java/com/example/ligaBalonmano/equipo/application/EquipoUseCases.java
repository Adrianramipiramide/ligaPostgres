package com.example.ligaBalonmano.equipo.application;

import com.example.ligaBalonmano.equipo.domain.Equipo;
import com.example.ligaBalonmano.equipo.domain.EquipoRepository;
import com.example.ligaBalonmano.jugador.domain.Jugador;

import java.util.List;

public class EquipoUseCases {

    //junta los metodos de la interfaz(las consultas) para ejecutar varias a la vez. Desde el controller se llama a los casos de uso de esta clase.

    private EquipoRepository equipoRepository;

    public EquipoUseCases (EquipoRepository equipoRepository){
        this.equipoRepository = equipoRepository;
    }

    public List<Equipo> getEquipos(){
       return this.equipoRepository.mostrarEquipos();
    };

    public List<Jugador> getJugadoresEquipo(String equipo){
        return this.equipoRepository.mostrarJugadoresDeUnEquipo(equipo);
    }
}
