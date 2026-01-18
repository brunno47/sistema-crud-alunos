CREATE DATABASE IF NOT EXISTS escola;
USE escola;

CREATE TABLE IF NOT EXISTS alunos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    idade INT NOT NULL,
    data_cadastro TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

INSERT INTO alunos (nome, email, idade) VALUES
('João Silva', 'joao.silva@email.com', 20),
('Maria Santos', 'maria.santos@email.com', 22),
('Pedro Oliveira', 'pedro.oliveira@email.com', 21)
ON DUPLICATE KEY UPDATE nome=VALUES(nome);
