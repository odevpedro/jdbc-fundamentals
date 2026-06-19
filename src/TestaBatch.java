import java.sql.*;

public class TestaBatch {
    public static void main(String[] args) {
        ConnectionFactory factory = new DriverManagerConnectionFactory();

        try (Connection conn = factory.recuperaConexao()) {
            conn.setAutoCommit(false);

            try (PreparedStatement stm = conn.prepareStatement(
                    "INSERT INTO PRODUTO (nome, descricao) VALUES (?, ?)")) {

                for (int i = 1; i <= 10; i++) {
                    stm.setString(1, "Produto Batch " + i);
                    stm.setString(2, "Inserido em lote - item " + i);
                    stm.addBatch();
                }

                int[] resultados = stm.executeBatch();
                conn.commit();

                int total = 0;
                for (int r : resultados) {
                    total += r;
                }
                System.out.println("Batch concluido. " + total + " registros inseridos.");

            } catch (SQLException e) {
                conn.rollback();
                System.err.println("Erro no batch, rollback efetuado: " + e.getMessage());
            }

        } catch (SQLException e) {
            System.err.println("Erro na conexao: " + e.getMessage());
        }
    }
}
