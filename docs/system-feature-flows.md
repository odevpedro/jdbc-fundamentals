# System Feature Flows

> Registro historico e incremental dos fluxos internos de cada funcionalidade.
> Este documento cresce a cada nova feature implementada e **nunca tem secoes removidas**.

---

## Indice

- [Visao Geral da Arquitetura](#visao-geral-da-arquitetura)
- [Convencoes deste Documento](#convencoes-deste-documento)
- [Feature: Conexao com Banco de Dados](#feature-conexao-com-banco-de-dados)
- [Feature: Interface ConnectionFactory](#feature-interface-connectionfactory)
- [Feature: Pool de Conexoes HikariCP](#feature-pool-de-conexoes-hikaricp)
- [Feature: Operacao SELECT](#feature-operacao-select)
- [Feature: Operacao INSERT](#feature-operacao-insert)
- [Feature: Operacao UPDATE](#feature-operacao-update)
- [Feature: Operacao DELETE](#feature-operacao-delete)
- [Feature: Transacoes e Savepoints](#feature-transacoes-e-savepoints)
- [Feature: Batch Operations](#feature-batch-operations)
- [Feature: Stored Procedures](#feature-stored-procedures)
- [Feature: BLOB/CLOB](#feature-blobclob)
- [Feature: Datas e Timestamps](#feature-datas-e-timestamps)
- [Feature: Abstracao Multi-Banco](#feature-abstracao-multi-banco)

---

## Visao Geral da Arquitetura

> Descreva aqui a arquitetura geral do sistema — uma vez, no topo. As features abaixo assumem esse contexto.

**Padrao arquitetural:** JDBC puro / Camada unica (aplicacao console de aprendizado)

**Fluxo global de uma requisicao:**

```
Application (main)
    └── ConnectionFactory
            └── DriverManager.getConnection()
                    └── Connection
                            └── Statement/PreparedStatement
                                    └── ResultSet
```

**Camadas e responsabilidades:**

| Camada         | Responsabilidade                                                  |
|----------------|-------------------------------------------------------------------|
| `main`         | Execucao de testes, demonstracao de funcionalidades               |
| `ConnectionFactory` | Geracao de conexoes JDBC via DriverManager              |
| `PreparedStatement` | Execucao de comandos SQL com parametros (seguro contra SQL Injection) |
| `ResultSet`    | Iteracao sobre resultados de consultas                          |

---

## Convencoes deste Documento

- **Conexoes**, **Statements** e **ResultSets** sao gerenciados automaticamente com try-with-resources
- **PreparedStatement** usado no lugar de Statement para seguranca contra SQL Injection
- **ResultSets** nao sao navegaveis por padrao (TYPE_FORWARD_ONLY)
- **SQLException** tratada com bloco catch e mensagem de erro no console

---

---

# Feature: Conexao com Banco de Dados

> **Versao:** 2.0.0
> **Implementada em:** 2026-04-17
> **Refatorado em:** 2026-06-19
> **Status:** Concluida

---

## Resumo

Criar conexao JDBC com banco de dados MySQL para permitir execucao de operacoes SQL a partir de aplicacao Java.

**Motivacao:** Antes desta feature, nao havia forma de conectar a aplicacao Java ao banco de dados para realizar operacoes de persistencia.
**Resultado:** A aplicacao agora consegue estabelecer conexao ativa com MySQL local.

---

## Fluxo Principal

### 1. Ponto de Entrada

- **Tipo:** Application Java (main)
- **Arquivo:** `src/ConnectionFactory.java`
- **Metodo:** `recuperaConexao()`

O metodo e chamado por outras classes para obter uma conexao ativa.

---

### 2. Configuracao de Conexao

- **Arquivo:** `src/ConnectionFactory.java`
- **Driver:** `com.mysql.cj.jdbc.Driver` (carregado implicitamente)

```java
DriverManager.getConnection("jdbc:mysql://localhost/loja_virtual?serverTimezone=UTC", "root", "root");
```

**Parametros da URL JDBC:**

| Parametro | Valor | Descricao |
|-----------|-------|-----------|
| Protocolo | `jdbc:mysql` | Driver MySQL |
| Host | `localhost` | Servidor do banco |
| Banco | `loja_virtual` | Nome do banco |
| Timezone | `serverTimezone=UTC` | Configuracao de fuso horario |
| Usuario | `root` | Usuario do MySQL |
| Senha | `root` | Senha do MySQL |

---

### 3. Retorno

**Sucesso:** Retorna objeto `Connection` ativo.

**Falha:** Lanca `SQLException` com mensagem de erro.

---

## Decisoes Tecnicas

### ADR-001 — Uso de DriverManager em vez de DataSource

| Campo | Detalhe |
|-------|---------|
| **Status** | Aceita |
| **Data** | 2026-04-17 |
| **Contexto** | Projeto de aprendizado - necessidade de simplicidade |
| **Decisao** | Usar DriverManager.getConnection() diretamente |
| **Consequencias** | Simples para aprender, mas nao ideal para producao (sem pool) |

---

# Feature: Operacao SELECT

> **Versao:** 2.0.0
> **Implementada em:** 2026-04-17
> **Refatorado em:** 2026-06-19
> **Status:** Concluida

---

## Resumo

Executar consultas SQL SELECT no banco de dados MySQL e iterar sobre os resultados retornados.

**Motivacao:** Necessidade de ler dados do banco de dados para verificacao e exibicao.
**Resultado:** Consulta executada e resultados iterados via ResultSet.

---

## Fluxo Principal

### 1. Ponto de Entrada

- **Tipo:** Application Java (main)
- **Arquivo:** `src/TestConnection.java`
- **Rota:** N/A (executado diretamente)

---

### 2. Execucao da Consulta

- **Arquivo:** `src/TestConnection.java`

```java
String sql = "SELECT ID, NOME, DESCRICAO FROM PRODUTO";
try (Connection connection = factory.recuperaConexao();
     PreparedStatement stm = connection.prepareStatement(sql);
     ResultSet rst = stm.executeQuery()) {

    while (rst.next()) {
        Integer id = rst.getInt("ID");
        String nome = rst.getString("NOME");
        String descricao = rst.getString("DESCRICAO");
        System.out.println("ID: " + id + " | Nome: " + nome + " | Descricao: " + descricao);
    }
}
```

**Fluxo:**
1. Definir SQL com placeholders `?`
2. Obter conexao via `ConnectionFactory.recuperaConexao()`
3. Criar PreparedStatement com `connection.prepareStatement(sql)`
4. Executar consulta com `executeQuery()`
5. Iterar com `while(rst.next())`
6. Recursos fechados automaticamente por try-with-resources

---

### 3. Leitura de Dados

| Tipo de Dado | Metodo ResultSet |
|--------------|------------------|
| Inteiro | `rst.getInt("coluna")` |
| String | `rst.getString("coluna")` |
| Double | `rst.getDouble("coluna")` |
| Date | `rst.getDate("coluna")` |

---

### 4. Resposta Final

Impressao dos valores no console:

```
1
Mouse sem fio
Mouse sem fio
```

---

## Fluxos Alternativos e Erros

| Cenario | Resultado |
|---------|----------|
| Banco vazio | Loop nao executa, nenhuma saida |
| Coluna invalida | SQLException "Unknown column" |
| Conexao perdida | SQLException de comunicacao |

---

# Feature: Operacao INSERT

> **Versao:** 2.0.0
> **Implementada em:** 2026-04-17
> **Refatorado em:** 2026-06-19
> **Status:** Concluida

---

## Resumo

Inserir novos registros no banco de dados MySQL e obter o ID gerado automaticamente pela autoincrementacao.

**Motivacao:** Necessidade de criar novos registros de produtos no banco.
**Resultado:** Registro inserido com ID unico gerado pelo banco.

---

## Fluxo Principal

### 1. Ponto de Entrada

- **Tipo:** Application Java (main)
- **Arquivo:** `src/TestaInsercao.java`

---

### 2. Execucao do Insert

```java
String sql = "INSERT INTO PRODUTO (nome, descricao) VALUES (?, ?)";
try (Connection connection = factory.recuperaConexao();
     PreparedStatement stm = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

    stm.setString(1, "Mouse");
    stm.setString(2, "Mouse sem fio");
    stm.execute();
}
```

**Flag:** `RETURN_GENERATED_KEYS` requisita as chaves geradas.
**Placeholders:** `?` sao preenchidos com `setString` para evitar SQL Injection.

---

### 3. Obtencao de ID Gerado

```java
try (ResultSet resultSet = stm.getGeneratedKeys()) {
    while (resultSet.next()) {
        Integer id = resultSet.getInt(1);
        System.out.println("O id criado foi: " + id);
    }
}
```

---

### 4. Resposta Final

```
O id criado foi: 1
```

---

## Fluxos Alternativos e Erros

| Cenario | Resultado |
|---------|----------|
| insert sem parametros | Registro inserido com valores padrao |
| erro de sintaxe SQL | SQLException |

---

# Feature: Operacao DELETE

> **Versao:** 2.0.0
> **Implementada em:** 2026-04-17
> **Refatorado em:** 2026-06-19
> **Status:** Concluida

---

## Resumo

Remover registros do banco de dados MySQL e informar a quantidade de linhas afetadas pela operacao.

**Motivacao:** Necessidade de limpar registros de teste ou remover dados desatualizados.
**Resultado:** Registros removidos e contagem retornada.

---

## Fluxo Principal

### 1. Ponto de Entrada

- **Tipo:** Application Java (main)
- **Arquivo:** `src/TestaRemocao.java`

---

### 2. Execucao do Delete

```java
String sql = "DELETE FROM PRODUTO WHERE ID > ?";
try (Connection connection = factory.recuperaConexao();
     PreparedStatement stm = connection.prepareStatement(sql)) {

    stm.setInt(1, 2);
    int linhasModificadas = stm.executeUpdate();
}
```

---

### 3. Resposta Final

```
Quantidade de linhas que foram modificadas: 5
```

---

## Fluxos Alternativos e Erros

| Cenario | Resultado |
|---------|----------|
| Nenhum registro deleted | getUpdateCount retorna 0 |
| WHERE invalido | SQLException |
| DELETE sem WHERE | Todos os registros sao removidos |

---

# Feature: Interface ConnectionFactory

> **Versao:** 1.0.0
> **Implementada em:** 2026-06-19
> **Status:** Concluida

---

## Resumo

Criacao de uma interface `ConnectionFactory` para permitir multiplas implementacoes de origem de conexoes JDBC.

**Motivacao:** Separar o contrato de criacao de conexoes das implementacoes concretas (DriverManager vs Pool).
**Resultado:** `ProdutoDAO` depende apenas da interface, aceitando qualquer implementacao.

---

## Implementacoes

| Implementacao | Arquivo | Descricao |
|---------------|---------|-----------|
| Interface | `ConnectionFactory.java` | Contrato com metodo `recuperaConexao()` |
| DriverManager | `DriverManagerConnectionFactory.java` | Conexao direta via DriverManager |
| HikariCP | `HikariConnectionFactory.java` | Pool de conexoes com HikariCP |

---

## Fluxo Principal

```java
// Uso generico - qualquer implementacao serve
ConnectionFactory factory = new DriverManagerConnectionFactory();
// ou
ConnectionFactory factory = new HikariConnectionFactory();

// O DAO aceita qualquer ConnectionFactory
ProdutoDAO dao = new ProdutoDAO(factory);
```

---

# Feature: Pool de Conexoes HikariCP

> **Versao:** 1.0.0
> **Implementada em:** 2026-06-19
> **Status:** Concluida

---

## Resumo

Implementacao de pool de conexoes utilizando HikariCP para gerenciamento eficiente de conexoes com o banco.

**Motivacao:** Evitar custo de criar/fechar conexoes a cada operacao, reaproveitando conexoes ociosas.
**Resultado:** Pool configurado com 10 conexoes maximo, 2 minimas, timeout de 30s.

**Arquivo:** `src/HikariConnectionFactory.java`

```java
public class HikariConnectionFactory implements ConnectionFactory, AutoCloseable {
    private final HikariDataSource dataSource;

    public HikariConnectionFactory(DatabaseConfig config) {
        HikariConfig hikariConfig = new HikariConfig();
        hikariConfig.setJdbcUrl(config.getUrl());
        hikariConfig.setUsername(config.getUser());
        hikariConfig.setPassword(config.getPassword());
        hikariConfig.setMaximumPoolSize(10);
        hikariConfig.setMinimumIdle(2);
        // ...
    }
}
```

**Monitoramento:** Metodos `getActiveConnections()`, `getIdleConnections()`, `getTotalConnections()` para inspecao do estado do pool.

---

# Feature: Operacao UPDATE

> **Versao:** 1.0.0
> **Implementada em:** 2026-06-19
> **Status:** Concluida

---

## Resumo

Atualizar registros existentes no banco de dados MySQL utilizando PreparedStatement com `executeUpdate()`.

**Arquivo:** `src/TestaAtualizacao.java`

```java
Produto p = dao.buscarPorId(1);
p.setNome(p.getNome() + " (atualizado)");
int linhas = dao.atualizar(p);
```

**Metodo no DAO:**

```java
public int atualizar(Produto produto) {
    String sql = "UPDATE PRODUTO SET nome = ?, descricao = ? WHERE ID = ?";
    try (Connection conn = factory.recuperaConexao();
         PreparedStatement stm = conn.prepareStatement(sql)) {
        stm.setString(1, produto.getNome());
        stm.setString(2, produto.getDescricao());
        stm.setInt(3, produto.getId());
        return stm.executeUpdate();
    }
}
```

---

# Feature: Transacoes e Savepoints

> **Versao:** 1.0.0
> **Implementada em:** 2026-06-19
> **Status:** Concluida

---

## Resumo

Controle transacional com `setAutoCommit(false)`, `commit()`, `rollback()` e `setSavepoint()` para garantir atomicidade nas operacoes.

**Arquivo:** `src/TestaTransacao.java`

```java
try (Connection conn = factory.recuperaConexao()) {
    conn.setAutoCommit(false);

    // Primeira operacao
    PreparedStatement stm1 = conn.prepareStatement(...);
    stm1.execute();

    Savepoint sp = conn.setSavepoint("apos_primeiro_insert");

    // Segunda operacao
    PreparedStatement stm2 = conn.prepareStatement(...);
    stm2.execute();

    conn.rollback(sp); // Desfaz apenas a segunda operacao
    conn.commit();     // Confirma apenas a primeira
}
```

**Fluxo:**
1. Desabilitar auto-commit com `setAutoCommit(false)`
2. Executar operacoes SQL
3. Opcional: criar savepoints com `setSavepoint()`
4. Chamar `rollback(savepoint)` para desfazer ate um ponto
5. Chamar `commit()` para confirmar as alteracoes

---

# Feature: Batch Operations

> **Versao:** 1.0.0
> **Implementada em:** 2026-06-19
> **Status:** Concluida

---

## Resumo

Insercao em lote utilizando `addBatch()` e `executeBatch()` para enviar multiplos comandos SQL em uma unica ida ao banco.

**Arquivo:** `src/TestaBatch.java`

```java
try (PreparedStatement stm = conn.prepareStatement(
        "INSERT INTO PRODUTO (nome, descricao) VALUES (?, ?)")) {

    for (int i = 1; i <= 10; i++) {
        stm.setString(1, "Produto Batch " + i);
        stm.setString(2, "Item " + i);
        stm.addBatch();
    }

    int[] resultados = stm.executeBatch();
    conn.commit();
}
```

**Fluxo:**
1. Preparar PreparedStatement com SQL parametrico
2. Loop: setar parametros + `addBatch()`
3. Executar lote com `executeBatch()` (retorna array de linhas afetadas)
4. Commit para persistir

---

# Feature: Stored Procedures

> **Versao:** 1.0.0
> **Implementada em:** 2026-06-19
> **Status:** Concluida

---

## Resumo

Execucao de Stored Procedures do MySQL utilizando `CallableStatement`.

**Arquivo:** `src/TestaProcedure.java`

**Funcionalidades:**
- Descoberta de procedures via `DatabaseMetaData.getProcedures()`
- Execucao com `{CALL sp_lista_produtos()}`
- Leitura de resultados com `ResultSet`

```java
try (CallableStatement cstm = conn.prepareCall("{CALL sp_lista_produtos()}")) {
    boolean hasResult = cstm.execute();
    if (hasResult) {
        try (ResultSet rs = cstm.getResultSet()) {
            while (rs.next()) {
                System.out.printf("ID: %d | Nome: %s%n", rs.getInt("ID"), rs.getString("NOME"));
            }
        }
    }
}
```

**SQL para criar a procedure de exemplo:**
```sql
DELIMITER $$
CREATE PROCEDURE sp_lista_produtos()
BEGIN
    SELECT ID, NOME, DESCRICAO FROM PRODUTO;
END $$
DELIMITER ;
```

---

# Feature: BLOB/CLOB

> **Versao:** 1.0.0
> **Implementada em:** 2026-06-19
> **Status:** Concluida

---

## Resumo

Armazenamento e leitura de dados binarios (BLOB) utilizando `PreparedStatement.setBinaryStream()` e `ResultSet.getBlob()`.

**Arquivo:** `src/TestaBlob.java`

**Criacao da tabela:**
```sql
CREATE TABLE IF NOT EXISTS ARQUIVO (
    ID INT AUTO_INCREMENT PRIMARY KEY,
    NOME VARCHAR(255),
    CONTEUDO LONGBLOB,
    TIPO VARCHAR(100)
)
```

**Escrita:**
```java
String conteudo = "Texto armazenado como BLOB.";
ByteArrayInputStream bais = new ByteArrayInputStream(conteudo.getBytes());
stm.setBinaryStream(2, bais, conteudo.length());
stm.execute();
```

**Leitura:**
```java
Blob blob = rs.getBlob("CONTEUDO");
InputStream is = blob.getBinaryStream();
BufferedReader reader = new BufferedReader(new InputStreamReader(is));
```

---

# Feature: Datas e Timestamps

> **Versao:** 1.0.0
> **Implementada em:** 2026-06-19
> **Status:** Concluida

---

## Resumo

Manipulacao de tipos temporais com JDBC: `java.sql.Date`, `java.sql.Time`, `java.sql.Timestamp` e conversao para `java.time` (LocalDate, LocalTime, LocalDateTime).

**Arquivo:** `src/TestaDatas.java`

```java
LocalDate data = LocalDate.of(2026, 7, 4);
LocalTime hora = LocalTime.of(14, 30, 0);
LocalDateTime timestamp = LocalDateTime.of(2026, 7, 4, 14, 30, 0);

stm.setDate(1, Date.valueOf(data));
stm.setTime(2, Time.valueOf(hora));
stm.setTimestamp(3, Timestamp.valueOf(timestamp));
```

**Leitura:**
```java
LocalDate data = rs.getDate("DATA_EVENTO").toLocalDate();
LocalTime hora = rs.getTime("HORA_EVENTO").toLocalTime();
LocalDateTime ts = rs.getTimestamp("TIMESTAMP_EVENTO").toLocalDateTime();
```

---

# Feature: Abstracao Multi-Banco

> **Versao:** 1.0.0
> **Implementada em:** 2026-06-19
> **Status:** Concluida

---

## Resumo

Configuracao flexivel de conexoes JDBC via `DatabaseConfig`, permitindo conectar a diferentes bancos com parametros customizados.

**Arquivo:** `src/DatabaseConfig.java`

**Metodos factory:**
```java
// MySQL local com valores padrao
DatabaseConfig.mysql("loja_virtual", "root", "root");

// MySQL remoto com host e porta customizados
DatabaseConfig.mysql("192.168.1.100", 3306, "loja_virtual", "root", "root");

// Configuracao manual com URL completa
new DatabaseConfig("jdbc:postgresql://localhost:5432/meubanco", "user", "pass");
```

**Uso com ConnectionFactory:**
```java
DatabaseConfig config = DatabaseConfig.mysql("loja_virtual", "root", "root");
ConnectionFactory factory = new DriverManagerConnectionFactory(config);
// ou
ConnectionFactory factory = new HikariConnectionFactory(config);
```

**Metadata do banco:** `TestaMultibanco.java` demonstra leitura de metadados via `DatabaseMetaData` (produto, versao, driver, URL).

---

## Trechos de Codigo Relevantes

### ConnectionFactory - Factory de Conexao

```java
public class ConnectionFactory {
    public Connection recuperaConexao() throws SQLException {
        return DriverManager.getConnection(
            "jdbc:mysql://localhost/loja_virtual?serverTimezone=UTC",
            "root",
            "root"
        );
    }
}
```

### Padrao de Iteracao ResultSet

```java
String sql = "SELECT ID, NOME, DESCRICAO FROM PRODUTO";
try (Connection connection = factory.recuperaConexao();
     PreparedStatement stm = connection.prepareStatement(sql);
     ResultSet rst = stm.executeQuery()) {

    while (rst.next()) {
        Integer id = rst.getInt("ID");
        String nome = rst.getString("NOME");
        String descricao = rst.getString("DESCRICAO");
        // processar dados
    }
}
```