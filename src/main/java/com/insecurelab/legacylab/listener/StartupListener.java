package com.insecurelab.legacylab.listener;

import com.insecurelab.legacylab.db.Database;
import org.apache.log4j.Logger;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;
import java.io.File;

@WebListener
public class StartupListener implements ServletContextListener {

    private static final Logger LOGGER = Logger.getLogger(StartupListener.class);

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        Database.initialize();
        File uploadDir = new File("src/main/webapp/uploads");
        if (!uploadDir.exists()) {
            uploadDir.mkdirs();
        }
        LOGGER.info("Insecure JSF Legacy Lab started.");
    }
}
