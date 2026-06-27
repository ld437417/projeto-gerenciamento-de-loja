package controller;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.ResultSet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Produto;

@SuppressWarnings("serial")
@WebServlet("/ProdutoServlet")
public class ProdutoServlet extends HttpServlet {

    @Override
    public void init() throws ServletException {
        System.out.println("[INIT]: Servlet de Produto inicializado.");
    }

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        System.out.println("[SERVICE]: Produto - Requisição " + req.getMethod());
        super.service(req, res);
    }

    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
    res.setContentType("text/html;charset=UTF-8");
    PrintWriter out = res.getWriter();
    String acao = req.getParameter("acao");
    Produto p = new Produto();

    out.println("<html><body>");
    try {
        // OPÇÃO 1: LISTAR TODOS OS PRODUTOS (EM TABELA)
        if ("listar".equals(acao)) {
            ResultSet rs = p.listarTodos();
            out.println("<h2>Lista Geral de Produtos</h2>");
            out.println("<table border='1' style='width:100%; border-collapse: collapse;'>");
            out.println("<tr style='background-color: #f2f2f2;'>");
            out.println("<th>ID</th><th>Nome</th><th>Categoria</th><th>Material</th><th>Cor Principal</th><th>Preço</th>");
            out.println("</tr>");

            while (rs.next()) {
                out.println("<tr>");
                out.println("<td>" + rs.getInt("id") + "</td>");
                out.println("<td>" + rs.getString("nome") + "</td>");
                out.println("<td>" + rs.getString("categoria") + "</td>");
                out.println("<td>" + rs.getString("material") + "</td>");
                out.println("<td>" + rs.getString("cor_principal") + "</td>");
                out.println("<td>R$ " + rs.getDouble("preco") + "</td>");
                out.println("</tr>");
            }
            out.println("</table>");
            rs.getStatement().getConnection().close();
        } 
        // OPÇÃO 2: CONSULTA INDIVIDUAL POR ID 
        else {
            int id = Integer.parseInt(req.getParameter("id"));
            ResultSet rs = p.consultarPorId(id);
            if (rs.next()) {
                out.println("<h2>Detalhes do Produto</h2>");
                out.println("<b>ID:</b> " + rs.getInt("id") + "<br>");
                out.println("<b>Nome:</b> " + rs.getString("nome") + "<br>");
                out.println("<b>Categoria:</b> " + rs.getString("categoria") + "<br>");
                out.println("<b>Material:</b> " + rs.getString("material") + "<br>");
                out.println("<b>Cor Principal:</b> " + rs.getString("cor_principal") + "<br>");
                out.println("<b>Preço:</b> R$ " + rs.getDouble("preco"));
            } else {
                out.println("<h2>Produto não encontrado</h2>");
            }
            rs.getStatement().getConnection().close();
        }
    } catch (Exception e) {
        out.println("<h2>Erro no sistema:</h2> " + e.getMessage());
    }
    out.println("<br><hr><a href='produto.html'>Voltar ao Cadastro</a>");
    out.println("</body></html>");
}
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
        res.setContentType("text/html;charset=UTF-8");
        PrintWriter out = res.getWriter();
        String acao = req.getParameter("acao");
        Produto p = new Produto();
        out.println("<html><body>");
        try {
            if ("inserir".equals(acao)) {
                p.inserir(req.getParameter("nome"), req.getParameter("categoria"), req.getParameter("material"),
                          req.getParameter("cor_principal"), Double.parseDouble(req.getParameter("preco")));
                out.println("<h2> Produto cadastrado com sucesso!</h2>");
            } else if ("alterar".equals(acao)) {
                p.alterar(Integer.parseInt(req.getParameter("id")), req.getParameter("nome"), req.getParameter("categoria"),
                          req.getParameter("material"), req.getParameter("cor_principal"), Double.parseDouble(req.getParameter("preco")));
                out.println("<h2> Produto atualizado com sucesso!</h2>");
            } else if ("remover".equals(acao)) {
                p.remover(Integer.parseInt(req.getParameter("id")));
                out.println("<h2> Produto removido com sucesso!</h2>");
            }
            out.println("<br><a href='produto.jsp'>Voltar ao Formulário</a>");
            out.println("<br><a href='menu.html'>Ir para o Menu</a>");
        } catch (Exception e) {
            out.println("<h2> Erro:</h2> " + e.getMessage());
        }
        out.println("</body></html>");
    }

    @Override
    public void destroy() {
        System.out.println("[DESTROY]: Servlet de Produto finalizado.");
    }
}