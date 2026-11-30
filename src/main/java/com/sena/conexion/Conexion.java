package com.sena.conexion;

import java.sql.*;

public final class Conexion {
    private Conexion() {}

    // Las credenciales se leen del entorno, nunca del repositorio.
    public static Connection abrir() throws SQLException {
        String url = System.getenv().getOrDefault("DB_URL", "jdbc:mysql://localhost:3306/morell_crud_demo");
        String usuario = System.getenv().getOrDefault("DB_USER", "morell_app");
        String clave = System.getenv("DB_PASSWORD");
        if (clave == null || clave.isBlank()) {
            throw new SQLException("Configure DB_PASSWORD antes de ejecutar.");
        }
        return DriverManager.getConnection(url, usuario, clave);
    }
}
