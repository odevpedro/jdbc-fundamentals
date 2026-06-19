import java.sql.*;
import java.time.*;

public class TestaDatas {
    public static void main(String[] args) {
        ConnectionFactory factory = new DriverManagerConnectionFactory();

        try (Connection conn = factory.recuperaConexao()) {
            Statement stm = conn.createStatement();
            stm.execute("CREATE TABLE IF NOT EXISTS EVENTO (" +
                "ID INT AUTO_INCREMENT PRIMARY KEY, " +
                "NOME VARCHAR(255), " +
                "DATA_EVENTO DATE, " +
                "HORA_EVENTO TIME, " +
                "TIMESTAMP_EVENTO DATETIME)");
            stm.close();
        } catch (SQLException e) {
            System.err.println("Erro ao criar tabela EVENTO: " + e.getMessage());
        }

        try (Connection conn = factory.recuperaConexao();
             PreparedStatement stm = conn.prepareStatement(
                 "INSERT INTO EVENTO (NOME, DATA_EVENTO, HORA_EVENTO, TIMESTAMP_EVENTO) VALUES (?, ?, ?, ?)",
                 Statement.RETURN_GENERATED_KEYS)) {

            LocalDate data = LocalDate.of(2026, 7, 4);
            LocalTime hora = LocalTime.of(14, 30, 0);
            LocalDateTime timestamp = LocalDateTime.of(2026, 7, 4, 14, 30, 0);

            stm.setString(1, "Lancamento JDBC");
            stm.setDate(2, Date.valueOf(data));
            stm.setTime(3, Time.valueOf(hora));
            stm.setTimestamp(4, Timestamp.valueOf(timestamp));
            stm.execute();

            try (ResultSet rs = stm.getGeneratedKeys()) {
                if (rs.next()) {
                    System.out.println("Evento inserido com ID: " + rs.getInt(1));
                }
            }

        } catch (SQLException e) {
            System.err.println("Erro ao inserir data: " + e.getMessage());
        }

        try (Connection conn = factory.recuperaConexao();
             PreparedStatement stm = conn.prepareStatement(
                 "SELECT ID, NOME, DATA_EVENTO, HORA_EVENTO, TIMESTAMP_EVENTO FROM EVENTO");
             ResultSet rs = stm.executeQuery()) {

            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("ID"));
                System.out.println("Evento: " + rs.getString("NOME"));
                System.out.println("Data: " + rs.getDate("DATA_EVENTO").toLocalDate());
                System.out.println("Hora: " + rs.getTime("HORA_EVENTO").toLocalTime());
                System.out.println("Timestamp: " + rs.getTimestamp("TIMESTAMP_EVENTO").toLocalDateTime());
                System.out.println("---");
            }

        } catch (SQLException e) {
            System.err.println("Erro ao consultar datas: " + e.getMessage());
        }
    }
}
