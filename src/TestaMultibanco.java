import java.sql.*;

public class TestaMultibanco {
    public static void main(String[] args) {
        System.out.println("=== Abstracao Multi-Banco ===");

        DatabaseConfig mysqlConfig = DatabaseConfig.mysql("loja_virtual", "root", "root");
        System.out.println("MySQL URL: " + mysqlConfig.getUrl());

        DatabaseConfig mysqlRemoto = DatabaseConfig.mysql("192.168.1.100", 3306, "loja_virtual", "root", "root");
        System.out.println("MySQL Remoto URL: " + mysqlRemoto.getUrl());

        try (Connection conn = mysqlConfig.createConnection()) {
            DatabaseMetaData meta = conn.getMetaData();
            System.out.println("\nConectado ao banco:");
            System.out.println("  Produto: " + meta.getDatabaseProductName());
            System.out.println("  Versao: " + meta.getDatabaseProductVersion());
            System.out.println("  Driver: " + meta.getDriverName());
            System.out.println("  URL: " + meta.getURL());

            ConnectionFactory factory = new DriverManagerConnectionFactory(mysqlConfig);
            ProdutoDAO dao = new ProdutoDAO(factory);

            int total = dao.listar().size();
            System.out.println("\nTotal de produtos cadastrados: " + total);

        } catch (SQLException e) {
            System.err.println("Erro: " + e.getMessage());
        }
    }
}
