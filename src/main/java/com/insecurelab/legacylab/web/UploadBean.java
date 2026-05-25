package com.insecurelab.legacylab.web;

import com.insecurelab.legacylab.dao.LogDao;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.ManagedProperty;
import javax.faces.bean.RequestScoped;
import javax.servlet.http.Part;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

@ManagedBean(name = "uploadBean")
@RequestScoped
public class UploadBean {

    private Part file;
    private String uploadMessage;
    private String uploadedPath;

    @ManagedProperty(value = "#{sessionBean}")
    private SessionBean sessionBean;

    private final LogDao logDao = new LogDao();

    public void upload() {
        if (file == null) {
            uploadMessage = "Nenhum arquivo selecionado.";
            return;
        }

        String fileName = extractFileName(file);
        File uploadDir = new File("src/main/webapp/uploads");
        if (!uploadDir.exists()) {
            uploadDir.mkdirs();
        }

        File targetFile = new File(uploadDir, fileName);

        try (InputStream input = file.getInputStream()) {
            Files.copy(input, targetFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
            uploadedPath = targetFile.getAbsolutePath();
            uploadMessage = "Arquivo salvo em: " + uploadedPath;
            logDao.addLog("INFO", "Upload efetuado", "usuario=" + sessionBean.getDisplayName() + ", arquivo=" + fileName);
        } catch (IOException e) {
            uploadMessage = "Falha no upload: " + e.toString();
            logDao.addLog("ERROR", "Falha em upload", e.toString());
        }
    }

    private String extractFileName(Part part) {
        String contentDisposition = part.getHeader("content-disposition");
        if (contentDisposition == null) {
            return "arquivo_desconhecido.bin";
        }
        for (String value : contentDisposition.split(";")) {
            String trimmed = value.trim();
            if (trimmed.startsWith("filename")) {
                return trimmed.substring(trimmed.indexOf('=') + 1).trim().replace("\"", "");
            }
        }
        return "arquivo_desconhecido.bin";
    }

    public Part getFile() {
        return file;
    }

    public void setFile(Part file) {
        this.file = file;
    }

    public String getUploadMessage() {
        return uploadMessage;
    }

    public String getUploadedPath() {
        return uploadedPath;
    }

    public SessionBean getSessionBean() {
        return sessionBean;
    }

    public void setSessionBean(SessionBean sessionBean) {
        this.sessionBean = sessionBean;
    }
}
