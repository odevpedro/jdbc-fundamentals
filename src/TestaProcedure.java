import java.sql.*;

public class TestaProcedure {
    public static void main(String[] args) {
        ConnectionFactory factory = new DriverManagerConnectionFactory();

        try (Connection conn = factory.recuperaConexao()) {
            DatabaseMetaData meta = conn.getMetaData();
            ResultSet rs = meta.getProcedures(null, null, null);
            boolean temProcedure = false;

            System.out.println("=== Procedures disponiveis ===");
            while (rs.next()) {
                temProcedure = true;
                System.out.println(" - " + rs.getString("PROCEDURE_NAME"));
            }
            rs.close();

            if (!temProcedure) {
                System.out.println("Nenhuma procedure encontrada.");
                System.out.println("Crie uma procedure no MySQL para testar:");
                System.out.println("  DELIMITER $$");
                System.out.println("  CREATE PROCEDURE sp_lista_produtos()");
                System.out.println("  BEGIN");
                System.out.println("    SELECT ID, NOME, DESCRICAO FROM PRODUTO;");
                System.out.println("  END $$");
                System.out.println("  DELIMITER ;");
                return;
            }

            try (CallableStatement cstm = conn.prepareCall("{CALL sp_lista_produtos()}")) {
                boolean hasResult = cstm.execute();
                if (hasResult) {
                    try (ResultSet resultSet = cstm.getResultSet()) {
                        while (resultSet.next()) {
                            System.out.printf("ID: %d | Nome: %s | Descricao: %s%n",
                                resultSet.getInt("ID"),
                                resultSet.getString("NOME"),
                                resultSet.getString("DESCRICAO"));
                        }
                    }
                }
            }

        } catch (SQLException e) {
            System.err.println("Erro ao executar procedure: " + e.getMessage());
        }
    }
}
