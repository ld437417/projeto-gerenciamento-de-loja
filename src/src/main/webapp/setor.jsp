<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%-- Inclusão do cabeçalho reutilizável com menu e CSS --%>
<jsp:include page="header.jsp" />

<h1>Gerenciamento de Setores</h1>

<section>
    <h3>Cadastrar setor</h3>
    <form action="SetorServlet" method="post">
        <input type="hidden" name="acao" value="inserir">
        Nome: <input name="nome" required><br><br>
        Descrição: <input name="descricao" required><br><br>
        <button type="submit">Cadastrar</button>
    </form>
</section>

<hr>

<section>
    <h3>Alterar setor</h3>
    <form action="SetorServlet" method="post">
        <input type="hidden" name="acao" value="alterar">
        ID: <input name="id" required><br><br>
        Nome: <input name="nome" required><br><br>
        Descrição: <input name="descricao" required><br><br>
        <button type="submit">Alterar</button>
    </form>
</section>

<hr>

<section>
    <h3>Remover setor</h3>
    <form action="SetorServlet" method="post">
        <input type="hidden" name="acao" value="remover">
        ID: <input name="id" required><br><br>
        <button type="submit">Remover</button>
    </form>
</section>

<hr>

<section>
    <h3>Consultar setor por ID</h3>
    <form action="SetorServlet" method="get">
        <input type="hidden" name="acao" value="consultar">
        ID: <input name="id" required>
        <button type="submit">Consultar</button>
    </form>
</section>

<hr>

<section>
    <h3>Listagem Geral</h3>
    <form action="SetorServlet" method="get">
        <input type="hidden" name="acao" value="listar">
        <button type="submit">Listar Todos os Setores</button>
    </form>
</section>

<%-- Inclusão do rodapé reutilizável --%>
<jsp:include page="footer.jsp" />