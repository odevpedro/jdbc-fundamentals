# JDBC Fundamentals

> Projeto de aprendizado para dominar JDBC (Java Database Connectivity), com implementacao progressiva: conexao, operacoes CRUD, PreparedStatement, transacoes, pooling e boas praticas.

---

## Sobre o Projeto

Projeto didatico para aprendizado de JDBC (Java Database Connectivity), abordando desde conceitos fundamentais ate topicos avancados: CRUD completo, PreparedStatement, transacoes com commit/rollback/savepoints, batch operations, CallableStatement, BLOB/CLOB, datas, pool de conexoes com HikariCP e padrao DAO.

---

## Stack & Arquitetura

| Camada        | Tecnologia                          |
|---------------|--------------------------------------|
| Runtime       | Java 11+                             |
| Banco de dados| MySQL 8.0+                           |
| Driver JDBC   | MySQL Connector/J 8.0.28            |
| Pool          | HikariCP 5.0.1                      |
| Build         | javac (compilacao manual)            |

> Padrao: JDBC puro sem frameworks ORM, focado em aprendizado do protocolo JDBC.

---

## Estrutura de Pastas

```
src/
├── ConnectionFactory.java           # Interface para criacao de conexoes
├── DatabaseConfig.java              # Configuracao multi-banco (MySQL, etc)
├── DriverManagerConnectionFactory.java # Factory via DriverManager
├── HikariConnectionFactory.java     # Factory via HikariCP pool
├── Produto.java                     # Entidade/Model
├── ProdutoDAO.java                  # DAO com CRUD completo
├── TestConnection.java              # SELECT com filtros (WHERE/ORDER BY)
├── TestaInsercao.java               # INSERT
├── TestaAtualizacao.java            # UPDATE
├── TestaRemocao.java                # DELETE
├── TestaTransacao.java              # Transacoes + Savepoints
├── TestaBatch.java                  # Batch operations
├── TestaProcedure.java              # Stored Procedures
├── TestaBlob.java                   # BLOB/CLOB
├── TestaDatas.java                  # Datas e timestamps
├── TestaPool.java                   # Pool HikariCP
└── TestaMultibanco.java             # Abstracao multi-banco

lib/
├── mysql-connector-java-8.0.28.jar  # Driver JDBC do MySQL
├── HikariCP-5.0.1.jar               # Pool de conexoes
├── slf4j-api-2.0.9.jar              # Logging (dependencia HikariCP)
└── slf4j-simple-2.0.9.jar           # Logging console (dependencia HikariCP)
```

---

## Como Rodar Localmente

### Pre-requisitos

- JDK 11+
- MySQL 8.0+ instalado e configurado
- Driver MySQL Connector/J na pasta lib/

### Setup

```bash
# 1. Compile os arquivos Java
javac -d . -cp "lib/mysql-connector-java-8.0.28.jar:lib/HikariCP-5.0.1.jar:lib/slf4j-api-2.0.9.jar:lib/slf4j-simple-2.0.9.jar" src/*.java

# 2. Configure o banco de dados MySQL
# Crie o banco de dados 'loja_virtual' e a tabela 'PRODUTO'
# CREATE TABLE PRODUTO (ID INT AUTO_INCREMENT PRIMARY KEY, NOME VARCHAR(255), DESCRICAO VARCHAR(255));

# 3. Execute os testes
java -cp ".:lib/mysql-connector-java-8.0.28.jar:lib/HikariCP-5.0.1.jar:lib/slf4j-api-2.0.9.jar:lib/slf4j-simple-2.0.9.jar" TestConnection
java -cp ".:lib/mysql-connector-java-8.0.28.jar:lib/HikariCP-5.0.1.jar:lib/slf4j-api-2.0.9.jar:lib/slf4j-simple-2.0.9.jar" TestaInsercao
```

> O banco de dados deve estar configurado com: usuario 'root', senha 'root', banco 'loja_virtual'.

---

## Operacoes Implementadas

| Operacao        | Arquivo                          | Descricao                                              |
|-----------------|----------------------------------|--------------------------------------------------------|
| Factory (interface) | `ConnectionFactory.java`     | Interface para criacao de conexoes                    |
| Factory (DriverManager) | `DriverManagerConnectionFactory.java` | Conexao via DriverManager                   |
| Pool (HikariCP) | `HikariConnectionFactory.java`   | Pool de conexoes com HikariCP                         |
| Multi-banco     | `DatabaseConfig.java`            | Abstracao para configuracao de diferentes bancos      |
| Model           | `Produto.java`                   | Entidade Produto                                      |
| DAO             | `ProdutoDAO.java`                | CRUD completo com PreparedStatement                   |
| SELECT          | `TestConnection.java`            | Consulta com filtros WHERE e busca por ID             |
| INSERT          | `TestaInsercao.java`             | Insere produto com PreparedStatement                  |
| UPDATE          | `TestaAtualizacao.java`          | Atualiza registro existente                           |
| DELETE          | `TestaRemocao.java`              | Remove registros com WHERE generico                   |
| Transacoes      | `TestaTransacao.java`            | Commit, rollback e savepoints                         |
| Batch           | `TestaBatch.java`                | Insercao em lote com batch operations                 |
| Procedures      | `TestaProcedure.java`            | Execucao de Stored Procedures com CallableStatement   |
| BLOB/CLOB       | `TestaBlob.java`                 | Armazenamento e leitura de dados binarios             |
| Datas           | `TestaDatas.java`                | Manipulacao de Date, Time, Timestamp, LocalDate       |
| Pool demo       | `TestaPool.java`                 | Demonstracao do pool HikariCP                         |
| Multi-banco demo| `TestaMultibanco.java`           | Demonstracao de diferentes configs de banco           |

---

## Documentacao Tecnica

| Documento                                         | Descricao                                    |
|---------------------------------------------------|----------------------------------------------|
| [Fluxos de Funcionalidades](./docs/system-feature-flows.md) | Fluxo interno de cada operacao JDBC |
| [Backlog](./backlog.md)                           | Status de desenvolvimento do projeto         |

---

## Status do Projeto

```
[x] Conexao basica com banco de dados
[x] Operacao SELECT com filtros
[x] Operacao INSERT (create)
[x] Operacao UPDATE (update)
[x] Operacao DELETE (delete)
[x] PreparedStatement (seguranca contra SQL Injection)
[x] try-with-resources (gerenciamento automatico de recursos)
[x] Transacoes (commit/rollback/savepoints)
[x] Pool de conexoes com HikariCP
[x] Padrao DAO para abstracao
[x] Batch operations
[x] CallableStatement (Stored Procedures)
[x] BLOB/CLOB
[x] Datas e timestamps
[x] Factory com interface
[x] Abstracao multi-banco
```

---

## Licenca

Distribuido sob a licenca MIT.

---

<p align="center">
  Feito para aprendizado de JDBC
</p>
