<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.sql.ResultSet" %>
<%@ page import="model.Setor" %>

<%-- Inclusão do cabeçalho reutilizável --%>
<jsp:include page="header.jsp" />

<h1>Gerente</h1>

<section>
    <h2>Cadastrar</h2>
    <form action="GerenteServlet" method="post">
        <input type="hidden" name="acao" value="inserir">
        CPF: <input type="number" name="cpf" required><br><br>
        Nome: <input type="text" name="nome" required><br><br>
        
        <%-- Formulário Dinâmico: Select preenchido pelo banco --%>
        Setor: 
        <select name="idSetor" required>
            <option value="">-- Selecione o Setor --</option>
            <%
            try {
                                Setor s = new Setor();
                                ResultSet rs = s.listarTodos();
                                while(rs.next()) {
                                    out.println("<option value='" + rs.getInt("id") + "'>" + rs.getString("setor_responsavel") + "</option>");
                                }
                                rs.getStatement().getConnection().close();
                            } catch (Exception e) {
                                out.println("<option value=''>Erro ao carregar setores</option>");
                            }
            %>
        </select><br><br>

        Salário: <input type="number" step="0.01" name="salario" required><br><br>
        <button type="submit">Cadastrar</button>
    </form>
</section>

<hr>

<section>
    <h2>Consultar</h2>
    <form action="GerenteServlet" method="get">
        <input type="hidden" name="acao" value="consultar">
        CPF: <input type="number" name="cpf" required>
        <button type="submit">Consultar</button>
    </form>
</section>

<hr>

<section>
    <h2>Listagem Geral</h2>
    <form action="GerenteServlet" method="get">
        <input type="hidden" name="acao" value="listar">
        <button type="submit">Listar Todos os Gerentes</button>
    </form>
</section>

<hr>

<section>
    <h2>Alterar</h2>
    <form action="GerenteServlet" method="post">
        <input type="hidden" name="acao" value="alterar">
        CPF: <input type="number" name="cpf" required><br><br>
        Nome: <input type="text" name="nome" required><br><br>
        
        Setor: 
        <select name="idSetor" required>
            <option value="">-- Selecione o Setor --</option>
            <%
            try {
                                model.Setor sAlt = new model.Setor();
                                ResultSet rsAlt = sAlt.listarTodos();
                                while(rsAlt.next()) {
                                    out.println("<option value='" + rsAlt.getInt("id") + "'>" + rsAlt.getString("setor_responsavel") + "</option>");
                                }
                                rsAlt.getStatement().getConnection().close();
                            } catch (Exception e) {
                                out.println("<option>Erro ao carregar</option>");
                            }
            %>
        </select><br><br>

        Salário: <input type="number" step="0.01" name="salario" required><br><br>
        <button type="submit">Alterar</button>
    </form>
</section>

<hr>

<section>
    <h2>Remover</h2>
    <form action="GerenteServlet" method="post">
        <input type="hidden" name="acao" value="remover">
        CPF: <input type="number" name="cpf" required>
        <button type="submit">Remover</button>
    </form>
</section>

<%-- Inclusão do rodapé reutilizável --%>
<jsp:include page="footer.jsp" />