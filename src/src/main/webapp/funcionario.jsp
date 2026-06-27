<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.sql.ResultSet" %>
<%@ page import="model.Setor" %>

<%-- 1. Inclui o cabeçalho reutilizável --%>
<jsp:include page="header.jsp" />

<h1>Gerenciamento de Funcionários</h1>

<section>
    <h2>Cadastrar Funcionário</h2>
    <form action="FuncionarioServlet" method="post">
        <input type="hidden" name="acao" value="inserir">
        
        CPF: <input type="number" name="cpf" required><br><br>
        Nome: <input type="text" name="nome" required><br><br>
        Cargo: <input type="text" name="cargo" required><br><br>
        Salário: <input type="number" step="0.01" name="salario" required><br><br>
        
        <%-- 2. Formulário Dinâmico: Select preenchido pelo banco de dados --%>
        Setor Responsável: 
        <select name="idSetor" required>
            <option value="">-- Selecione o Setor --</option>
            <%
            try {
                                Setor s = new Setor();
                                ResultSet rs = s.listarTodos();
                                while(rs.next()) {
                                    // O valor enviado é o ID (Chave Estrangeira), o texto exibido é o Nome
                                    out.println("<option value='" + rs.getInt("id") + "'>" + rs.getString("setor_responsavel") + "</option>");
                                }
                                rs.getStatement().getConnection().close();
                            } catch (Exception e) {
                                out.println("<option value=''>Erro ao carregar setores</option>");
                            }
            %>
        </select><br><br>

        <button type="submit">Cadastrar</button>
    </form>
</section>

<hr>

<section>
    <h2>Consultar</h2>
    <form action="FuncionarioServlet" method="get">
        <input type="hidden" name="acao" value="consultar">
        CPF: <input type="number" name="cpf" required>
        <button type="submit">Consultar</button>
    </form>
</section>

<hr>

<section>
    <h2>Listagem Geral</h2>
    <form action="FuncionarioServlet" method="get">
        <input type="hidden" name="acao" value="listar">
        <button type="submit">Listar Todos os Funcionários</button>
    </form>
</section>

<hr>

<section>
    <h2>Alterar Dados</h2>
    <form action="FuncionarioServlet" method="post">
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
    <h2>Remover Funcionário</h2>
    <form action="FuncionarioServlet" method="post">
        <input type="hidden" name="acao" value="remover">
        CPF: <input type="number" name="cpf" required>
        <button type="submit">Remover</button>
    </form>
</section>

<%-- 3. Inclui o rodapé reutilizável --%>
<jsp:include page="footer.jsp" />