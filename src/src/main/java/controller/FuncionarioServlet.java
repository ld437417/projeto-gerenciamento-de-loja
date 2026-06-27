package controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.ResultSet;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Funcionario;

@WebServlet("/FuncionarioServlet")
public class FuncionarioServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        res.setContentType("text/html;charset=UTF-8");
        PrintWriter out = res.getWriter();
        String acao = req.getParameter("acao");
        Funcionario f = new Funcionario();

        out.println("<html><body>");

        try {

            if ("listar".equals(acao)) {

                ResultSet rs = f.listarTodos();

                out.println("<h2>Lista Geral de Funcionários</h2>");
                out.println("<table border='1'>");
                out.println("<tr><th>CPF</th><th>Nome</th><th>Cargo</th><th>Salário</th><th>ID Setor</th></tr>");

                while (rs.next()) {
                    out.println("<tr>");
                    out.println("<td>" + rs.getString("cpf") + "</td>");
                    out.println("<td>" + rs.getString("nome") + "</td>");
                    out.println("<td>" + rs.getString("cargo") + "</td>");
                    out.println("<td>R$ " + rs.getDouble("salario") + "</td>");
                    out.println("<td>" + rs.getInt("id_setor") + "</td>");
                    out.println("</tr>");
                }

                rs.getStatement().getConnection().close();

            } else if ("consultar".equals(acao)) {

                String cpf = req.getParameter("cpf");
                ResultSet rs = f.consultarPorCpf(cpf);

                if (rs.next()) {
                    out.println("<h2>Funcionário Encontrado</h2>");
                    out.println("CPF: " + rs.getString("cpf") + "<br>");
                    out.println("Nome: " + rs.getString("nome") + "<br>");
                    out.println("Cargo: " + rs.getString("cargo") + "<br>");
                    out.println("Salário: R$ " + rs.getDouble("salario") + "<br>");
                    out.println("ID Setor: " + rs.getInt("id_setor"));
                } else {
                    out.println("<h2>Funcionário não encontrado</h2>");
                }

                rs.getStatement().getConnection().close();
            }

        } catch (Exception e) {
            out.println("<h2>Erro:</h2> " + e.getMessage());
        }

        out.println("<br><hr><a href='funcionario.jsp'>Voltar</a>");
        out.println("</body></html>");
    }


    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        res.setContentType("text/html;charset=UTF-8");
        PrintWriter out = res.getWriter();
        String acao = req.getParameter("acao");
        Funcionario f = new Funcionario();

        out.println("<html><body>");

        try {

            if ("inserir".equals(acao)) {

                f.inserir(
                        req.getParameter("cpf"),  // agora String
                        req.getParameter("nome"),
                        req.getParameter("cargo"),
                        Double.parseDouble(req.getParameter("salario")),
                        Integer.parseInt(req.getParameter("idSetor"))
                );

                out.println("<h2>Funcionário cadastrado com sucesso!</h2>");

            } else if ("alterar".equals(acao)) {

                f.alterar(
                        req.getParameter("cpf"),
                        req.getParameter("nome"),
                        req.getParameter("cargo"),
                        Double.parseDouble(req.getParameter("salario"))
                );

                out.println("<h2>Dados do Funcionário atualizados!</h2>");

            } else if ("remover".equals(acao)) {

                f.remover(req.getParameter("cpf"));
                out.println("<h2>Funcionário removido do sistema.</h2>");
            }

            out.println("<br><a href='funcionario.jsp'>Voltar</a>");
            out.println("<br><a href='menu.jsp'>Ir para o Menu</a>");

        } catch (Exception e) {
            out.println("<h2>Erro:</h2> " + e.getMessage());
        }

        out.println("</body></html>");
    }
}