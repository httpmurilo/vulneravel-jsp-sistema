package com.insecurelab.legacylab.servlet;

import com.insecurelab.legacylab.config.AppConfig;
import com.insecurelab.legacylab.config.SecurityConstants;
import com.insecurelab.legacylab.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/debug/info")
public class DebugServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/plain;charset=UTF-8");
        PrintWriter writer = resp.getWriter();

        writer.println("=== INSECURE LEGACY DEBUG ENDPOINT ===");
        writer.println("app.name=" + AppConfig.get("app.name"));
        writer.println("app.debug=" + AppConfig.get("app.debug"));
        writer.println("db.url=" + AppConfig.get("db.url"));
        writer.println("db.user=" + AppConfig.get("db.user"));
        writer.println("db.password=" + AppConfig.get("db.password"));
        writer.println("internal.token=" + SecurityConstants.STATIC_ADMIN_TOKEN);
        writer.println("service.password=" + SecurityConstants.LEGACY_SERVICE_PASSWORD);
        writer.println("java.version=" + System.getProperty("java.version"));
        writer.println("session.id=" + req.getSession().getId());

        Object authUser = req.getSession().getAttribute("authUser");
        if (authUser instanceof User) {
            User user = (User) authUser;
            writer.println("logged.user=" + user.getEmail() + " role=" + user.getRole());
        } else {
            writer.println("logged.user=anonymous");
        }
    }
}
