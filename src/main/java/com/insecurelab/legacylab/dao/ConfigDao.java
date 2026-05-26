package com.insecurelab.legacylab.dao;

import com.insecurelab.legacylab.db.Database;
import com.insecurelab.legacylab.model.SystemConfigEntry;
import org.apache.log4j.Logger;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ConfigDao {

    private static final Logger LOGGER = Logger.getLogger(ConfigDao.class);

    public List<SystemConfigEntry> listAll() {
        List<SystemConfigEntry> items = new ArrayList<SystemConfigEntry>();
        String sql = "SELECT * FROM system_config ORDER BY id";

        try (Connection connection = Database.getConnection(); Statement statement = connection.createStatement(); ResultSet result = statement.executeQuery(sql)) {
            while (result.next()) {
                items.add(new SystemConfigEntry(
                        result.getLong("id"),
                        result.getString("config_key"),
                        result.getString("config_value")
                ));
            }
        } catch (SQLException e) {
            LOGGER.error("Error listing configuration", e);
        }

        return items;
    }

    public void save(SystemConfigEntry entry) {
        String sql;
        if (entry.getId() == null) {
            sql = "INSERT INTO system_config(config_key, config_value) VALUES ('" + entry.getKey() + "','" + entry.getValue() + "')";
        } else {
            sql = "UPDATE system_config SET config_key='" + entry.getKey() + "', config_value='" + entry.getValue() + "' WHERE id=" + entry.getId();
        }

        try (Connection connection = Database.getConnection(); Statement statement = connection.createStatement()) {
            statement.execute(sql);
        } catch (SQLException e) {
            LOGGER.error("Error saving configuration with SQL: " + sql, e);
            throw new IllegalStateException(e);
        }
    }
}
