CREATE DATABASE IF NOT EXISTS gestao_funcionarios;
USE gestao_funcionarios;

-- Uma única tabela guarda funcionários e gerentes.
-- A coluna "tipo" diz quem é quem; departamento e bonus só são usados por gerentes.
CREATE TABLE IF NOT EXISTS funcionario (
    id           INT AUTO_INCREMENT PRIMARY KEY,
    nome         VARCHAR(100) NOT NULL,
    cpf          VARCHAR(14)  NOT NULL UNIQUE,
    salario      INT          NOT NULL,
    tipo         VARCHAR(20)  NOT NULL,
    departamento VARCHAR(60),
    bonus        INT
);
