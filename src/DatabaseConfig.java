import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConfig {
    private final String url;
    private final String user;
    private final String password;

    public DatabaseConfig(String url, String user, String password) {
        this.url = url;
        this.user = user;
        this.password = password;
    }

    public static DatabaseConfig mysql(String db, String user, String password) {
        return new DatabaseConfig(
            "jdbc:mysql://localhost/" + db + "?serverTimezone=UTC",
            user, password
        );
    }

    public static DatabaseConfig mysql(String host, int port, String db, String user, String password) {
        return new DatabaseConfig(
            "jdbc:mysql://" + host + ":" + port + "/" + db + "?serverTimezone=UTC",
            user, password
        );
    }

    public String getUrl() { return url; }
    public String getUser() { return user; }
    public String getPassword() { return password; }

    public Connection createConnection() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }
}
