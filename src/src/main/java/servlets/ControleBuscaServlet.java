package servlets;

import java.io.IOException;


import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/ControleBuscaServlet")
public class ControleBuscaServlet extends HttpServlet {
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String cpfStr = request.getParameter("cpf");
        
        try {
            int cpf = Integer.parseInt(cpfStr);
            // Simulação de busca no banco de dados
            if (cpf > 0) {
                // Encaminha o fluxo para página de sucesso 
                request.setAttribute("resultado", "Busca realizada com sucesso para o CPF: " + cpf);
                RequestDispatcher rd = request.getRequestDispatcher("sucesso.jsp");
                rd.forward(request, response);
            } else {
                throw new Exception("CPF Inválido");
            }
        } catch (Exception e) {
            // Encaminha o fluxo para página de erro [cite: 606]
            request.setAttribute("msgErro", "Erro ao processar busca: " + e.getMessage());
            RequestDispatcher rd = request.getRequestDispatcher("erro.jsp");
            rd.forward(request, response);
        }
    }
}