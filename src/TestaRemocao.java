public class TestaRemocao {
    public static void main(String[] args) {
        ConnectionFactory factory = new DriverManagerConnectionFactory();
        ProdutoDAO dao = new ProdutoDAO(factory);

        int linhas = dao.deletarComWhere("ID > ?", 5);
        System.out.println("Linhas removidas (ID > 5): " + linhas);
    }
}
