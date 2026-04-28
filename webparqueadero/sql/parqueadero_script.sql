-- ================================================================
-- SCRIPT DE BASE DE DATOS - SISTEMA DE PARQUEADERO
-- Parcial 2 - Programación Web 5:00 PM
-- ================================================================

-- Crear base de datos
CREATE DATABASE IF NOT EXISTS parqueadero
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE parqueadero;

-- ================================================================
-- TABLA: tipo_vehiculo
-- ================================================================
CREATE TABLE IF NOT EXISTS tipo_vehiculo (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre      VARCHAR(50)  NOT NULL UNIQUE,
    descripcion VARCHAR(200)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ================================================================
-- TABLA: usuario
-- ================================================================
CREATE TABLE IF NOT EXISTS usuario (
    id       BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre   VARCHAR(100) NOT NULL,
    username VARCHAR(50)  NOT NULL UNIQUE,
    email    VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    rol      ENUM('ADMINISTRADOR','ACOMODADOR','CLIENTE') NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ================================================================
-- TABLA: entrada_vehiculo
-- ================================================================
CREATE TABLE IF NOT EXISTS entrada_vehiculo (
    id               BIGINT AUTO_INCREMENT PRIMARY KEY,
    placa            VARCHAR(6)   NOT NULL,
    hora_entrada     DATETIME     NOT NULL,
    hora_salida      DATETIME     NULL,
    ubicacion        VARCHAR(20)  NOT NULL,
    tipo_vehiculo_id BIGINT       NOT NULL,
    activo           BOOLEAN      NOT NULL DEFAULT TRUE,
    CONSTRAINT fk_tipo_vehiculo
        FOREIGN KEY (tipo_vehiculo_id) REFERENCES tipo_vehiculo(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ================================================================
-- DATOS INICIALES: Tipos de vehículo
-- ================================================================
INSERT INTO tipo_vehiculo (nombre, descripcion) VALUES
    ('Automóvil',   'Vehículo de 4 ruedas para uso personal'),
    ('Motocicleta', 'Vehículo de 2 ruedas motorizado'),
    ('Camioneta',   'Vehículo SUV o pickup'),
    ('Bus',         'Vehículo de transporte público'),
    ('Camión',      'Vehículo de carga pesada'),
    ('Bicicleta',   'Vehículo no motorizado de 2 ruedas')
ON DUPLICATE KEY UPDATE nombre = nombre;

-- ================================================================
-- DATOS INICIALES: Usuarios
-- Contraseñas cifradas con BCrypt:
--   admin123    -> $2a$10$xd8OO/9BKobNVonhxQW3Se.YbZUl1XqjStcH5KPk.JH5qX7kvPRha
--   acomo123    -> $2a$10$5sNlITVYpCJ/VeFGZ/DOmunpBbAJvuVbHv1kZk/JUm2pGUhJqn2me
--   cliente123  -> $2a$10$vqGqJL1XPi58HxnmEH4Jw.z6pQ0g5Nkx0W3rKOPzjJniTvD0nZKu
-- ================================================================
INSERT INTO usuario (nombre, username, email, password, rol) VALUES
    ('Administrador Principal', 'admin',       'admin@parqueadero.com',
     '$2a$10$xd8OO/9BKobNVonhxQW3Se.YbZUl1XqjStcH5KPk.JH5qX7kvPRha', 'ADMINISTRADOR'),
    ('Carlos Acomodador',       'acomodador1', 'acomodador@parqueadero.com',
     '$2a$10$5sNlITVYpCJ/VeFGZ/DOmunpBbAJvuVbHv1kZk/JUm2pGUhJqn2me', 'ACOMODADOR'),
    ('María Cliente',           'cliente1',    'cliente@parqueadero.com',
     '$2a$10$vqGqJL1XPi58HxnmEH4Jw.z6pQ0g5Nkx0W3rKOPzjJniTvD0nZKu', 'CLIENTE')
ON DUPLICATE KEY UPDATE username = username;

-- ================================================================
-- DATOS DE PRUEBA: Entradas de vehículos
-- ================================================================
INSERT INTO entrada_vehiculo (placa, hora_entrada, hora_salida, ubicacion, tipo_vehiculo_id, activo)
SELECT 'ABC123', NOW() - INTERVAL 3 HOUR, NULL,                        'A-1',  1, TRUE
WHERE NOT EXISTS (SELECT 1 FROM entrada_vehiculo WHERE placa = 'ABC123' AND activo = TRUE);

INSERT INTO entrada_vehiculo (placa, hora_entrada, hora_salida, ubicacion, tipo_vehiculo_id, activo)
SELECT 'XYZ456', NOW() - INTERVAL 5 HOUR, NOW() - INTERVAL 1 HOUR,    'B-12', 2, FALSE
WHERE NOT EXISTS (SELECT 1 FROM entrada_vehiculo WHERE placa = 'XYZ456');

INSERT INTO entrada_vehiculo (placa, hora_entrada, hora_salida, ubicacion, tipo_vehiculo_id, activo)
SELECT 'DEF789', NOW() - INTERVAL 1 HOUR, NULL,                        'CS-3', 1, TRUE
WHERE NOT EXISTS (SELECT 1 FROM entrada_vehiculo WHERE placa = 'DEF789' AND activo = TRUE);

INSERT INTO entrada_vehiculo (placa, hora_entrada, hora_salida, ubicacion, tipo_vehiculo_id, activo)
SELECT 'MNO321', NOW() - INTERVAL 2 HOUR, NULL,                        'A-5',  3, TRUE
WHERE NOT EXISTS (SELECT 1 FROM entrada_vehiculo WHERE placa = 'MNO321' AND activo = TRUE);

-- ================================================================
-- Verificar datos insertados
-- ================================================================
SELECT 'Tipos de vehículo' AS tabla, COUNT(*) AS registros FROM tipo_vehiculo
UNION ALL
SELECT 'Usuarios',           COUNT(*) FROM usuario
UNION ALL
SELECT 'Entradas',           COUNT(*) FROM entrada_vehiculo;
