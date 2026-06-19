import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProdutoDAO {
    private final ConnectionFactory factory;

    public ProdutoDAO(ConnectionFactory factory) {
        this.factory = factory;
    }

    public Produto salvar(Produto produto) {
        String sql = "INSERT INTO PRODUTO (nome, descricao) VALUES (?, ?)";
        try (Connection conn = factory.recuperaConexao();
             PreparedStatement stm = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stm.setString(1, produto.getNome());
            stm.setString(2, produto.getDescricao());
            stm.execute();
            try (ResultSet rs = stm.getGeneratedKeys()) {
                if (rs.next()) {
                    produto.setId(rs.getInt(1));
                }
            }
            return produto;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir produto: " + e.getMessage(), e);
        }
    }

    public List<Produto> listar() {
        return listar("ID, NOME, DESCRICAO", "", null);
    }

    public List<Produto> listar(String filtroWhere, Object... parametros) {
        String sql = "SELECT ID, NOME, DESCRICAO FROM PRODUTO";
        if (filtroWhere != null && !filtroWhere.isEmpty()) {
            sql += " WHERE " + filtroWhere;
        }
        sql += " ORDER BY ID";
        List<Produto> produtos = new ArrayList<>();
        try (Connection conn = factory.recuperaConexao();
             PreparedStatement stm = conn.prepareStatement(sql)) {
            if (parametros != null) {
                for (int i = 0; i < parametros.length; i++) {
                    stm.setObject(i + 1, parametros[i]);
                }
            }
            try (ResultSet rs = stm.executeQuery()) {
                while (rs.next()) {
                    produtos.add(new Produto(
                        rs.getInt("ID"),
                        rs.getString("NOME"),
                        rs.getString("DESCRICAO")
                    ));
                }
            }
            return produtos;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar produtos: " + e.getMessage(), e);
        }
    }

    public Produto buscarPorId(int id) {
        String sql = "SELECT ID, NOME, DESCRICAO FROM PRODUTO WHERE ID = ?";
        try (Connection conn = factory.recuperaConexao();
             PreparedStatement stm = conn.prepareStatement(sql)) {
            stm.setInt(1, id);
            try (ResultSet rs = stm.executeQuery()) {
                if (rs.next()) {
                    return new Produto(rs.getInt("ID"), rs.getString("NOME"), rs.getString("DESCRICAO"));
                }
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar produto: " + e.getMessage(), e);
        }
    }

    public int atualizar(Produto produto) {
        String sql = "UPDATE PRODUTO SET nome = ?, descricao = ? WHERE ID = ?";
        try (Connection conn = factory.recuperaConexao();
             PreparedStatement stm = conn.prepareStatement(sql)) {
            stm.setString(1, produto.getNome());
            stm.setString(2, produto.getDescricao());
            stm.setInt(3, produto.getId());
            return stm.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar produto: " + e.getMessage(), e);
        }
    }

    public int deletar(int id) {
        String sql = "DELETE FROM PRODUTO WHERE ID = ?";
        try (Connection conn = factory.recuperaConexao();
             PreparedStatement stm = conn.prepareStatement(sql)) {
            stm.setInt(1, id);
            return stm.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao deletar produto: " + e.getMessage(), e);
        }
    }

    public int deletarComWhere(String where, Object... parametros) {
        String sql = "DELETE FROM PRODUTO WHERE " + where;
        try (Connection conn = factory.recuperaConexao();
             PreparedStatement stm = conn.prepareStatement(sql)) {
            for (int i = 0; i < parametros.length; i++) {
                stm.setObject(i + 1, parametros[i]);
            }
            return stm.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao deletar produtos: " + e.getMessage(), e);
        }
    }
}
