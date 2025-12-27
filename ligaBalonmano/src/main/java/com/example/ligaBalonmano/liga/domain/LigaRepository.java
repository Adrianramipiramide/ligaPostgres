package com.example.ligaBalonmano.liga.domain;

import java.util.List;

public interface LigaRepository {

    List<Liga> getLigas();

    List<Liga> getLigasTresEquiposOMas();
}
