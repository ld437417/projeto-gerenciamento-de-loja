package model;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Produto {

    /* ================== INSERIR ================== */
    public void inserir(String nome, String categoria,
                         String material, String corPrincipal, double preco) {

        String sql = "INSERT INTO produto (nome, categoria, material, cor_principal, preco) " +
                     "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nome);
            stmt.setString(2, categoria);
            stmt.setString(3, material);
            stmt.setString(4, corPrincipal);
            stmt.setDouble(5, preco);

            stmt.executeUpdate();

        } catch (Exception e) {
            System.out.println("Erro ao inserir produto: " + e.getMessage());
        }
    }

    /* ================== ALTERAR ================== */
    public void alterar(int id, String nome, String categoria,
                         String material, String corPrincipal, double preco) {

        String sql = "UPDATE produto SET nome=?, categoria=?, material=?, cor_principal=?, preco=? WHERE id=?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nome);
            stmt.setString(2, categoria);
            stmt.setString(3, material);
            stmt.setString(4, corPrincipal);
            stmt.setDouble(5, preco);
            stmt.setInt(6, id);

            stmt.executeUpdate();

        } catch (Exception e) {
            System.out.println("Erro ao alterar produto: " + e.getMessage());
        }
    }

    /* ================== REMOVER ================== */
    public void remover(int id) {

        String sql = "DELETE FROM produto WHERE id=?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (Exception e) {
            System.out.println("Erro ao remover produto: " + e.getMessage());
        }
    }

    public ResultSet listarTodos() throws SQLException {
    String sql = "SELECT * FROM produto";
    Connection conn = ConnectionFactory.getConnection();
    PreparedStatement stmt = conn.prepareStatement(sql);
    return stmt.executeQuery();
}

    /* ================== CONSULTAR POR ID ================== */
    public ResultSet consultarPorId(int id) {

        String sql = "SELECT * FROM produto WHERE id=?";

        try {
            Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);

            return stmt.executeQuery(); // conexão fechada no Servlet

        } catch (Exception e) {
            System.out.println("Erro ao consultar produto: " + e.getMessage());
            return null;
        }
    }
}
