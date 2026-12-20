import java.sql.Connection;
import java.sql.Statement;

public class ProdutoDAOTest {
    public static void main(String[] args) throws Exception {
        DatabaseConfig config = new DatabaseConfig(
            "jdbc:mysql://127.0.0.1:3306/loja_ci?allowPublicKeyRetrieval=true&useSSL=false",
            "ci", "ci");
        try (Connection connection = config.createConnection();
             Statement statement = connection.createStatement()) {
            statement.execute("""
                CREATE TABLE PRODUTO (
                    ID INT PRIMARY KEY AUTO_INCREMENT,
                    NOME VARCHAR(100) NOT NULL,
                    DESCRICAO VARCHAR(255)
                )
                """);
        }
        ProdutoDAO dao = new ProdutoDAO(new DriverManagerConnectionFactory(config));
        assert dao.listar().isEmpty();
        Produto mouse = dao.salvar(new Produto("Mouse", "Sem fio"));
        Produto teclado = dao.salvar(new Produto("Teclado", "USB"));
        assert mouse.getId() != null;
        var produtos = dao.listar();
        assert produtos.size() == 2;
        assert produtos.get(0).getId().equals(mouse.getId());
        var filtrados = dao.listar("NOME LIKE ?", "%Teclado%");
        assert filtrados.size() == 1;
        assert filtrados.get(0).getId().equals(teclado.getId());
        mouse.setDescricao("Com fio");
        int alterados = dao.atualizar(mouse);
        assert alterados == 1;
        assert "Com fio".equals(dao.buscarPorId(mouse.getId()).getDescricao());
        int removidos = dao.deletar(mouse.getId());
        assert removidos == 1;
        assert dao.buscarPorId(mouse.getId()) == null;
        assert dao.listar().size() == 1;
    }
}
