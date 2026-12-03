# Gestão de Funcionários

Projeto de cadastro de funcionários com **herança** (`Funcionario` → `Gerente`),
persistência em **MySQL** via **JDBC** e interface em linha de comando.

## Funcionalidades
- Cadastrar funcionário
- Cadastrar gerente (subclasse com `departamento` e `bonus`)
- Listar todos
- Buscar por nome (parcial)

## Tecnologias
- Java 25
- MySQL 8+
- JDBC (MySQL Connector/J)
- Maven

## Estrutura
```
src/main/java/school/sptech
├── Main.java          # interface CLI
├── Funcionario.java   # superclasse 
├── Gerente.java       # subclasse 
└── ConexaoBD.java     # conexão com o MySQL
sql/BancoFuncionario.sql   # script SQL de criação do banco
docs/Diagrama_Funcionario.png  # diagrama de classes
```

## Como executar
1. Execute o script `sql/BancoFuncionario.sql` no MySQL Workbench.
2. Em `ConexaoBD.java`, ajuste usuário e senha do seu MySQL.
3. Execute a classe `school.sptech.Main`.

## Modelagem
- **Herança:** `Gerente extends Funcionario`, sobrescrevendo `calcularSalarioFinal()` (salário + bônus).
- **Banco:** uma única tabela `funcionario` com a coluna `tipo` (`FUNCIONARIO` ou `GERENTE`);
  `departamento` e `bonus` ficam `NULL` para funcionários comuns.

## Diagrama de classes
![Diagrama de classes](docs/Diagrama_Funcionario.png)
