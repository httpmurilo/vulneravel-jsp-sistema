package com.insecurelab.legacylab.web;

import com.insecurelab.legacylab.dao.LogDao;
import com.insecurelab.legacylab.dao.UserDao;
import com.insecurelab.legacylab.model.User;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.RequestScoped;

@ManagedBean(name = "registerBean")
@RequestScoped
public class RegisterBean {

    private final UserDao userDao = new UserDao();
    private final LogDao logDao = new LogDao();

    private String name;
    private String email;
    private String password;
    private String role = "USER";
    private String notes;
    private String message;
    private String errorDetails;

    public String register() {
        try {
            User user = new User();
            user.setName(name);
            user.setEmail(email);
            user.setPassword(password);
            user.setRole(role);
            user.setNotes(notes);
            userDao.create(user);
            logDao.addLog("INFO", "Novo usuario cadastrado", "email=" + email + " senha=" + password);
            message = "Usuario cadastrado com sucesso.";
            return "/login.xhtml?faces-redirect=true";
        } catch (Exception e) {
            message = "Falha ao cadastrar usuario.";
            errorDetails = e.toString();
            logDao.addLog("ERROR", "Erro de cadastro", errorDetails);
            return null;
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getMessage() {
        return message;
    }

    public String getErrorDetails() {
        return errorDetails;
    }
}
