package com.example.ligaBalonmano.liga.application;

import com.example.ligaBalonmano.liga.domain.Liga;
import com.example.ligaBalonmano.liga.domain.LigaRepository;

import java.util.List;

public class LigaUseCases {

    private LigaRepository ligaRepository;

    public LigaUseCases(LigaRepository ligaRepository){
        this.ligaRepository = ligaRepository;
    }

    public List<Liga> getLigas(){
        return this.ligaRepository.getLigas();
    }

    public List<Liga> getLigasConTresOMasEquipos(){
        return this.ligaRepository.getLigasTresEquiposOMas();
    }
}
