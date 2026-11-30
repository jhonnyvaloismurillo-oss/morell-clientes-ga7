package com.sena.vista;

import com.sena.controlador.ClienteControlador;
import java.sql.SQLException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ClienteControlador controlador = new ClienteControlador();
        try (Scanner entrada = new Scanner(System.in)) {
            // Menú repetitivo: los errores no interrumpen la sesión.
            while (true) {
                System.out.println("\nMORELL CORP | Clientes\n1. Insertar\n2. Listar\n3. Actualizar\n4. Eliminar\n0. Salir");
                if (!entrada.hasNextLine()) return;
                try {
                    switch (entrada.nextLine().trim()) {
                        case "1" -> System.out.println("Cliente creado. ID: " + controlador.insertar(
                                leer(entrada, "Nombre"), leer(entrada, "Correo"), leer(entrada, "Teléfono")));
                        case "2" -> {
                            var clientes = controlador.listar();
                            if (clientes.isEmpty()) System.out.println("Sin clientes.");
                            clientes.forEach(System.out::println);
                        }
                        case "3" -> System.out.println(controlador.actualizar(
                                Integer.parseInt(leer(entrada, "ID")), leer(entrada, "Nombre"),
                                leer(entrada, "Correo"), leer(entrada, "Teléfono")) ? "Cliente actualizado." : "Sin cambios o ID inexistente.");
                        case "4" -> {
                            int id = Integer.parseInt(leer(entrada, "ID"));
                            if (leer(entrada, "Confirmar eliminación (s/n)").equalsIgnoreCase("s")) {
                                System.out.println(controlador.eliminar(id) ? "Cliente eliminado." : "ID inexistente.");
                            } else System.out.println("Operación cancelada.");
                        }
                        case "0" -> { return; }
                        default -> System.out.println("Opción inválida.");
                    }
                } catch (SQLException ex) {
                    System.out.println("Error de base de datos: " + ex.getMessage());
                } catch (IllegalArgumentException ex) {
                    System.out.println("Entrada inválida: " + ex.getMessage());
                } catch (java.util.NoSuchElementException ex) { return; }
            }
        }
    }
    private static String leer(Scanner entrada, String mensaje) {
        System.out.print(mensaje + ": ");
        return entrada.nextLine().trim();
    }
}
