package com.sena.modelo;

// Modelo inmutable de la tabla clientes.
public record Cliente(int id, String nombre, String correo, String telefono) {}
