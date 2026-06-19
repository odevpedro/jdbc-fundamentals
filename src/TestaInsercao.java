public class TestaInsercao {
    public static void main(String[] args) {
        ConnectionFactory factory = new DriverManagerConnectionFactory();
        ProdutoDAO dao = new ProdutoDAO(factory);

        Produto p1 = dao.salvar(new Produto("Teclado Mecanico", "Teclado RGB Cherry MX"));
        System.out.println("Inserido: " + p1);

        Produto p2 = dao.salvar(new Produto("Monitor 4K", "Monitor 27 polegadas 4K IPS"));
        System.out.println("Inserido: " + p2);
    }
}
