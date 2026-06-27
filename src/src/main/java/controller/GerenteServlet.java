package controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.ResultSet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Gerente;

@WebServlet("/GerenteServlet")
public class GerenteServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {

        res.setContentType("text/html;charset=UTF-8");
        PrintWriter out = res.getWriter();
        String acao = req.getParameter("acao");
        Gerente g = new Gerente();

        out.println("<html><body>");

        try {

            if ("listar".equals(acao)) {

                ResultSet rs = g.listarTodos();

                out.println("<h2>Lista Geral de Gerentes</h2>");
                out.println("<table border='1'>");
                out.println("<tr><th>CPF</th><th>Nome</th><th>ID Setor</th><th>Salário</th></tr>");

                while (rs.next()) {
                    out.println("<tr>");
                    out.println("<td>" + rs.getString("cpf") + "</td>");
                    out.println("<td>" + rs.getString("nome") + "</td>");
                    out.println("<td>" + rs.getInt("id_setor") + "</td>");
                    out.println("<td>R$ " + rs.getDouble("salario") + "</td>");
                    out.println("</tr>");
                }

                rs.getStatement().getConnection().close();

            } else if ("consultar".equals(acao)) {

                String cpf = req.getParameter("cpf");
                ResultSet rs = g.consultarPorCpf(cpf);

                if (rs.next()) {
                    out.println("<h2>Gerente Encontrado</h2>");
                    out.println("CPF: " + rs.getString("cpf") + "<br>");
                    out.println("Nome: " + rs.getString("nome") + "<br>");
                    out.println("ID Setor: " + rs.getInt("id_setor") + "<br>");
                    out.println("Salário: R$ " + rs.getDouble("salario"));
                } else {
                    out.println("<h2>Gerente não encontrado</h2>");
                }

                rs.getStatement().getConnection().close();
            }

        } catch (Exception e) {
            out.println("Erro: " + e.getMessage());
        }

        out.println("<br><hr><a href='gerente.jsp'>Voltar</a></body></html>");
    }


    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {

        res.setContentType("text/html;charset=UTF-8");
        PrintWriter out = res.getWriter();
        String acao = req.getParameter("acao");
        Gerente g = new Gerente();

        out.println("<html><body>");

        try {

            if ("inserir".equals(acao)) {

                g.inserir(
                        req.getParameter("cpf"),
                        req.getParameter("nome"),
                        Double.parseDouble(req.getParameter("salario")),
                        Integer.parseInt(req.getParameter("idSetor"))
                );

                out.println("<h2>Gerente cadastrado com sucesso!</h2>");

            } else if ("alterar".equals(acao)) {

                g.alterar(
                        req.getParameter("cpf"),
                        req.getParameter("nome"),
                        Double.parseDouble(req.getParameter("salario")),
                        Integer.parseInt(req.getParameter("idSetor"))
                );

                out.println("<h2>Dados do Gerente atualizados!</h2>");

            } else if ("remover".equals(acao)) {

                g.remover(req.getParameter("cpf"));
                out.println("<h2>Gerente removido do sistema.</h2>");
            }

            out.println("<br><a href='gerente.jsp'>Voltar</a>");

        } catch (Exception e) {
            out.println("<h2>Erro:</h2> " + e.getMessage());
        }

        out.println("</body></html>");
    }
}