package com.sena.vista;

import com.sena.controlador.ProveedorControlador;
import com.sena.modelo.Proveedor;
import java.sql.SQLException;
import java.util.Scanner;

public class ProveedorMain {
    public static void main(String[] args) {
        ProveedorControlador controlador = new ProveedorControlador();
        try (Scanner entrada = new Scanner(System.in)) {
            while (true) {
                System.out.println("\nMORELL CORP | Proveedores\n1. Insertar\n2. Listar\n3. Actualizar\n4. Eliminar\n0. Salir");
                if (!entrada.hasNextLine()) return;
                String opcion = entrada.nextLine().trim();
                try {
                    switch (opcion) {
                        case "1" -> System.out.println("Proveedor creado. ID: " + controlador.insertar(leerProveedor(entrada, 0)));
                        case "2" -> {
                            var proveedores = controlador.listar();
                            if (proveedores.isEmpty()) System.out.println("Sin proveedores.");
                            else proveedores.forEach(System.out::println);
                        }
                        case "3" -> {
                            long id = Long.parseLong(leer(entrada, "ID"));
                            System.out.println(controlador.actualizar(leerProveedor(entrada, id)) ? "Proveedor actualizado." : "ID no encontrado.");
                        }
                        case "4" -> {
                            long id = Long.parseLong(leer(entrada, "ID"));
                            if ("s".equalsIgnoreCase(leer(entrada, "Confirmar eliminación (s/n)"))) {
                                System.out.println(controlador.eliminar(id) ? "Proveedor eliminado." : "ID no encontrado.");
                            } else System.out.println("Operación cancelada.");
                        }
                        case "0" -> { return; }
                        default -> System.out.println("Opción inválida.");
                    }
                } catch (SQLException | IllegalArgumentException ex) {
                    System.out.println("Error: " + ex.getMessage());
                }
            }
        }
    }

    // Los campos opcionales vacíos se guardan como NULL.
    private static Proveedor leerProveedor(Scanner entrada, long id) {
        String nit = leer(entrada, "NIT");
        String razonSocial = leer(entrada, "Razón social");
        String contacto = opcional(entrada, "Contacto");
        String telefono = opcional(entrada, "Teléfono");
        String correo = opcional(entrada, "Correo");
        String direccion = opcional(entrada, "Dirección");
        String estado = leer(entrada, "Estado (1 activo, 0 inactivo)");
        if (!estado.equals("1") && !estado.equals("0")) throw new IllegalArgumentException("Estado inválido.");
        return new Proveedor(id, nit, razonSocial, contacto, telefono, correo, direccion, estado.equals("1"));
    }

    private static String leer(Scanner entrada, String etiqueta) {
        System.out.print(etiqueta + ": ");
        return entrada.nextLine().trim();
    }

    private static String opcional(Scanner entrada, String etiqueta) {
        String valor = leer(entrada, etiqueta + " (opcional)");
        return valor.isEmpty() ? null : valor;
    }
}
