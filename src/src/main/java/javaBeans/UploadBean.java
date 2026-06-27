package javaBeans; // Certifique-se de que o nome da pasta é exatamente javaBeans

import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;


import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.Part;
import jakarta.servlet.ServletContext;

public class UploadBean {

    private String diretorio = "arquivos";
    private List<String> arquivosLista = new ArrayList<>();

    public UploadBean() {}

    public void setDiretorio(String d) {
        this.diretorio = d;
    }

    public String getDiretorio() {
        return diretorio;
    }

    public List<String> getArquivosLista() {
        return arquivosLista;
    }

    /**
     * Método atualizado para usar Jakarta Servlet 6.0 (Tomcat 11)
     * sem dependências externas.
     */
    public boolean doFilePost(HttpServletRequest request, ServletContext context) {
        
        // Verifica se a requisição é do tipo multipart
        String contentType = request.getContentType();
        if (contentType == null || !contentType.toLowerCase().startsWith("multipart/")) {
            return false;
        }

        String path = context.getRealPath(diretorio);
        File uploadDir = new File(path);
        
        // Cria o diretório caso não exista
        if (!uploadDir.exists()) {
            uploadDir.mkdir();
        }

        try {
            // Obtém todas as partes da requisição (arquivos e campos)
            Collection<Part> parts = request.getParts();
            arquivosLista.clear();

            for (Part part : parts) {
                String fileName = part.getSubmittedFileName();
                
                // Se houver um nome de arquivo, é um campo de upload
                if (fileName != null && !fileName.isEmpty()) {
                    // Limpa o nome do arquivo para evitar caminhos maliciosos
                    String pureFileName = new File(fileName).getName();
                    String fullPath = path + File.separator + pureFileName;
                    
                    part.write(fullPath);
                    arquivosLista.add(pureFileName);
                }
            }

            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}