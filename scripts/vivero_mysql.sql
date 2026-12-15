DROP DATABASE IF EXISTS vivero;
CREATE DATABASE vivero;
USE vivero;
    CREATE TABLE tipo_pedido(
        id_tipo INT PRIMARY KEY,
        descripcion VARCHAR(30) NOT NULL
    );


    CREATE TABLE comprador(
        id INT AUTO_INCREMENT PRIMARY KEY,
        codigo VARCHAR(10) NOT NULL UNIQUE,
        nombre VARCHAR(60) NOT NULL
    );

    CREATE TABLE pedido (
        id INT AUTO_INCREMENT PRIMARY KEY,
        codigo VARCHAR(8) NOT NULL UNIQUE,
        id_tipo INT NOT NULL,
        id_comprador INT NOT NULL,
        descripcion VARCHAR (100) NOT NULL,
        fecha_registro DATE NOT NULL,
        cantidad INT NOT NULL,
        estado VARCHAR(15) NOT NULL,
        diametro_maceta INT,
        luz_requerida VARCHAR (10),
        especie VARCHAR(15),
        temporada VARCHAR(15),
        FOREIGN KEY (id_tipo) REFERENCES tipo_pedido(id_tipo),
        FOREIGN KEY (id_comprador) REFERENCES comprador (id)

    );
INSERT INTO tipo_pedido VALUES (1,'Planta de interior'),(2,'Plantin de huerto');

INSERT INTO comprador (codigo,nombre) VALUES
    ('COM-001', 'Martin Rodriguez'),
    ('COM-002', 'Sofia Muñoz');
