package com.sena.controlador;

import com.sena.dao.ProveedorDao;
import com.sena.modelo.Proveedor;
import java.sql.SQLException;
import java.util.List;

public class ProveedorControlador {
    private final ProveedorDao dao = new ProveedorDao();

    public long insertar(Proveedor proveedor) throws SQLException {
        validar(proveedor);
        return dao.insertar(proveedor);
    }

    public List<Proveedor> listar() throws SQLException {
        return dao.listar();
    }

    public boolean actualizar(Proveedor proveedor) throws SQLException {
        validarId(proveedor.idProveedor());
        validar(proveedor);
        return dao.actualizar(proveedor);
    }

    public boolean eliminar(long idProveedor) throws SQLException {
        validarId(idProveedor);
        return dao.eliminar(idProveedor);
    }

    // Verifica obligatoriedad y longitud según la estructura GA6.
    private void validar(Proveedor proveedor) {
        validarCampo("NIT", proveedor.nit(), 20, true);
        validarCampo("Razón social", proveedor.razonSocial(), 120, true);
        validarCampo("Contacto", proveedor.contacto(), 100, false);
        validarCampo("Teléfono", proveedor.telefono(), 20, false);
        validarCampo("Correo", proveedor.correo(), 120, false);
        validarCampo("Dirección", proveedor.direccion(), 180, false);
        if (proveedor.correo() != null && !proveedor.correo().matches("[^\\s@]+@[^\\s@]+\\.[^\\s@]+")) {
            throw new IllegalArgumentException("Correo inválido.");
        }
    }

    private void validarCampo(String campo, String valor, int maximo, boolean obligatorio) {
        if ((obligatorio && (valor == null || valor.isBlank())) || (valor != null && valor.length() > maximo)) {
            throw new IllegalArgumentException("Valor inválido: " + campo);
        }
    }

    private void validarId(long idProveedor) {
        if (idProveedor <= 0 || idProveedor > 4294967295L) throw new IllegalArgumentException("ID inválido.");
    }
}
