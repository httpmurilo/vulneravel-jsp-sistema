package com.insecurelab.legacylab.dao;

import com.insecurelab.legacylab.db.Database;
import com.insecurelab.legacylab.model.AuditLogEntry;
import org.apache.log4j.Logger;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class LogDao {

    private static final Logger LOGGER = Logger.getLogger(LogDao.class);

    public void addLog(String level, String message, String details) {
        String sql = "INSERT INTO app_logs(level,message,details,created_at) VALUES ('"
                + level + "','" + message + "','" + details + "',CURRENT_TIMESTAMP())";
        try (Connection connection = Database.getConnection(); Statement statement = connection.createStatement()) {
            statement.execute(sql);
        } catch (SQLException e) {
            LOGGER.error("Error adding log: " + sql, e);
        }
    }

    public List<AuditLogEntry> listRecent(String limitText) {
        List<AuditLogEntry> logs = new ArrayList<AuditLogEntry>();
        String sql = "SELECT * FROM app_logs ORDER BY id DESC LIMIT " + limitText;
        try (Connection connection = Database.getConnection(); Statement statement = connection.createStatement(); ResultSet result = statement.executeQuery(sql)) {
            while (result.next()) {
                logs.add(new AuditLogEntry(
                        result.getLong("id"),
                        result.getString("level"),
                        result.getString("message"),
                        result.getString("details"),
                        result.getTimestamp("created_at")
                ));
            }
        } catch (SQLException e) {
            LOGGER.error("Error listing logs: " + sql, e);
        }
        return logs;
    }
}
