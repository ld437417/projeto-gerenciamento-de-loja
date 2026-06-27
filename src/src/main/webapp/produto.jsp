<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<%-- Inclusão do cabeçalho reutilizável com menu e CSS --%>
<jsp:include page="header.jsp" />

<h1>Gerenciamento de Produtos</h1>

<section>
    <h2>Cadastrar Produto</h2>
    <form action="ProdutoServlet" method="post">
        <input type="hidden" name="acao" value="inserir">

        Nome: <input type="text" name="nome" required><br><br>
        Categoria: <input type="text" name="categoria" required><br><br>
        Material: <input type="text" name="material" required><br><br>
        Cor Principal: <input type="text" name="cor_principal" required><br><br>
        Preço: <input type="number" step="0.01" name="preco" required><br><br>

        <button type="submit">Cadastrar</button>
    </form>
</section>

<hr>

<section>
    <h2>Consultar Produto</h2>
    <form action="ProdutoServlet" method="get">
        <input type="hidden" name="acao" value="consultar">

        ID: <input type="number" name="id" required>
        <button type="submit">Consultar</button>
    </form>
</section>

<hr>

<section>
    <h2>Listagem Geral</h2>
    <form action="ProdutoServlet" method="get">
        <input type="hidden" name="acao" value="listar">
        <button type="submit">Listar Todos os Produtos</button>
    </form>
</section>

<hr>

<section>
    <h2>Alterar Produto</h2>
    <form action="ProdutoServlet" method="post">
        <input type="hidden" name="acao" value="alterar">

        ID: <input type="number" name="id" required><br><br>
        Nome: <input type="text" name="nome" required><br><br>
        Categoria: <input type="text" name="categoria" required><br><br>
        Material: <input type="text" name="material" required><br><br>
        Cor Principal: <input type="text" name="cor_principal" required><br><br>
        Preço: <input type="number" step="0.01" name="preco" required><br><br>

        <button type="submit">Alterar</button>
    </form>
</section>

<hr>

<section>
    <h2>Remover Produto</h2>
    <form action="ProdutoServlet" method="post">
        <input type="hidden" name="acao" value="remover">

        ID: <input type="number" name="id" required>
        <button type="submit">Remover</button>
    </form>
</section>

<%-- Inclusão do rodapé reutilizável com informações de copyright --%>
<jsp:include page="footer.jsp" />