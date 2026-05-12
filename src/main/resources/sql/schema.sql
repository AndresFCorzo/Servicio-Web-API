-- =====================================================
-- GESTOR EMPRESARIAL API - BASE DE DATOS
-- Tabla de usuarios para autenticación
-- =====================================================

-- Crear base de datos
CREATE DATABASE IF NOT EXISTS gestor_empresarial_db;
USE gestor_empresarial_db;

-- Tabla de usuarios
CREATE TABLE IF NOT EXISTS usuarios (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL UNIQUE,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    rol VARCHAR(20) NOT NULL DEFAULT 'USER',
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    ultimo_acceso TIMESTAMP NULL,
    activo BOOLEAN DEFAULT TRUE,
    INDEX idx_username (username),
    INDEX idx_email (email)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Insertar usuario de prueba
INSERT INTO usuarios (username, email, password, rol) VALUES
('admin', 'admin@gestorempresarial.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', 'ADMIN');

-- Nota: La contraseña para 'admin' es 'admin123' (encriptada con BCrypt)