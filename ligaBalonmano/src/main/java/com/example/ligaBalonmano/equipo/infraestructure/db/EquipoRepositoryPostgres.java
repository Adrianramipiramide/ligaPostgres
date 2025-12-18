package com.example.ligaBalonmano.equipo.infraestructure.db;

import com.example.ligaBalonmano.context.PostgresDBConnection;
import com.example.ligaBalonmano.equipo.domain.Equipo;
import com.example.ligaBalonmano.equipo.domain.EquipoRepository;
import com.example.ligaBalonmano.jugador.domain.Jugador;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EquipoRepositoryPostgres implements EquipoRepository {
    @Override
    public List<Equipo> mostrarEquipos() {
        List<Equipo> listaEquipos = new ArrayList<>();
        String consulta = "select * from Equipo";
        try{
            PreparedStatement statement = PostgresDBConnection.getInstance().prepareStatement(consulta);
            ResultSet rs = statement.executeQuery();
            while (rs.next()){
                listaEquipos.add(new Equipo(rs.getString("nombre"),rs.getString("localidad"),rs.getString("nombreliga")));
            }

        }catch (SQLException e){
            e.printStackTrace();
        }
        return listaEquipos;
    }

    @Override
    public List<Jugador> mostrarJugadoresDeUnEquipo(String nombreEquipo) {
        List<Jugador> listaJugadores = new ArrayList<>();
        String consulta = "select * from Jugador where nombreequipo like ?";
        try{
            PreparedStatement statement = PostgresDBConnection.getInstance().prepareStatement(consulta);
            statement.setString(1,nombreEquipo);
            ResultSet rs = statement.executeQuery();
            while (rs.next()){
                listaJugadores.add(new Jugador(rs.getString("dni"),rs.getString("nombre"),rs.getDate("fechanacimiento"),rs.getString("condicionfisica"),rs.getString("nombreequipo")));
            }

        }catch (SQLException e){
            e.printStackTrace();
        }
        return listaJugadores;
    }
}
