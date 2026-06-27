<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isErrorPage="true"%> <%-- [cite: 816] --%>
<html>
<body>
    <jsp:include page="header.jsp" />
    <h2 style="color: red;">Ocorreu um Erro</h2>
    <p>Mensagem: <%= request.getAttribute("msgErro") %></p>
    <jsp:include page="footer.jsp" />
</body>
</html>