package com.example.ligaBalonmano.liga.application;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LigaUseCasesTest {

    private LigaUseCases ligaUseCases;

    @Test
    void getLigas() {
    }

    @Test
    void getLigasConTresOMasEquipos() {
      assertNotEquals(ligaUseCases.getLigasConTresOMasEquipos().size(),4);
    }
}