CREATE DATABASE IF NOT EXISTS inventario_conveniencia
    CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci;

USE inventario_conveniencia;

CREATE TABLE IF NOT EXISTS productos (
    id BIGINT NOT NULL AUTO_INCREMENT,
    codigo_barras VARCHAR(30) NOT NULL,
    nombre VARCHAR(120) NOT NULL,
    categoria VARCHAR(60) NOT NULL,
    precio DECIMAL(10,2) NOT NULL,
    stock INT NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT uk_productos_codigo_barras UNIQUE (codigo_barras),
    CONSTRAINT chk_productos_precio CHECK (precio > 0),
    CONSTRAINT chk_productos_stock CHECK (stock >= 0)
);

INSERT INTO productos (codigo_barras, nombre, categoria, precio, stock) VALUES
    ('7501055300075', 'Coca-Cola Original 600 ml', 'Bebidas', 21.00, 48),
    ('7501011115613', 'Sabritas Originales 45 g', 'Botanas', 20.50, 35),
    ('7501000111206', 'Gansito Marinela 50 g', 'Panadería', 18.00, 26),
    ('7501055310883', 'Agua Purificada Ciel 1 L', 'Bebidas', 15.00, 60),
    ('7501030426035', 'Café Americano Andatti 16 oz', 'Cafetería', 28.00, 40),
    ('7501020512106', 'Leche Entera Lala 1 L', 'Lácteos', 29.50, 18),
    ('0041789002113', 'Sopa Instantánea Maruchan Camarón 64 g', 'Abarrotes', 19.00, 52),
    ('7501011131064', 'Doritos Nacho 61 g', 'Botanas', 22.00, 30),
    ('7501000153107', 'Pingüinos Marinela 80 g', 'Panadería', 24.00, 22),
    ('7501055329465', 'Powerade Moras 500 ml', 'Bebidas', 25.00, 27),
    ('7501008023624', 'Galletas Emperador Chocolate 109 g', 'Galletas', 23.50, 33),
    ('7501032910013', 'Refresco Sprite 600 ml', 'Bebidas', 20.00, 41)
ON DUPLICATE KEY UPDATE id = id;
