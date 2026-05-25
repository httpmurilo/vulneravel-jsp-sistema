package com.insecurelab.legacylab.web;

import com.insecurelab.legacylab.model.User;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.context.FacesContext;
import javax.servlet.http.HttpServletRequest;
import java.io.Serializable;

@ManagedBean(name = "sessionBean")
@SessionScoped
public class SessionBean implements Serializable {

    private User currentUser;
    private String sessionId;

    public void login(User user) {
        this.currentUser = user;
        HttpServletRequest request = (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest();
        this.sessionId = request.getSession().getId();
        FacesContext.getCurrentInstance().getExternalContext().getSessionMap().put("authUser", user);
    }

    public String logout() {
        FacesContext.getCurrentInstance().getExternalContext().getSessionMap().clear();
        this.currentUser = null;
        this.sessionId = null;
        return "/login.xhtml?faces-redirect=true";
    }

    public boolean isLoggedIn() {
        return currentUser != null;
    }

    public boolean isAdmin() {
        return currentUser != null && "ADMIN".equalsIgnoreCase(currentUser.getRole());
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public void setCurrentUser(User currentUser) {
        this.currentUser = currentUser;
    }

    public String getSessionId() {
        return sessionId;
    }

    public String getDisplayName() {
        if (currentUser == null) {
            return "anon";
        }
        return currentUser.getName();
    }
}
