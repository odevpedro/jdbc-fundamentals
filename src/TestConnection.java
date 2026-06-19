import java.util.List;

public class TestConnection {
    public static void main(String[] args) {
        ConnectionFactory factory = new DriverManagerConnectionFactory();
        ProdutoDAO dao = new ProdutoDAO(factory);

        System.out.println("=== Todos os produtos ===");
        List<Produto> produtos = dao.listar();
        produtos.forEach(System.out::println);

        System.out.println("\n=== Produtos com 'Mouse' no nome ===");
        List<Produto> filtrados = dao.listar("NOME LIKE ?", "%Mouse%");
        filtrados.forEach(System.out::println);

        System.out.println("\n=== Busca por ID 1 ===");
        Produto p = dao.buscarPorId(1);
        System.out.println(p != null ? p : "Nao encontrado");
    }
}
