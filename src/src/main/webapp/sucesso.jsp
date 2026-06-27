<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<html>
<body>
    <jsp:include page="header.jsp" />
    <h2 style="color: blue;">Sucesso!</h2>
    <p><%= request.getAttribute("resultado") %></p> <%-- [cite: 399] --%>
    <jsp:include page="footer.jsp" />
</body>
</html>