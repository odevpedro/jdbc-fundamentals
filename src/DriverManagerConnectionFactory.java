import java.sql.Connection;
import java.sql.SQLException;

public class DriverManagerConnectionFactory implements ConnectionFactory {
    private final DatabaseConfig config;

    public DriverManagerConnectionFactory() {
        this(DatabaseConfig.mysql("loja_virtual", "root", "root"));
    }

    public DriverManagerConnectionFactory(DatabaseConfig config) {
        this.config = config;
    }

    @Override
    public Connection recuperaConexao() {
        try {
            return config.createConnection();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao conectar ao banco: " + e.getMessage(), e);
        }
    }
}
