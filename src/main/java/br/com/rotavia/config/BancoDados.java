package br.com.rotavia.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class BancoDados {

    private static final String URL =
            "jdbc:mysql://localhost:3307/rotavia?useSSL=false&serverTimezone=America/Sao_Paulo&allowPublicKeyRetrieval=true";

    private static final String USUARIO =
            System.getenv().getOrDefault("DB_USER", "root");

    private static final String SENHA =
            System.getenv("DB_PASSWORD");

    private BancoDados() {}

    public static Connection conectar() throws SQLException {
        if (SENHA == null || SENHA.isBlank()) {
            throw new SQLException("A variável DB_PASSWORD não foi configurada.");
        }

        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }
}
