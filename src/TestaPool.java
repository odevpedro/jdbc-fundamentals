public class TestaPool {
    public static void main(String[] args) {
        System.out.println("=== Teste com HikariCP (Pool de Conexoes) ===");

        try (HikariConnectionFactory pool = new HikariConnectionFactory()) {
            System.out.println("Pool iniciado.");
            System.out.println("Conexoes totais: " + pool.getTotalConnections());
            System.out.println("Conexoes ativas: " + pool.getActiveConnections());
            System.out.println("Conexoes ociosas: " + pool.getIdleConnections());

            ProdutoDAO dao = new ProdutoDAO(pool);

            System.out.println("\nInserindo produto via pool...");
            Produto p = dao.salvar(new Produto("Produto do Pool", "Inserido via HikariCP"));
            System.out.println("Inserido: " + p);

            System.out.println("\nEstado do pool apos uso:");
            System.out.println("Conexoes totais: " + pool.getTotalConnections());
            System.out.println("Conexoes ativas: " + pool.getActiveConnections());
            System.out.println("Conexoes ociosas: " + pool.getIdleConnections());

        } catch (Exception e) {
            System.err.println("Erro no pool: " + e.getMessage());
        }

        System.out.println("\nPool fechado automaticamente (try-with-resources).");
    }
}
