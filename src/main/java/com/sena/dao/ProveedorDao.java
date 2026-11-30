package com.sena.dao;

import com.sena.conexion.Conexion;
import com.sena.modelo.Proveedor;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProveedorDao {
    // Las consultas parametrizadas separan los datos del SQL.
    public long insertar(Proveedor proveedor) throws SQLException {
        String sql = "INSERT INTO proveedor (nit, razon_social, contacto, telefono, correo, direccion, estado) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = Conexion.abrir();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            asignarDatos(ps, proveedor);
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return rs.getLong(1);
                throw new SQLException("No se obtuvo el identificador generado.");
            }
        }
    }

    public List<Proveedor> listar() throws SQLException {
        List<Proveedor> proveedores = new ArrayList<>();
        String sql = "SELECT * FROM proveedor ORDER BY id_proveedor";
        try (Connection con = Conexion.abrir();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                proveedores.add(new Proveedor(rs.getLong("id_proveedor"), rs.getString("nit"),
                    rs.getString("razon_social"), rs.getString("contacto"), rs.getString("telefono"),
                    rs.getString("correo"), rs.getString("direccion"), rs.getBoolean("estado")));
            }
        }
        return proveedores;
    }

    public boolean actualizar(Proveedor proveedor) throws SQLException {
        String sql = "UPDATE proveedor SET nit=?, razon_social=?, contacto=?, telefono=?, correo=?, direccion=?, estado=? WHERE id_proveedor=?";
        try (Connection con = Conexion.abrir(); PreparedStatement ps = con.prepareStatement(sql)) {
            asignarDatos(ps, proveedor);
            ps.setLong(8, proveedor.idProveedor());
            return ps.executeUpdate() > 0;
        }
    }

    // Eliminación física solo de registros de prueba sin dependencias.
    public boolean eliminar(long idProveedor) throws SQLException {
        try (Connection con = Conexion.abrir();
             PreparedStatement ps = con.prepareStatement("DELETE FROM proveedor WHERE id_proveedor=?")) {
            ps.setLong(1, idProveedor);
            return ps.executeUpdate() > 0;
        }
    }

    private void asignarDatos(PreparedStatement ps, Proveedor proveedor) throws SQLException {
        ps.setString(1, proveedor.nit());
        ps.setString(2, proveedor.razonSocial());
        ps.setString(3, proveedor.contacto());
        ps.setString(4, proveedor.telefono());
        ps.setString(5, proveedor.correo());
        ps.setString(6, proveedor.direccion());
        ps.setBoolean(7, proveedor.estado());
    }
}
