-- Script para criar o banco de dados e tabelas
CREATE DATABASE IF NOT EXISTS sistema_loja;
USE sistema_loja;

-- Tabela de Usuarios
CREATE TABLE IF NOT EXISTS usuarios (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(100) NOT NULL,
    login VARCHAR(50) NOT NULL UNIQUE,
    senha VARCHAR(100) NOT NULL,
    nivel_acesso INT NOT NULL DEFAULT 1,
    data_criacao TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Tabela de Clientes
CREATE TABLE IF NOT EXISTS clientes (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(100) NOT NULL,
    cpf VARCHAR(14) UNIQUE,
    telefone VARCHAR(20),
    data_criacao TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Tabela de Pedidos
CREATE TABLE IF NOT EXISTS pedidos (
    id INT PRIMARY KEY AUTO_INCREMENT,
    data_pedido TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    valor DECIMAL(10, 2) NOT NULL,
    cliente_id INT NOT NULL,
    FOREIGN KEY (cliente_id) REFERENCES clientes(id) ON DELETE CASCADE
);

-- Inserir usuários de teste
INSERT INTO usuarios (nome, login, senha, nivel_acesso) VALUES
('Administrador', 'admin', 'admin123', 2),
('Usuario Comum', 'comum', 'comum123', 1);

-- Inserir clientes de teste
INSERT INTO clientes (nome, cpf, telefone) VALUES
('João Silva', '123.456.789-00', '(11) 98765-4321'),
('Maria Santos', '987.654.321-00', '(11) 91234-5678');

-- Inserir pedidos de teste
INSERT INTO pedidos (data_pedido, valor, cliente_id) VALUES
('2024-01-10', 150.50, 1),
('2024-01-15', 320.00, 2);
