package com.example.ligaBalonmano.liga.infraestructure.rest;

import com.example.ligaBalonmano.liga.application.LigaUseCases;
import com.example.ligaBalonmano.liga.domain.Liga;
import com.example.ligaBalonmano.liga.infraestructure.db.LigaPostgresSQL;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class LigaRestController {
    private LigaUseCases ligaUseCases;

    public LigaRestController(){
        this.ligaUseCases = new LigaUseCases(new LigaPostgresSQL());
    }
    @GetMapping("/getLigas")
    List<Liga> getLigas(){
        return ligaUseCases.getLigas();
    }

    @GetMapping("/getLigas/completas")
        List<Liga> getLigasComp(){
            return ligaUseCases.getLigasConTresOMasEquipos();
        }


}
