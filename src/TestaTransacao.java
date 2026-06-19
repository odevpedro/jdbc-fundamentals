import java.sql.*;

public class TestaTransacao {
    public static void main(String[] args) {
        ConnectionFactory factory = new DriverManagerConnectionFactory();

        try (Connection conn = factory.recuperaConexao()) {
            conn.setAutoCommit(false);

            try (PreparedStatement stm1 = conn.prepareStatement(
                    "INSERT INTO PRODUTO (nome, descricao) VALUES (?, ?)")) {
                stm1.setString(1, "Produto Transacao 1");
                stm1.setString(2, "Criado dentro de transacao");
                stm1.execute();
                System.out.println("Primeiro insert executado.");
            }

            Savepoint sp = conn.setSavepoint("apos_primeiro_insert");

            try (PreparedStatement stm2 = conn.prepareStatement(
                    "INSERT INTO PRODUTO (nome, descricao) VALUES (?, ?)")) {
                stm2.setString(1, "Produto Transacao 2");
                stm2.setString(2, "Este sera desfeito com rollback");
                stm2.execute();
                System.out.println("Segundo insert executado.");
            }

            conn.rollback(sp);
            System.out.println("Rollback ate o savepoint - segundo insert desfeito.");

            conn.commit();
            System.out.println("Commit efetuado - apenas o primeiro insert persiste.");

        } catch (SQLException e) {
            System.err.println("Erro na transacao: " + e.getMessage());
        }
    }
}
