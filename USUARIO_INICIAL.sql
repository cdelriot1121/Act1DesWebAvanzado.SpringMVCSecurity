-- Usuario inicial para poder autenticarse y crear más usuarios
-- Username: admin
-- Password: admin123
-- La contraseña está codificada con BCrypt

INSERT INTO usuarios (nombre, apellido, user, password) 
VALUES ('Admin', 'Sistema', 'admin', '$2a$10$YYPyZ8seO84OZN8HZLU9T.HrvP3uPH.0hF4qwQqN2MvLGKKQQvQSu')
ON DUPLICATE KEY UPDATE nombre='Admin';
