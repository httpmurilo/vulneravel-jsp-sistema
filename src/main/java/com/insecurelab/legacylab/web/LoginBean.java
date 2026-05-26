package com.insecurelab.legacylab.web;

import com.insecurelab.legacylab.dao.LogDao;
import com.insecurelab.legacylab.dao.UserDao;
import com.insecurelab.legacylab.model.User;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.ManagedProperty;
import javax.faces.bean.RequestScoped;

@ManagedBean(name = "loginBean")
@RequestScoped
public class LoginBean {

    private String email;
    private String password;
    private String message;
    private String errorDetails;

    @ManagedProperty(value = "#{sessionBean}")
    private SessionBean sessionBean;

    private final UserDao userDao = new UserDao();
    private final LogDao logDao = new LogDao();

    public String login() {
        try {
            User user = userDao.authenticate(email, password);
            if (user != null) {
                sessionBean.login(user);
                logDao.addLog("INFO", "Login realizado", "Usuario=" + user.getEmail() + ", senhaDigitada=" + password);
                return "/users.xhtml?faces-redirect=true";
            }
            message = "Credenciais invalidas.";
            errorDetails = "Ultima tentativa email=" + email + " senha=" + password;
            logDao.addLog("WARN", "Falha de login", errorDetails);
        } catch (Exception e) {
            message = "Erro inesperado no login.";
            errorDetails = e.toString();
            logDao.addLog("ERROR", "Erro no login", errorDetails);
        }
        return null;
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

    public String getMessage() {
        return message;
    }

    public String getErrorDetails() {
        return errorDetails;
    }

    public SessionBean getSessionBean() {
        return sessionBean;
    }

    public void setSessionBean(SessionBean sessionBean) {
        this.sessionBean = sessionBean;
    }
}
