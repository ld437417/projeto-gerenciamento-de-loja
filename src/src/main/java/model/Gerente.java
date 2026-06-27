package model;
import java.sql.*;



public class Gerente {

    public void inserir(String cpf, String nome, double salario, int idSetor) {
        String sql = "INSERT INTO gerente (cpf, nome, salario, id_setor) VALUES (?, ?, ?, ?)";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, cpf);
            stmt.setString(2, nome);
            stmt.setDouble(3, salario);
            stmt.setInt(4, idSetor);

            stmt.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public ResultSet consultarPorCpf(String cpf) throws SQLException {
        String sql = "SELECT * FROM gerente WHERE cpf = ?";

        Connection conn = ConnectionFactory.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1, cpf);

        return stmt.executeQuery();
    }
    // botao listar todos
    public ResultSet listarTodos() throws SQLException {
    String sql = "SELECT * FROM gerente";
    Connection conn = ConnectionFactory.getConnection();
    PreparedStatement stmt = conn.prepareStatement(sql);
    return stmt.executeQuery();
}

    public void alterar(String cpf, String nome,  double salario, int idSetor) {
        String sql = "UPDATE gerente SET nome = ?, salario = ?, id_setor = ?, WHERE cpf = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nome);
            stmt.setDouble(2, salario);
            stmt.setInt(3, idSetor);
            stmt.setString(4, cpf);

            stmt.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void remover(String cpf) {
        String sql = "DELETE FROM gerente WHERE cpf = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, cpf);
            stmt.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
