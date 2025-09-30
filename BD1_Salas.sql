create database BD1_Salas;
use BD1_Salas;

CREATE TABLE categoria (
    id_cate INT PRIMARY KEY AUTO_INCREMENT,
    descripcion VARCHAR(50) NOT NULL,
    frecuencia_compra VARCHAR(30) NOT NULL
);

INSERT INTO categoria (descripcion, frecuencia_compra)
VALUES 
('Electrónicos', 'Mensual'),
('Ropa', 'Semanal'),
('Alimentos', 'Diario');

CREATE TABLE productos (
    id_prod INT PRIMARY KEY AUTO_INCREMENT,
    nom_prod VARCHAR(100) NOT NULL,
    id_cate INT NOT NULL,
    stock_actual INT DEFAULT 0,
    FOREIGN KEY (id_cate) REFERENCES categoria(id_cate)
);

INSERT INTO productos (nom_prod, id_cate, stock_actual)
VALUES
('Laptop Lenovo', 1, 10),
('Camisa Blanca', 2, 25),
('Leche Entera', 3, 50);

CREATE TABLE inventario (
    nro_inventario INT PRIMARY KEY AUTO_INCREMENT,
    fecha DATE DEFAULT (CURRENT_DATE()),
    id_prod INT NOT NULL,
    costo_ingreso DECIMAL(10,2) NOT NULL,
    motivo_ingreso VARCHAR(100),
    FOREIGN KEY (id_prod) REFERENCES productos(id_prod)
);

INSERT INTO inventario (id_prod, costo_ingreso, motivo_ingreso)
VALUES
(1, 2500.00, 'Ingreso inicial de stock'),
(2, 35.00, 'Nueva colección'),
(3, 2.50, 'Compra al proveedor');

SHOW TABLES;
SELECT * FROM categoria;
SELECT * FROM productos;
SELECT * FROM inventario;
