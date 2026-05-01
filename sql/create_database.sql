-- ============================================================
--  Script de Base de Datos para Calculadora IMC
--  Ejecutar en MySQL antes de desplegar la aplicacion
-- ============================================================

CREATE DATABASE IF NOT EXISTS Registros_IMC
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE Registros_IMC;

CREATE TABLE IF NOT EXISTS historicos_IMC (
    id      INT            AUTO_INCREMENT PRIMARY KEY,
    Nombre  VARCHAR(100)   NOT NULL,
    Edad    INT            NOT NULL,
    Altura  DECIMAL(5,2)   NOT NULL COMMENT 'Altura en centimetros',
    Peso    DECIMAL(5,2)   NOT NULL COMMENT 'Peso en kilogramos',
    Sexo    VARCHAR(20)    NOT NULL,
    IMC     DECIMAL(5,2)   NOT NULL
);

-- Datos de prueba (opcional)
-- INSERT INTO historicos_IMC (Nombre, Edad, Altura, Peso, Sexo, IMC)
-- VALUES ('Juan Perez', 25, 175.00, 70.00, 'Masculino', 22.86);
