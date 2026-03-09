package com.danieldev.login.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {

    private static final String URL =
            "jdbc:postgresql://localhost:5432/conexao";

    private static final String USUARIO = "postgres";
    private static final String SENHA = "0602";

    public static Connection conectar() {

        try {

            Connection conn = DriverManager.getConnection(
                    URL,
                    USUARIO,
                    SENHA
            );

            System.out.println("Conectado ao PostgreSQL!");

            return conn;

        } catch (SQLException e) {

            System.out.println("Erro na conexão com banco");

            e.printStackTrace();

            return null;
        }
    }
}