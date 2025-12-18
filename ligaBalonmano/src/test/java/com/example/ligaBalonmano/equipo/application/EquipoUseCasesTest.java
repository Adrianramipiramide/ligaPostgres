package com.example.ligaBalonmano.equipo.application;

import com.example.ligaBalonmano.equipo.infraestructure.db.EquipoRepositoryPostgres;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EquipoUseCasesTest {

    private EquipoUseCases equipoUseCases;

    public EquipoUseCasesTest(){
        this.equipoUseCases = new EquipoUseCases(new EquipoRepositoryPostgres());
    }
    @Test
    void getEquipos() {

        assertNotEquals(10000,this.equipoUseCases.getEquipos().size());
    }

    @Test
    void getJugadoresEquipo() {
        assertNotEquals(30,this.equipoUseCases.getJugadoresEquipo("SD Huesca").size());
    }

}