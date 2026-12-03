-- ============================================================
-- MONILA - Script del módulo de usuarios (tabla perfiles)
-- Motor: MySQL 8.x
-- ============================================================
CREATE DATABASE IF NOT EXISTS monila
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE monila;

CREATE TABLE IF NOT EXISTS perfiles (
    id_perfil       INT UNSIGNED  NOT NULL AUTO_INCREMENT,
    nombre          VARCHAR(100)  NOT NULL,
    cedula          VARCHAR(10)   NOT NULL,
    telefono        VARCHAR(10)   NOT NULL,
    correo          VARCHAR(120)  NOT NULL,
    clave_hash      VARCHAR(200)  NOT NULL,
    rol             ENUM('cliente','administrador','cajero','cocina','domiciliario')
                                  NOT NULL DEFAULT 'cliente',
    estado          TINYINT(1)    NOT NULL DEFAULT 1,
    fecha_registro  TIMESTAMP     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id_perfil),
    CONSTRAINT uq_perfiles_cedula UNIQUE (cedula),
    CONSTRAINT uq_perfiles_correo UNIQUE (correo)
) ENGINE = InnoDB;
