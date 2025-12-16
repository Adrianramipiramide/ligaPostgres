package com.example.ligaBalonmano.context;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class PostgresDBConnection {

        private static Connection conexion;

        private PostgresDBConnection() {
        }

        public static Connection getInstance() {

            if (conexion == null) {
                try {
                    conexion = DriverManager.getConnection("jdbc:postgresql://database-2.cmnw02d6ukoi.us-east-1.rds.amazonaws.com/liga","postgres","monzon2025");
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            return conexion;

    }

}