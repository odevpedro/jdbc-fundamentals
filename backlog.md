# Backlog — JDBC Fundamentals

> Registro vivo do progresso do projeto. Atualizado a cada mudanca de estado de uma funcionalidade.
> **Ultima atualizacao:** 2026-04-17

---

## Sobre o Projeto

Projeto de aprendizado para dominar JDBC (Java Database Connectivity), desde conexoes basicas ate operacoes avanzadas com seguranca, transacoes e pooling de conexoes.

**Versao atual:** `0.1.0`
**Repositorio:** [github.com/odevpedro/jdbc-fundamentals](https://github.com/odevpedro/jdbc-fundamentals)
**Stack principal:** Java 11+ / MySQL 8.0+ / JDBC puro

---

## Legenda

| Símbolo | Significado |
|---------|-------------|
| `[ ]`   | Pendente |
| `[~]`   | Em andamento |
| `[x]`   | Concluído |
| `P0`    | Critico — bloqueia outras features |
| `P1`    | Alta prioridade |
| `P2`    | Media prioridade |
| `P3`    | Melhoria / nice-to-have |
| `XS` `S` `M` `L` `XL` | Estimativa de complexidade |

---

## Em Andamento

> Features atualmente sendo desenvolvidas. Idealmente, maximo de 2–3 itens simultaneos.

<!-- Nenhuma feature em andamento atualmente -->

---

## Pendentes

> Ordenadas por prioridade. Itens de P0 e P1 devem entrar em "Em Andamento" primeiro.

### Operacoes CRUD

| ID | Feature | Prioridade | Complexidade |
|----|---------|------------|--------------|
| B001 | Operacao UPDATE (edicao de registros) | P1 | S |
| B002 | Operacao SELECT com filtros (WHERE, ORDER BY) | P1 | S |

### Seguranca e Boas Praticas

| ID | Feature | Prioridade | Complexidade |
|----|---------|------------|--------------|
| B003 | Migracao de Statement para PreparedStatement | P1 | M |
| B004 | Protecao contra SQL Injection | P1 | M |
| B005 | Gerenciamento de recursos com try-with-resources | P2 | S |

### Transacoes

| ID | Feature | Prioridade | Complexidade |
|----|---------|------------|--------------|
| B006 | Implementacao de transacoes (commit/rollback) | P2 | M |
| B007 | Controle transacional para multiplas operacoes | P2 | L |
| B008 | Savepoints para transacoes parciais | P3 | M |

### Pool de Conexoes

| ID | Feature | Prioridade | Complexidade |
|----|---------|------------|--------------|
| B009 | Implementacao de pool de conexoes com HikariCP | P2 | L |
| B010 | Comparativo e migracao para HikariCP | P3 | M |

### Padroes de Projeto

| ID | Feature | Prioridade | Complexidade |
|----|---------|------------|--------------|
| B011 | Implementacao do padrao DAO | P1 | M |
| B012 | Factory de conexoes com interface | P2 | S |
| B013 | Abstracao para multiplos bancos (multibanco) | P3 | L |

### Operacoes Avancadas

| ID | Feature | Prioridade | Complexidade |
|----|---------|------------|--------------|
| B014 | Execucao de Stored Procedures com CallableStatement | P3 | M |
| B015 | Operacoes com BLOB/CLOB (dados binarios) | P3 | M |
| B016 | Batch operations para insercao em massa | P2 | M |
| B017 | Manipulacao de datas e timestamps | P3 | S |

---

## Concluidas

> Features finalizadas com suas respective datas de conclusao e links de referencia.

| ID | Feature | Data | Descricao |
|----|---------|------|-----------|
| A001 | Conexao basica com MySQL via DriverManager | 2026-04-17 | Implementacao da ConnectionFactory com getConnection |
| A002 | Operacao SELECT com Statement e ResultSet | 2026-04-17 | TestConnection.java demonstra consulta e navegacao |
| A003 | Operacao INSERT com getGeneratedKeys | 2026-04-17 | TestaInsercao.java insere e obtem ID gerado |
| A004 | Operacao DELETE com getUpdateCount | 2026-04-17 | TestaRemocao.java remove registros e informa linhas afetadas |

---

## Bugs Conhecidos

> Problemas identificados que ainda nao foram corrigidos.

| ID | Descricao | Severidade | Reportado em |
|----|-----------|------------|--------------|
| Nenhum bug conhecido | | | |

---

## Notas & Decisoes Pendentes

> Pontos em aberto que precisam de decisiao antes de serem desenvolvidos.

- Decidir se o projeto evolui para uma aplicacao console completa ou permanece como material de estudo
- Avaliar necessidade de migrar para Maven/Gradle para gerenciamento de dependencias
- Considerar adicao de testes unitarios com JUnit

---

## Historico de Versoes

| Versao | Data | Principais entregas |
|--------|------|---------------------|
| `0.1.0` | 2026-04-17 | Operacoes CRUD basicas (SELECT, INSERT, DELETE), ConnectionFactory basica |