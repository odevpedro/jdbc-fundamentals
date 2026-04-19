# System Feature Flows

> Registro historico e incremental dos fluxos internos de cada funcionalidade.
> Este documento cresce a cada nova feature implementada e **nunca tem secoes removidas**.

---

## Indice

- [Visao Geral da Arquitetura](#visao-geral-da-arquitetura)
- [Convencoes deste Documento](#convencoes-deste-documento)
- [Feature: Conexao com Banco de Dados](#feature-conexao-com-banco-de-dados)
- [Feature: Operacao SELECT](#feature-operacao-select)
- [Feature: Operacao INSERT](#feature-operacao-insert)
- [Feature: Operacao DELETE](#feature-operacao-delete)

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
| `Statement`   | Execucao de comandos SQL estaticos                              |
| `ResultSet`    | Iteracao sobre resultados de consultas                          |

---

## Convencoes deste Documento

- **Conexoes** sao fechadas manualmente apos uso
- **Statements** sao criados a partir deConnection
- **ResultSets** nao sao navegaveis por padrao (TYPE_FORWARD_ONLY)
- **SQLException** e propagada sem tratamento sofisticado (projeto de aprendizado)

---

---

# Feature: Conexao com Banco de Dados

> **Versao:** 1.0.0
> **Implementada em:** 2026-04-17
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
- **Metodo:** `recupaconexao()`

O metodo e chamado por outras classes para obter uma conexao ativa.

---

### 2. Configuracao de Conexao

- **Arquivo:** `src/ConnectionFactory.java`
- **Driver:** `com.mysql.cj.jdbc.Driver` (carregado implicitamente)

```java
DriverManager.getConnection("jdbc:mysql://localhost/loja_virtual?useTimezone=true&ServerTimezone=UTC", "root", "root");
```

**Parametros da URL JDBC:**

| Parametro | Valor | Descricao |
|-----------|-------|-----------|
| Protocolo | `jdbc:mysql` | Driver MySQL |
| Host | `localhost` | Servidor do banco |
| Banco | `loja_virtual` | Nome do banco |
| Timezone | `useTimezone=true&ServerTimezone=UTC` | Configuracao de fuso horario |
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

> **Versao:** 1.0.0
> **Implementada em:** 2026-04-17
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
Statement stm = connection.createStatement();
boolean resultado = stm.execute("SELECT ID, NOME, DESCRICAO FROM PRODUTO");
ResultSet rst = stm.getResultSet();
```

**Fluxo:**
1. Criar Statement a partir da Connection
2. Executar comando SQL com `execute()`
3. Obter ResultSet com `getResultSet()`
4. Iterar com `while(rst.next())`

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

> **Versao:** 1.0.0
> **Implementada em:** 2026-04-17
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
stm.execute("INSERT INTO PRODUTO (nome, descricao) VALUES ('Mouse', 'Mouse sem fio')", Statement.RETURN_GENERATED_KEYS);
ResultSet resultSet = stm.getGeneratedKeys();
```

**Flag:** `RETURN_GENERATED_KEYS` requisita as chaves geradas.

---

### 3. Obtencao de ID Gerado

```java
while (resultSet.next()) {
    Integer id = resultSet.getInt(1);
    System.out.println("O id criado foi: " + id);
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

> **Versao:** 1.0.0
> **Implementada em:** 2026-04-17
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
stm.execute("DELETE FROM PRODUTO WHERE ID > 2");
Integer linhasModificadas = stm.getUpdateCount();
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

## Trechos de Codigo Relevantes

### ConnectionFactory - Factory de Conexao

```java
public class ConnectionFactory {
    public Connection recupaconexao() throws SQLException {
        return DriverManager.getConnection(
            "jdbc:mysql://localhost/loja_virtual?useTimezone=true&ServerTimezone=UTC",
            "root",
            "root"
        );
    }
}
```

### Padrao de Iteracao ResultSet

```java
ResultSet rst = stm.getResultSet();
while(rst.next()) {
    Integer id = rst.getInt("ID");
    String nome = rst.getString("NOME");
    String descricao = rst.getString("DESCRICAO");
    // processar dados
}
```