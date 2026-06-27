<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="model.Venda" %>
<html>
<head>
    <title>Relatório de Vendas</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; color: #333; }
        .form-box { background: #f9f9f9; padding: 20px; border-radius: 8px; border: 1px solid #ddd; margin-bottom: 20px; }
        table { width: 100%; border-collapse: collapse; }
        th, td { border: 1px solid #ccc; padding: 12px; text-align: left; }
        th { background: #333; color: #fff; }
        tr:nth-child(even) { background: #f2f2f2; }
        .btn { padding: 10px 20px; background: #007bff; color: white; border: none; border-radius: 4px; cursor: pointer; }
    </style>
</head>
<body>

<div class="form-box">
    <h2>Nova Venda</h2>
    <form action="VendaServlet" method="POST">
        <input type="number" name="id_produto" placeholder="ID do Produto" required>
        <input type="text" name="cpf_funcionario" placeholder="CPF do Funcionário" required>
        <input type="number" name="quantidade" placeholder="Qtd" required min="1">
        <button type="submit" class="btn">Registrar Venda</button>
    </form>
</div>

<h2>Histórico de Vendas</h2>
<table>
    <thead>
        <tr>
            <th>ID</th>
            <th>Produto</th>
            <th>Funcionário</th>
            <th>Qtd</th>
            <th>Total</th>
            <th>Data</th>
        </tr>
    </thead>
    <tbody>
        <%
            List<Venda> lista = (List<Venda>) request.getAttribute("historico");
            if (lista != null && !lista.isEmpty()) {
                for (Venda venda : lista) {
        %>
            <tr>
                <td><%= venda.getId() %></td>
                <td><%= venda.getProduto() %></td>
                <td><%= venda.getFuncionario() %></td>
                <td><%= venda.getQuantidade() %></td>
                <td>R$ <%= String.format("%.2f", venda.getValorTotal()) %></td>
                <td><%= venda.getDataVenda() %></td>
            </tr>
        <%
                }
            } else {
        %>
            <tr><td colspan="6" style="text-align: center;">Nenhuma venda registrada.</td></tr>
        <% } %>
    </tbody>
</table>

</body>
</html>