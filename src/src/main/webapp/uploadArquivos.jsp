<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ page import="java.util.List" %>
<%-- IMPORTANTE: Adicione estes imports para o Tomcat 11 --%>
<%@ page import="jakarta.servlet.http.HttpServletRequest" %>
<%@ page import="jakarta.servlet.ServletContext" %>

<%-- Action para instanciar o Bean e Diretiva para importar a Lista --%>
<jsp:useBean id="upl" scope="page" class="javaBeans.UploadBean" />
<jsp:setProperty name="upl" property="diretorio" value="arquivos" />

<!DOCTYPE html>
<html>
<head>
    <meta charset="ISO-8859-1">
    <title>Upload de Arquivos</title>
</head>
<body>
    <%-- Action para incluir o cabeçalho reutilizável --%>
    <jsp:include page="header.jsp" />

    <div style="padding: 20px;">
        <h2>Envio de Documentos</h2>
        <p>Selecione dois arquivos para realizar o upload no sistema:</p>
        
        <form method="post" action="uploadArquivos.jsp" enctype="multipart/form-data">
            Arquivo 1: <input type="file" name="file1" /><br><br>
            Arquivo 2: <input type="file" name="file2" /><br><br>
            <button type="submit">Enviar Arquivos</button>
        </form>

        <%
            // Agora o objeto implícito request será reconhecido como jakarta
            if ("POST".equalsIgnoreCase(request.getMethod())) {
                // Chama o método do Bean que corrigimos anteriormente
                if (upl.doFilePost(request, application)) {
                    out.println("<h3 style='color: green;'>Upload realizado com sucesso!</h3>");
                    out.println("<p>Clique nos nomes para baixar:</p><ul>");
                    List<String> arquivos = upl.getArquivosLista();
                    for (String nome : arquivos) {
                        out.println("<li><a href='arquivos/" + nome + "' download>" + nome + "</a></li>");
                    }
                    out.println("</ul>");
                }
            }
        %>
    </div>

    <%-- Action para incluir o rodapé reutilizável --%>
    <jsp:include page="footer.jsp" />
</body>
</html>