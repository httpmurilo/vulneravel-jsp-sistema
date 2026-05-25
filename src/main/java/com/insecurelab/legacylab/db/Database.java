package com.insecurelab.legacylab.db;

import com.insecurelab.legacylab.config.AppConfig;
import org.apache.log4j.Logger;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public final class Database {

    private static final Logger LOGGER = Logger.getLogger(Database.class);
    private static final String URL = AppConfig.get("db.url", "jdbc:h2:mem:legacylab;DB_CLOSE_DELAY=-1");
    private static final String USER = AppConfig.get("db.user", "sa");
    private static final String PASSWORD = AppConfig.get("db.password", "");

    static {
        try {
            Class.forName("org.h2.Driver");
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException("Cannot load H2 driver", e);
        }
    }

    private Database() {
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void initialize() {
        try (Connection connection = getConnection(); Statement statement = connection.createStatement()) {
            statement.execute("CREATE TABLE IF NOT EXISTS users ("
                    + "id IDENTITY PRIMARY KEY,"
                    + "name VARCHAR(180),"
                    + "email VARCHAR(180),"
                    + "password VARCHAR(180),"
                    + "role VARCHAR(40),"
                    + "notes CLOB,"
                    + "created_at TIMESTAMP)");

            statement.execute("CREATE TABLE IF NOT EXISTS system_config ("
                    + "id IDENTITY PRIMARY KEY,"
                    + "config_key VARCHAR(120),"
                    + "config_value CLOB)");

            statement.execute("CREATE TABLE IF NOT EXISTS app_logs ("
                    + "id IDENTITY PRIMARY KEY,"
                    + "level VARCHAR(20),"
                    + "message VARCHAR(255),"
                    + "details CLOB,"
                    + "created_at TIMESTAMP)");

            ResultSet countResult = statement.executeQuery("SELECT COUNT(*) AS total FROM users");
            if (countResult.next() && countResult.getInt("total") == 0) {
                statement.execute("INSERT INTO users(name,email,password,role,notes,created_at) VALUES "
                        + "('Legacy Admin','admin@lab.local','admin123','ADMIN','<b>Administrador legado</b>',CURRENT_TIMESTAMP())");
                statement.execute("INSERT INTO users(name,email,password,role,notes,created_at) VALUES "
                        + "('Usuario Basico','user@lab.local','user123','USER','Conta comum para testes',CURRENT_TIMESTAMP())");
                statement.execute("INSERT INTO users(name,email,password,role,notes,created_at) VALUES "
                        + "('Maria Souza','maria@corp.local','maria123','USER','Cliente com observacao em HTML: <i>premium</i>',CURRENT_TIMESTAMP())");
                statement.execute("INSERT INTO users(name,email,password,role,notes,created_at) VALUES "
                        + "('Joao Almeida','joao@corp.local','joao123','USER','<script>console.log(\"legacy-note\")</script>',CURRENT_TIMESTAMP())");
            }

            ResultSet configCount = statement.executeQuery("SELECT COUNT(*) AS total FROM system_config");
            if (configCount.next() && configCount.getInt("total") == 0) {
                statement.execute("INSERT INTO system_config(config_key, config_value) VALUES ('feature.registration','true')");
                statement.execute("INSERT INTO system_config(config_key, config_value) VALUES ('mail.password','MailPassword!2026')");
                statement.execute("INSERT INTO system_config(config_key, config_value) VALUES ('internal.api.key','int_key_legacy_2026')");
            }

            ResultSet logsCount = statement.executeQuery("SELECT COUNT(*) AS total FROM app_logs");
            if (logsCount.next() && logsCount.getInt("total") == 0) {
                statement.execute("INSERT INTO app_logs(level,message,details,created_at) VALUES "
                        + "('INFO','Aplicacao inicializada','Ambiente local de laboratorio inseguro',CURRENT_TIMESTAMP())");
                statement.execute("INSERT INTO app_logs(level,message,details,created_at) VALUES "
                        + "('WARN','Credencial hardcoded detectada','Senha default admin123 configurada',CURRENT_TIMESTAMP())");
            }

            LOGGER.info("Insecure legacy lab database initialized");
        } catch (SQLException e) {
            LOGGER.error("Error initializing database", e);
        }
    }
}
