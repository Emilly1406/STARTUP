CREATE DATABASE IF NOT EXISTS rotavia CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE rotavia;

CREATE TABLE IF NOT EXISTS usuarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(120) NOT NULL,
    senha VARCHAR(255) NOT NULL,
    email VARCHAR(160) NOT NULL UNIQUE,
    telefone VARCHAR(30),
    cidade VARCHAR(100),
    pais VARCHAR(100),
    idade INT,
    criado_em TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS roteiros (
    id INT AUTO_INCREMENT PRIMARY KEY,
    usuario_id INT NOT NULL,
    destino VARCHAR(160) NOT NULL,
    dias INT NOT NULL,
    orcamento DECIMAL(10,2) NOT NULL DEFAULT 0,
    estilo VARCHAR(100),
    observacoes TEXT,
    criado_em TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_roteiros_usuario FOREIGN KEY (usuario_id)
      REFERENCES usuarios(id) ON DELETE CASCADE
);
