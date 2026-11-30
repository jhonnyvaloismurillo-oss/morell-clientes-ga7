package com.sena.modelo;

// Representa los ocho atributos del diccionario de datos GA6.
public record Proveedor(long idProveedor, String nit, String razonSocial,
                        String contacto, String telefono, String correo,
                        String direccion, boolean estado) {}
