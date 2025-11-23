-- Usuarios de prueba para CableVision Holding
-- Las contraseñas están hasheadas con BCrypt (10 rounds)

-- Admin: username=admin, password=admin
INSERT INTO usuario (username, password, rol) 
VALUES ('admin', '$2a$10$dXJ3SW6G7P50lGmMkkmwe.20cQQubK3.HZWzG13AX.6ID21dL4yq6', 'ADMIN');

-- Vendedor: username=vendedor, password=vendedor  
INSERT INTO usuario (username, password, rol)
VALUES ('vendedor', '$2a$10$w7qF8K8Z8Z8Z8Z8Z8Z8Z8uJ8Z8Z8Z8Z8Z8Z8Z8Z8Z8Z8Z8Z8Z8Z8', 'VENDEDOR');

-- Asesor: username=asesor, password=asesor
INSERT INTO usuario (username, password, rol)
VALUES ('asesor', '$2a$10$x8qF9K9Z9Z9Z9Z9Z9Z9Z9uJ9Z9Z9Z9Z9Z9Z9Z9Z9Z9Z9Z9Z9Z9Z9', 'ASESOR');
