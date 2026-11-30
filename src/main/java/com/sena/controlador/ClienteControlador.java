package com.sena.controlador;

import com.sena.dao.ClienteDao;
import com.sena.modelo.Cliente;
import java.sql.SQLException;
import java.util.List;

public class ClienteControlador {
    private final ClienteDao dao = new ClienteDao();

    // Valida entradas antes de enviarlas a la capa de persistencia.
    private Cliente validar(int id, String nombre, String correo, String telefono) {
        nombre = nombre.trim(); correo = correo.trim(); telefono = telefono.trim();
        if (nombre.isEmpty() || nombre.length() > 120 || correo.length() > 150
                || !correo.matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+")
                || !telefono.matches("[0-9+() -]{7,25}")) {
            throw new IllegalArgumentException("Nombre, correo o teléfono inválido.");
        }
        return new Cliente(id, nombre, correo, telefono);
    }

    public int insertar(String nombre, String correo, String telefono) throws SQLException {
        return dao.insertar(validar(0, nombre, correo, telefono));
    }
    public List<Cliente> listar() throws SQLException { return dao.listar(); }
    public boolean actualizar(int id, String nombre, String correo, String telefono) throws SQLException {
        validarId(id);
        return dao.actualizar(validar(id, nombre, correo, telefono));
    }
    public boolean eliminar(int id) throws SQLException {
        validarId(id);
        return dao.eliminar(id);
    }
    private void validarId(int id) {
        if (id <= 0) throw new IllegalArgumentException("El ID debe ser positivo.");
    }
}
