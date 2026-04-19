# JDBC Fundamentals

> Projeto de aprendizado para dominar JDBC (Java Database Connectivity), desde conexoes basicas ate operacoes avanzadas com seguranca, transacoes e pooling de conexoes.

---

## Sobre o Projeto

Projeto didatico para aprendizado de JDBC (Java Database Connectivity), abordando desde conceitos fundamentais de acesso a banco de dados ate praticas avanzadas como gerenciamento de conexoes, transacoes e tratamento de excecoes. Implementa operacoes CRUD basicas utilizando MySQL.

**Exemplo:**
> Aplicacao Java standalone que demonstra conexao com banco de dados MySQL utilizando JDBC puro, sem frameworks ORM, mostrando o funcionamento interno do driver JDBC e boas praticas de manipulacao de conexoes, statements e result sets.

---

## Stack & Arquitetura

| Camada        | Tecnologia                          |
|---------------|--------------------------------------|
| Runtime       | Java 11+                             |
| Banco de dados| MySQL 8.0+                           |
| Driver JDBC   | MySQL Connector/J                   |
| Build         | javac (compilacao manual)            |

> Padrao: JDBC puro semabstracoes de frameworks, focado em aprendizado do protocolo JDBC.

---

## Estrutura de Pastas

```
src/
├── ConnectionFactory.java     # Factory para criacao de conexoes JDBC
├── TestConnection.java        # Teste de conexao e SELECT basico
├── TestaInsercao.java        # Operacao INSERT com getGeneratedKeys
└── TestaRemocao.java         # Operacao DELETE

lib/
└── mysql-connector-java.jar  # Driver JDBC do MySQL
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
javac -d . -cp lib/mysql-connector-java.jar src/*.java

# 2. Configure o banco de dados MySQL
# Crie o banco de dados 'loja_virtual' e a tabela 'PRODUTO'

# 3. Execute os testes
java -cp .:lib/mysql-connector-java.jar TestConnection
java -cp .:lib/mysql-connector-java.jar TestaInsercao
java -cp .:lib/mysql-connector-java.jar TestaRemocao
```

> O banco de dados deve estar configurado com: usuario 'root', senha 'root', banco 'loja_virtual'.

---

## Testes

Os "testes" sao classes Java executaveis que demonstram funcionalidades:

```bash
# Teste de conexao e leitura
java -cp .:lib/mysql-connector-java.jar TestConnection

# Teste de insercao
java -cp .:lib/mysql-connector-java.jar TestaInsercao

# Teste de remocao
java -cp .:lib/mysql-connector-java.jar TestaRemocao
```

---

## Operacoes Implementadas

| Operacao | Arquivo | Descricao |
|----------|---------|-----------|
| Conexao | `ConnectionFactory.java` | Factory que cria conexoes MySQL via DriverManager |
| SELECT | `TestConnection.java` | Consulta produtos com Statement e ResultSet |
| INSERT | `TestaInsercao.java` | Insere produto e obtem ID gerado |
| DELETE | `TestaRemocao.java` | Remove registros e retorna linhas afetadas |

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
[x] Operacao SELECT (read)
[x] Operacao INSERT (create)
[x] Operacao DELETE (delete)
[ ] Operacao UPDATE (update)
[ ] PreparedStatement (seguranca contra SQL Injection)
[ ] Transacoes (commit/rollback)
[ ] Pool de conexoes com HikariCP
[ ] Padrao DAO para abstracao
```

---

## Licenca

Distribuido sob a licenca MIT. Veja [LICENSE](./LICENSE) para mais informacoes.

---

<p align="center">
  Feito para aprendizado de JDBC por @odevpedro
</p>
