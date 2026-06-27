package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.*;
import java.util.List;
import model.Venda;

@WebServlet("/VendaServlet")
public class VendaServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res) 
            throws ServletException, IOException {
        
        Venda v = new Venda();

        try {
            int idProduto = Integer.parseInt(req.getParameter("id_produto"));
            String cpfFunc = req.getParameter("cpf_funcionario");
            int qtd = Integer.parseInt(req.getParameter("quantidade"));

            // Cálculo automático do valor total buscando o preço no banco
            double precoUnitario = 0;
            try (Connection conn = model.ConnectionFactory.getConnection()) {
                PreparedStatement ps = conn.prepareStatement("SELECT preco FROM produto WHERE id = ?");
                ps.setInt(1, idProduto);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    precoUnitario = rs.getDouble("preco");
                } else {
                    throw new Exception("Produto não encontrado!");
                }
            }

            double valorTotalCalculado = precoUnitario * qtd;
            v.registrarVenda(idProduto, cpfFunc, qtd, valorTotalCalculado);
            
            // Redireciona para o próprio Servlet (doGet) para atualizar a tabela
            res.sendRedirect("VendaServlet");

        } catch (Exception e) {
            req.setAttribute("erro", e.getMessage());
            req.getRequestDispatcher("/erro.jsp").forward(req, res);
        }
    }

    protected void doGet(HttpServletRequest req, HttpServletResponse res) 
            throws ServletException, IOException {
        Venda v = new Venda();
        try {
            List<Venda> lista = v.listarTodos(); 
            req.setAttribute("historico", lista);
            req.getRequestDispatcher("/relatorioVendas.jsp").forward(req, res);
        } catch (Exception e) {
            e.printStackTrace();
            res.sendError(500, "Erro ao carregar histórico: " + e.getMessage());
        }
    }
}