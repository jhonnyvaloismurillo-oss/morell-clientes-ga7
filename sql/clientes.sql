-- Esquema aislado de demostración; no modifica la BD original.
CREATE DATABASE IF NOT EXISTS morell_crud_demo CHARACTER SET utf8mb4;
USE morell_crud_demo;
CREATE TABLE IF NOT EXISTS clientes (
    id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(120) NOT NULL,
    correo VARCHAR(150) NOT NULL UNIQUE,
    telefono VARCHAR(25) NOT NULL
);
