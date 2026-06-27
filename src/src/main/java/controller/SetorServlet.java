package controller;
import java.io.IOException;

import model.Setor; 
import java.io.PrintWriter;
import java.sql.ResultSet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Setor;
@SuppressWarnings("serial")
@WebServlet("/SetorServlet")
public class SetorServlet extends HttpServlet {

    @Override
    public void init() throws ServletException {
        System.out.println("[INIT]: Servlet de Setor inicializado.");
    }

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        System.out.println("[SERVICE]: Setor - Requisição " + req.getMethod());
        super.service(req, res);
    }

    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        res.setContentType("text/html;charset=UTF-8");
        PrintWriter out = res.getWriter();
        String acao = req.getParameter("acao");
        Setor s = new Setor();

        out.println("<html><body>");
        try {
            if ("listar".equals(acao)) {
                ResultSet rs = s.listarTodos();
                out.println("<h2>Lista Geral de Setores</h2>");
                out.println("<table border='1' style='width:100%; border-collapse: collapse;'>");
                out.println("<tr style='background-color: #f2f2f2;'><th>ID</th><th>Nome</th><th>Descrição</th></tr>");
                
                while (rs.next()) {
                    out.println("<tr>");
                    out.println("<td>" + rs.getInt("id") + "</td>");
                    out.println("<td>" + rs.getString("setor_responsavel") + "</td>");
                    out.println("<td>" + rs.getString("descricao") + "</td>");
                    out.println("</tr>");
                }
                out.println("</table>");
                rs.getStatement().getConnection().close();
            } else {
                int id = Integer.parseInt(req.getParameter("id"));
                ResultSet rs = s.consultarPorId(id);
                if (rs.next()) {
                    out.println("<h2>Setor Encontrado</h2>");
                    out.println("ID: " + rs.getInt("id") + "<br>");
                    out.println("Nome: " + rs.getString("setor_responsavel") + "<br>");
                    out.println("Descrição: " + rs.getString("descricao"));
                } else {
                    out.println("<h2>Setor não encontrado</h2>");
                }
                rs.getStatement().getConnection().close();
            }
        } catch (Exception e) { out.println("Erro: " + e.getMessage()); }
        out.println("<br><hr><a href='setor.html'>Voltar</a></body></html>");
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        res.setContentType("text/html;charset=UTF-8");
        PrintWriter out = res.getWriter();
        String acao = req.getParameter("acao");
        Setor s = new Setor();

        out.println("<html><body>");
        try {
            if ("inserir".equals(acao)) {
                s.inserir(req.getParameter("nome"), req.getParameter("descricao"));
                out.println("<h2 style='color:green;'>Setor cadastrado com sucesso!</h2>");

            } else if ("alterar".equals(acao)) {
                int id = Integer.parseInt(req.getParameter("id"));
                s.alterar(id, req.getParameter("nome"), req.getParameter("descricao"));
                out.println("<h2 style='color:green;'>Setor alterado com sucesso!</h2>");

            } else if ("remover".equals(acao)) {
                int id = Integer.parseInt(req.getParameter("id"));

                // Lógica de Bloqueio: consulta se o ID do setor existe nas tabelas estrangeiras
                if (s.possuiVinculos(id)) {
                	// 1. Define a mensagem de erro que o JSP vai exibir
                    req.setAttribute("msgErro", "O Setor possui funcionários ou gerentes vinculados e não pode ser removido.");
                    
                    // 2. Encaminha a requisição para a página de erro (Controle de Fluxo)
                    req.getRequestDispatcher("/erro.jsp").forward(req, res);
                } else {
                    s.remover(id);
                    // Após remover com sucesso, você pode usar o seu out.println ou redirecionar
                    out.println("<h2 style='color:green;'>Setor removido com sucesso!</h2>");
                }
            }
                
            
            // Links de navegação padrão
            out.println("<br><hr>");
            out.println("<a href='SetorServlet?acao=listar'>Ver Lista de Setores</a><br>");
            out.println("<a href='setor.jsp>Voltar ao Formulário</a><br>");
            out.println("<a href='menu.jsp'>Ir para o Menu principal</a>");

        } catch (Exception e) {
            out.println("<h2 style='color:red;'>Erro inesperado:</h2>");
            out.println("<p>" + e.getMessage() + "</p>");
        }
        out.println("</body></html>");
    }

    @Override
    public void destroy() {
        System.out.println("[DESTROY]: Servlet de Setor finalizado.");
    }
}