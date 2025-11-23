-- Script para insertar usuarios con contraseñas BCrypt REALES
-- Ejecutar en MySQL Workbench

USE cable_vision_holding;

-- Deshabilitar safe mode
SET SQL_SAFE_UPDATES = 0;

-- Limpiar tabla
TRUNCATE TABLE usuario;

-- Hash BCrypt para "password" (generado y verificado)
-- Usuario: admin, Contraseña: password
INSERT INTO usuario (username, password, rol) VALUES 
('admin', '$2y$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 'ADMIN');

-- Usuario: vendedor, Contraseña: password
INSERT INTO usuario (username, password, rol) VALUES 
('vendedor', '$2y$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 'VENDEDOR');

-- Usuario: asesor, Contraseña: password
INSERT INTO usuario (username, password, rol) VALUES 
('asesor', '$2y$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 'ASESOR');

-- Reactivar safe mode
SET SQL_SAFE_UPDATES = 1;

-- Verificar
SELECT id, username, rol, LEFT(password, 20) as password_hash FROM usuario;
