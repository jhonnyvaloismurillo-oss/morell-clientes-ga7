package com.sena.dao;

import com.sena.conexion.Conexion;
import com.sena.modelo.Cliente;
import java.sql.*;
import java.util.*;

public class ClienteDao {
    // PreparedStatement separa los datos de las instrucciones SQL.
    public int insertar(Cliente cliente) throws SQLException {
        String sql = "INSERT INTO clientes (nombre, correo, telefono) VALUES (?, ?, ?)";
        try (Connection con = Conexion.abrir();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            asignarDatos(ps, cliente);
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
                throw new SQLException("No se obtuvo el ID generado.");
            }
        }
    }

    public List<Cliente> listar() throws SQLException {
        List<Cliente> clientes = new ArrayList<>();
        try (Connection con = Conexion.abrir();
             PreparedStatement ps = con.prepareStatement("SELECT id, nombre, correo, telefono FROM clientes ORDER BY id");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                clientes.add(new Cliente(rs.getInt("id"), rs.getString("nombre"),
                        rs.getString("correo"), rs.getString("telefono")));
            }
        }
        return clientes;
    }

    public boolean actualizar(Cliente cliente) throws SQLException {
        String sql = "UPDATE clientes SET nombre=?, correo=?, telefono=? WHERE id=?";
        try (Connection con = Conexion.abrir(); PreparedStatement ps = con.prepareStatement(sql)) {
            asignarDatos(ps, cliente);
            ps.setInt(4, cliente.id());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean eliminar(int id) throws SQLException {
        try (Connection con = Conexion.abrir();
             PreparedStatement ps = con.prepareStatement("DELETE FROM clientes WHERE id=?")) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    // Reutiliza el orden de parámetros de INSERT y UPDATE.
    private void asignarDatos(PreparedStatement ps, Cliente cliente) throws SQLException {
        ps.setString(1, cliente.nombre());
        ps.setString(2, cliente.correo());
        ps.setString(3, cliente.telefono());
    }
}
