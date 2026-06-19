public class TestaAtualizacao {
    public static void main(String[] args) {
        ConnectionFactory factory = new DriverManagerConnectionFactory();
        ProdutoDAO dao = new ProdutoDAO(factory);

        Produto p = dao.buscarPorId(1);
        if (p != null) {
            System.out.println("Antes: " + p);
            p.setNome(p.getNome() + " (atualizado)");
            p.setDescricao(p.getDescricao() + " - versao 2");
            int linhas = dao.atualizar(p);
            System.out.println("Linhas afetadas: " + linhas);
            System.out.println("Depois: " + dao.buscarPorId(1));
        } else {
            System.out.println("Produto nao encontrado para atualizacao.");
        }
    }
}
