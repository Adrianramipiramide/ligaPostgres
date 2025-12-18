package com.example.ligaBalonmano.jugador.infraestructure.db;

import com.example.ligaBalonmano.context.PostgresDBConnection;
import com.example.ligaBalonmano.jugador.domain.Jugador;
import com.example.ligaBalonmano.jugador.domain.JugadorRepository;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class JugadorRepositoryPostgres implements JugadorRepository {
    @Override
    public List<Jugador> mostrarJugadores() {
        List<Jugador> listaJugadores = new ArrayList<>();
        String consulta = "select * from Jugador";
        try{
            PreparedStatement statement = PostgresDBConnection.getInstance().prepareStatement(consulta);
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
