package com.example.demo.persistencia;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class persistenciaDao {

    private static final String URL = "jdbc:postgresql://localhost:5432/mydatabase";
    private static final String USER = "myuser";
    private static final String PASSWORD = "secret";

    public static Connection getConnection() {
        try {
            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Conectado ao banco com sucesso!");
            return connection;
        } catch (SQLException e) {
            System.out.println("Erro ao conectar no banco!");
            e.printStackTrace();
            return null;
        }
    }
}
