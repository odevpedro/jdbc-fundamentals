import java.io.*;
import java.sql.*;

public class TestaBlob {
    public static void main(String[] args) {
        ConnectionFactory factory = new DriverManagerConnectionFactory();

        try (Connection conn = factory.recuperaConexao()) {
            Statement stm = conn.createStatement();
            stm.execute("CREATE TABLE IF NOT EXISTS ARQUIVO (" +
                "ID INT AUTO_INCREMENT PRIMARY KEY, " +
                "NOME VARCHAR(255), " +
                "CONTEUDO LONGBLOB, " +
                "TIPO VARCHAR(100))");
            stm.close();
        } catch (SQLException e) {
            System.err.println("Erro ao criar tabela ARQUIVO: " + e.getMessage());
        }

        try (Connection conn = factory.recuperaConexao();
             PreparedStatement stm = conn.prepareStatement(
                 "INSERT INTO ARQUIVO (NOME, CONTEUDO, TIPO) VALUES (?, ?, ?)",
                 Statement.RETURN_GENERATED_KEYS)) {

            String conteudo = "Este e um arquivo de texto armazenado como BLOB via JDBC.";
            ByteArrayInputStream bais = new ByteArrayInputStream(conteudo.getBytes());

            stm.setString(1, "exemplo.txt");
            stm.setBinaryStream(2, bais, conteudo.length());
            stm.setString(3, "text/plain");
            stm.execute();

            try (ResultSet rs = stm.getGeneratedKeys()) {
                if (rs.next()) {
                    System.out.println("Arquivo inserido com ID: " + rs.getInt(1));
                }
            }

        } catch (SQLException e) {
            System.err.println("Erro ao inserir BLOB: " + e.getMessage());
        }

        try (Connection conn = factory.recuperaConexao();
             PreparedStatement stm = conn.prepareStatement(
                 "SELECT ID, NOME, CONTEUDO, TIPO FROM ARQUIVO WHERE ID = ?")) {
            stm.setInt(1, 1);

            try (ResultSet rs = stm.executeQuery()) {
                if (rs.next()) {
                    System.out.println("Nome: " + rs.getString("NOME"));
                    System.out.println("Tipo: " + rs.getString("TIPO"));

                    Blob blob = rs.getBlob("CONTEUDO");
                    try (InputStream is = blob.getBinaryStream();
                         BufferedReader reader = new BufferedReader(new InputStreamReader(is))) {
                        String linha;
                        while ((linha = reader.readLine()) != null) {
                            System.out.println("Conteudo: " + linha);
                        }
                    }
                }
            }

        } catch (SQLException | IOException e) {
            System.err.println("Erro ao ler BLOB: " + e.getMessage());
        }
    }
}
