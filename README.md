# Curso Especialista JDBC

Seja bem-vindo ao curso **Especialista JDBC**! Neste curso, você aprenderá desde os conceitos fundamentais de acesso a banco de dados com JDBC até práticas mais avançadas, como pooling de conexões, transações e manipulação de exceções.

## Conteúdo do Curso

### Introdução
- O que é JDBC?
- Arquitetura e funcionamento do JDBC
- Quando e por que utilizar JDBC?

### Preparando o Ambiente
- Instalando o JDK
- Instalando e configurando o MySQL ou PostgreSQL
- Instalando drivers JDBC
- Configurando o projeto Java na IDE
- Conectando o Java a um banco de dados

### Conceitos Fundamentais
- O que é uma conexão (`Connection`)?
- Entendendo `Statement` e `PreparedStatement`
- Diferença entre `Statement`, `PreparedStatement` e `CallableStatement`
- Execução de comandos SQL no Java
- Lidando com Result Sets (`ResultSet`)

### Operações CRUD com JDBC
- Inserindo dados no banco
- Consultando dados
- Atualizando registros
- Removendo registros
- Lidando com parâmetros no `PreparedStatement`
- Boas práticas de uso de Statements

### Trabalhando com ResultSet
- Navegação no ResultSet
- Mapeando ResultSet para Objetos (DAO)
- Tratamento de tipos (String, Int, Date, Double, etc.)
- Lidando com resultados vazios

### Gerenciamento de Transações
- O que é uma transação?
- Commit e rollback manual
- Desabilitando o autoCommit
- Tratamento de erros em transações
- Salvando múltiplos registros com controle transacional

### Tratamento de Erros e Exceções
- Lidando com `SQLException`
- Analisando códigos e mensagens de erro
- Implementando tratamento robusto
- Gerenciamento de exceções encadeadas
- Uso de `try-with-resources` para fechar conexões automaticamente

### Pool de Conexões
- O que é um pool de conexões?
- Por que usar?
- Configurando HikariCP no projeto
- Comparativo entre HikariCP, Apache DBCP e C3P0
- Implementação de pool de conexões no JDBC puro

### Operações Avançadas
- Executando Stored Procedures com `CallableStatement`
- Trabalhando com parâmetros IN, OUT e INOUT
- Manipulando dados binários (imagens, arquivos) com `BLOB` e `CLOB`
- Lidando com datas e timestamps
- Uso de batch para inserções em massa
- Como obter chave gerada automaticamente (`getGeneratedKeys`)

### Segurança no JDBC
- Protegendo contra SQL Injection
- Boas práticas com PreparedStatements
- Cuidados com logs sensíveis
- Criptografia de dados no banco (visão geral)

### Padrões de Projeto com JDBC
- Implementando o padrão DAO (Data Access Object)
- Organização da camada de persistência
- Separação de responsabilidades
- Criação de uma factory de conexões

### Boas Práticas e Performance
- Reaproveitamento de conexões
- Quando e como usar batch
- Indexação no banco de dados
- Cuidados com ResultSet aberto
- Monitoramento e profiling de queries

### Integração com Aplicações Java
- Uso de JDBC em aplicações desktop
- Uso de JDBC em aplicações web (servlets, JSP, Spring)
- Integração com frameworks ORM (Hibernate, JPA)
- Quando usar JDBC puro vs. ORM

### Trabalhando com Multibanco
- Uso de múltiplos drivers
- Suporte a diferentes bancos (MySQL, PostgreSQL, Oracle, SQL Server)
- Abstraindo conexões para múltiplos bancos

### Conclusão
- Revisão dos tópicos
- Próximos passos na jornada de banco de dados com Java
- Dicas para aprofundamento (JPA, Hibernate, Spring Data, etc.)

---

## Sobre o Curso
Este é um curso completo, do básico ao avançado, para quem deseja dominar **JDBC**, o padrão de acesso a banco de dados do Java, aprendendo desde conexões simples até operações avançadas com segurança, transações e pooling de conexões.

---
