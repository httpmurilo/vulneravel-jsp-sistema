package com.insecurelab.legacylab.web;

import com.insecurelab.legacylab.config.AppConfig;
import com.insecurelab.legacylab.config.SecurityConstants;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.ManagedProperty;
import javax.faces.bean.RequestScoped;

@ManagedBean(name = "adminBean")
@RequestScoped
public class AdminBean {

    @ManagedProperty(value = "#{sessionBean}")
    private SessionBean sessionBean;

    public String getEnvironmentBanner() {
        return AppConfig.get("app.banner", "LABORATORIO INSEGURO");
    }

    public String getExposedToken() {
        return SecurityConstants.STATIC_ADMIN_TOKEN;
    }

    public String getCurrentUserRole() {
        if (sessionBean == null || sessionBean.getCurrentUser() == null) {
            return "ANONYMOUS";
        }
        return sessionBean.getCurrentUser().getRole();
    }

    // Intentional weak auth: admin privileges are inferred from UI only.
    public boolean isAdminModeVisible() {
        return sessionBean != null && sessionBean.isAdmin();
    }

    public SessionBean getSessionBean() {
        return sessionBean;
    }

    public void setSessionBean(SessionBean sessionBean) {
        this.sessionBean = sessionBean;
    }
}
