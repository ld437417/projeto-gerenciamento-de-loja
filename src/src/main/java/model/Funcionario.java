package model;
import java.sql.*;

public class Funcionario {

    public void inserir(String cpf, String nome, String cargo, double salario, int idSetor) {
        String sql = "INSERT INTO funcionario (cpf, nome, cargo, salario, id_setor) VALUES (?, ?, ?, ?,?)";

        try (Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, cpf);
            stmt.setString(2, nome);
            stmt.setString(3, cargo);
            stmt.setDouble(4, salario);
            stmt.setInt(5, idSetor);
            stmt.executeUpdate();

            System.out.println("Funcionário cadastrado!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Consulta por CPF
    public ResultSet consultarPorCpf(String cpf) throws SQLException {
        String sql = "SELECT * FROM funcionario WHERE cpf = ?";

        Connection conn = ConnectionFactory.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1, cpf);

        return stmt.executeQuery();
    }

    // Alterar usando CPF
    public void alterar(String cpf, String nome, String cargo, double salario) {
        String sql = "UPDATE funcionario SET nome = ?, cargo = ?, salario = ? WHERE cpf = ?";

        try (Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nome);
            stmt.setString(2, cargo);
            stmt.setDouble(3, salario);
            stmt.setString(4, cpf);

            int linhas = stmt.executeUpdate();

            if (linhas > 0) {
                System.out.println("Funcionário atualizado!");
            } else {
                System.out.println("CPF não encontrado.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Remover usando CPF
    public void remover(String cpf) {
        String sql = "DELETE FROM funcionario WHERE cpf = ?";

        try (Connection conn = ConnectionFactory.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, cpf);
            int linhas = stmt.executeUpdate();

            if (linhas > 0) {
                System.out.println("Funcionário removido!");
            } else {
                System.out.println("CPF não encontrado.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public ResultSet listarTodos() throws SQLException {
    String sql = "SELECT * FROM funcionario";
    Connection conn = ConnectionFactory.getConnection();
    PreparedStatement stmt = conn.prepareStatement(sql);
    return stmt.executeQuery();
}
}
