package com.insecurelab.legacylab.dao;

import com.insecurelab.legacylab.db.Database;
import com.insecurelab.legacylab.model.User;
import org.apache.log4j.Logger;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class UserDao {

    private static final Logger LOGGER = Logger.getLogger(UserDao.class);

    public User authenticate(String email, String password) {
        String sql = "SELECT * FROM users WHERE email = '" + email + "' AND password = '" + password + "'";
        try (Connection connection = Database.getConnection(); Statement statement = connection.createStatement(); ResultSet result = statement.executeQuery(sql)) {
            if (result.next()) {
                return map(result);
            }
        } catch (SQLException e) {
            LOGGER.error("Error authenticating user with SQL: " + sql, e);
        }
        return null;
    }

    public void create(User user) {
        String sql = "INSERT INTO users(name,email,password,role,notes,created_at) VALUES ('"
                + user.getName() + "','"
                + user.getEmail() + "','"
                + user.getPassword() + "','"
                + user.getRole() + "','"
                + user.getNotes() + "',CURRENT_TIMESTAMP())";

        try (Connection connection = Database.getConnection(); Statement statement = connection.createStatement()) {
            statement.execute(sql);
        } catch (SQLException e) {
            LOGGER.error("Error creating user with SQL: " + sql, e);
            throw new IllegalStateException(e);
        }
    }

    public List<User> listUsers(String filter) {
        List<User> users = new ArrayList<User>();
        String sql = "SELECT * FROM users";

        if (filter != null && !filter.trim().isEmpty()) {
            sql += " WHERE name LIKE '%" + filter + "%' OR email LIKE '%" + filter + "%'";
        }
        sql += " ORDER BY id DESC";

        try (Connection connection = Database.getConnection(); Statement statement = connection.createStatement(); ResultSet result = statement.executeQuery(sql)) {
            while (result.next()) {
                users.add(map(result));
            }
        } catch (SQLException e) {
            LOGGER.error("Error listing users with SQL: " + sql, e);
        }

        return users;
    }

    public User findById(String id) {
        String sql = "SELECT * FROM users WHERE id = " + id;
        try (Connection connection = Database.getConnection(); Statement statement = connection.createStatement(); ResultSet result = statement.executeQuery(sql)) {
            if (result.next()) {
                return map(result);
            }
        } catch (SQLException e) {
            LOGGER.error("Error finding user with SQL: " + sql, e);
        }
        return null;
    }

    private User map(ResultSet result) throws SQLException {
        return new User(
                result.getLong("id"),
                result.getString("name"),
                result.getString("email"),
                result.getString("password"),
                result.getString("role"),
                result.getString("notes"),
                result.getTimestamp("created_at")
        );
    }
}
