package com.example.ligaBalonmano.liga.infraestructure.db;

import com.example.ligaBalonmano.context.PostgresDBConnection;
import com.example.ligaBalonmano.liga.domain.Liga;
import com.example.ligaBalonmano.liga.domain.LigaRepository;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class LigaPostgresSQL implements LigaRepository {
    @Override
    public List<Liga> getLigas() {
        List <Liga> listaLigas = new ArrayList<>();
        String consulta = "select * from Liga";
        try{
            PreparedStatement statement = PostgresDBConnection.getInstance().prepareStatement(consulta);
           ResultSet rs = statement.executeQuery();
           while(rs.next()){
               listaLigas.add(new Liga(rs.getString("nombre")));
           }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return listaLigas;
    }

    @Override
    public List<Liga> getLigasTresEquiposOMas() {
        List<Liga> listaLigas = new ArrayList<>();
        String consulta = "select nombreLiga from Equipo group by nombreliga having count(nombre) > 3";
        try{
            PreparedStatement statement = PostgresDBConnection.getInstance().prepareStatement(consulta);
            ResultSet rs = statement.executeQuery();
            while (rs.next()){
                listaLigas.add(new Liga(rs.getString("nombreliga")));
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return listaLigas;
    }
}
