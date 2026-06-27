package model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.sql.Connection; // Classe utilitária para pegar conexão com o banco


public class Venda {

    private int id;
    private String produto;
    private String funcionario;
    private int quantidade;
    private double valorTotal;
    private Timestamp dataVenda;

    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getProduto() { return produto; }
    public void setProduto(String produto) { this.produto = produto; }
    public String getFuncionario() { return funcionario; }
    public void setFuncionario(String funcionario) { this.funcionario = funcionario; }
    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }
    public double getValorTotal() { return valorTotal; }
    public void setValorTotal(double valorTotal) { this.valorTotal = valorTotal; }
    public Timestamp getDataVenda() { return dataVenda; }
    public void setDataVenda(Timestamp dataVenda) { this.dataVenda = dataVenda; }

    // Registrar venda
    public void registrarVenda(int idProduto, String cpfFuncionario, int quantidade, double valorTotal) throws Exception {
        String sql = "INSERT INTO venda (id_produto, cpf_funcionario, quantidade, valor_total) VALUES (?, ?, ?, ?)";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, idProduto);
            pst.setString(2, cpfFuncionario);
            pst.setInt(3, quantidade);
            pst.setDouble(4, valorTotal);

            pst.executeUpdate();
        }
    }
 // Localize o método listarTodos() na sua classe Venda.java e substitua a String sql:

    public List<Venda> listarTodos() throws Exception {
        List<Venda> vendas = new ArrayList<>();
        
        // SQL Corrigido: p.nome em vez de p.descricao
        String sql = "SELECT v.id, v.quantidade, v.valor_total, v.data_venda, " +
                     "p.nome AS nome_produto, f.nome AS nome_funcionario " + 
                     "FROM venda v " +
                     "JOIN produto p ON v.id_produto = p.id " +
                     "JOIN funcionario f ON v.cpf_funcionario = f.cpf";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                Venda v = new Venda();
                v.setId(rs.getInt("id"));
                // Use os apelidos (Aliases) definidos no SELECT acima
                v.setProduto(rs.getString("nome_produto")); 
                v.setFuncionario(rs.getString("nome_funcionario"));
                v.setQuantidade(rs.getInt("quantidade"));
                v.setValorTotal(rs.getDouble("valor_total"));
                v.setDataVenda(rs.getTimestamp("data_venda"));
                vendas.add(v);
            }
        }
        return vendas;
    }
}
    