CREATE DATABASE clinica;
USE clinica;

CREATE TABLE veterinarios (
id INT AUTO_INCREMENT PRIMARY KEY,
nome VARCHAR(100) NOT NULL,
idade INT,
telefone VARCHAR(20),
usuario VARCHAR(50) UNIQUE,
senha VARCHAR(100)
);
INSERT INTO veterinarios (nome, idade, telefone, usuario, senha)
VALUES
('Dr. Hugo', 30, '11-99999-1111', 'hugo', md5('1234')),
('Dra. Ana', 28, '11-99999-2222', 'ana', md5('abcd'));
