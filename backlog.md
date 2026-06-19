# Backlog — JDBC Fundamentals

> Registro vivo do progresso do projeto. Atualizado a cada mudanca de estado de uma funcionalidade.
> **Ultima atualizacao:** 2026-06-19

---

## Sobre o Projeto

Projeto de aprendizado para dominar JDBC (Java Database Connectivity), com implementacao progressiva: conexao, operacoes CRUD, PreparedStatement, transacoes, pooling, DAO e topicos avancados.

**Versao atual:** `1.0.0`
**Repositorio:** [github.com/odevpedro/jdbc-fundamentals](https://github.com/odevpedro/jdbc-fundamentals)
**Stack principal:** Java 11+ / MySQL 8.0+ / JDBC puro / HikariCP

---

## Legenda

| Simbolo | Significado |
|---------|-------------|
| `[x]`   | Concluido |

---

## Em Andamento

<!-- Nenhuma feature em andamento atualmente -->

---

## Concluidas

| ID   | Feature                                             | Data       | Descricao                                                       |
|------|------------------------------------------------------|------------|-----------------------------------------------------------------|
| A001 | Conexao basica com MySQL via DriverManager           | 2026-04-17 | Implementacao da ConnectionFactory com DriverManager            |
| A002 | Operacao SELECT com Statement e ResultSet            | 2026-04-17 | TestConnection.java demonstra consulta e navegacao              |
| A003 | Operacao INSERT com getGeneratedKeys                 | 2026-04-17 | TestaInsercao.java insere e obtem ID gerado                     |
| A004 | Operacao DELETE com getUpdateCount                   | 2026-04-17 | TestaRemocao.java remove registros e informa linhas afetadas    |
| A005 | Migracao para PreparedStatement + try-with-resources | 2026-06-19 | Todos os fontes migrados para PreparedStatement                 |
| A006 | Interface ConnectionFactory                          | 2026-06-19 | ConnectionFactory como interface para multiplas implementacoes  |
| A007 | Pool de conexoes HikariCP                            | 2026-06-19 | HikariConnectionFactory com pool configurado                    |
| A008 | Abstracao multi-banco (DatabaseConfig)               | 2026-06-19 | DatabaseConfig para configuracao de multiplos bancos            |
| A009 | Entidade Produto                                     | 2026-06-19 | Modelo Produto com id, nome, descricao                          |
| A010 | Padrao DAO (ProdutoDAO)                              | 2026-06-19 | CRUD completo com PreparedStatement                             |
| A011 | Operacao UPDATE                                      | 2026-06-19 | TestaAtualizacao.java demonstra atualizacao de registros        |
| A012 | SELECT com filtros (WHERE/ORDER BY)                  | 2026-06-19 | TestConnection.java com filtros LIKE e busca por ID             |
| A013 | Transacoes (commit/rollback)                         | 2026-06-19 | TestaTransacao.java com commit, rollback e savepoints           |
| A014 | Savepoints para transacoes parciais                  | 2026-06-19 | Savepoint implementado em TestaTransacao.java                   |
| A015 | Batch operations para insercao em massa              | 2026-06-19 | TestaBatch.java com addBatch e executeBatch                     |
| A016 | Stored Procedures com CallableStatement              | 2026-06-19 | TestaProcedure.java descobre e chama procedures                 |
| A017 | Operacoes com BLOB/CLOB                              | 2026-06-19 | TestaBlob.java: cria tabela ARQUIVO, insere e le BLOB           |
| A018 | Manipulacao de datas e timestamps                    | 2026-06-19 | TestaDatas.java: Date, Time, Timestamp, LocalDate, LocalDateTime |
| A019 | Demonstracao do pool HikariCP                        | 2026-06-19 | TestaPool.java monitora conexoes ativas/ociosas/totais do pool  |
| A020 | Demonstracao multi-banco                             | 2026-06-19 | TestaMultibanco.java exibe metadata do banco conectado          |

---

## Bugs Conhecidos

| ID | Descricao | Severidade | Reportado em |
|----|-----------|------------|--------------|
| Nenhum bug conhecido | | | |

---

## Notas & Decisoes Pendentes

> Pontos em aberto que precisam de decisao antes de serem desenvolvidos.

- Decidir se o projeto evolui para uma aplicacao console completa ou permanece como material de estudo
- Avaliar necessidade de migrar para Maven/Gradle para gerenciamento de dependencias
- Considerar adicao de testes unitarios com JUnit

---

## Historico de Versoes

| Versao | Data       | Principais entregas                                              |
|--------|------------|------------------------------------------------------------------|
| `0.1.0` | 2026-04-17 | CRUD basico (SELECT, INSERT, DELETE), ConnectionFactory basica   |
| `0.2.0` | 2026-06-19 | PreparedStatement, try-with-resources, correcao de typos/URL     |
| `1.0.0` | 2026-06-19 | UPDATE, filtros, transacoes, savepoints, pool HikariCP, DAO, batch, procedures, BLOB, datas, multibanco |
