-- ==================================================
-- Script de configuración inicial para TallerMVCSpring
-- ==================================================

-- 1. Crear la base de datos (si no existe)
CREATE DATABASE IF NOT EXISTS TallerMVCSpring;

-- 2. Usar la base de datos
USE TallerMVCSpring;

-- 3. Verificar que la tabla usuarios fue creada por Hibernate
-- (Spring Boot la crea automáticamente al iniciar)
SHOW TABLES;

-- 4. Insertar usuario inicial para autenticación
-- Username: admin
-- Password: admin123 (codificada con BCrypt)
INSERT INTO usuarios (nombre, apellido, user, password) 
VALUES ('Admin', 'Sistema', 'admin', '$2a$10$YYPyZ8seO84OZN8HZLU9T.HrvP3uPH.0hF4qwQqN2MvLGKQQvQSu')
ON DUPLICATE KEY UPDATE nombre='Admin';

-- 5. Verificar que el usuario se insertó correctamente
SELECT id, nombre, apellido, user, 
       SUBSTRING(password, 1, 30) as password_bcrypt
FROM usuarios;

-- ==================================================
-- Consultas útiles para pruebas
-- ==================================================

-- Ver todos los usuarios
SELECT * FROM usuarios;

-- Contar usuarios
SELECT COUNT(*) as total_usuarios FROM usuarios;

-- Buscar usuario por username
SELECT * FROM usuarios WHERE user = 'admin';

-- Eliminar todos los usuarios (¡CUIDADO! Esto borra todo)
-- DELETE FROM usuarios;

-- Reiniciar el auto_increment
-- ALTER TABLE usuarios AUTO_INCREMENT = 1;
