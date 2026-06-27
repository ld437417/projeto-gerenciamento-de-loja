package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Setor {

    /* ================== VERIFICAR VÍNCULOS ================== */
    public boolean possuiVinculos(int idSetor) throws SQLException {
        String sql = "SELECT (SELECT COUNT(*) FROM funcionario WHERE id_setor = ?) + " +
                     "(SELECT COUNT(*) FROM gerente WHERE id_setor = ?) as total";
        
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, idSetor);
            stmt.setInt(2, idSetor);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("total") > 0;
                }
            }
        }
        return false;
    }

    /* ================== REMOVER ================== */
    public void remover(int id) {
        try {
            if (possuiVinculos(id)) {
                System.out.println("Não é possível remover: Existem vínculos.");
                return; 
            }

            String sql = "DELETE FROM setor WHERE id=?";

            try (Connection conn = ConnectionFactory.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(sql)) {

                stmt.setInt(1, id);
                stmt.executeUpdate();
            }

        } catch (Exception e) {
            System.out.println("Erro ao remover setor: " + e.getMessage());
        }
    }

    /* ================== INSERIR ================== */
    public void inserir(String setorResponsavel, String descricao) {
        String sql = "INSERT INTO setor (setor_responsavel, descricao) VALUES (?, ?)";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, setorResponsavel);
            stmt.setString(2, descricao);
            stmt.executeUpdate();

        } catch (Exception e) {
            System.out.println("Erro ao inserir setor: " + e.getMessage());
        }
    }

    /* ================== ALTERAR ================== */
    public void alterar(int id, String setorResponsavel, String descricao) {
        String sql = "UPDATE setor SET setor_responsavel=?, descricao=? WHERE id=?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, setorResponsavel);
            stmt.setString(2, descricao);
            stmt.setInt(3, id);
            stmt.executeUpdate();

        } catch (Exception e) {
            System.out.println("Erro ao alterar setor: " + e.getMessage());
        }
    }

    /* ================== LISTAR TODOS ================== */
    public ResultSet listarTodos() throws SQLException {
        String sql = "SELECT * FROM setor";
        Connection conn = ConnectionFactory.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql);
        return stmt.executeQuery();
    }

    /* ================== CONSULTAR POR ID ================== */
    public ResultSet consultarPorId(int id) {
        String sql = "SELECT * FROM setor WHERE id=?";
        try {
            Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            return stmt.executeQuery();
        } catch (Exception e) {
            System.out.println("Erro ao consultar setor: " + e.getMessage());
            return null;
        }
    }
}