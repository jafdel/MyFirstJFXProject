package uk.example.movies.database;

import uk.example.movies.config.DatabaseConfig;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Creates JDBC database connections.
 *
 * Each method call returns a new Connection object.
 * The caller is responsible for closing the connection.
 */

public final class DatabaseConnection {
    private DatabaseConnection() {
        // Utility class: prevents object creation
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DatabaseConfig.getUrl(), DatabaseConfig.getUser(), DatabaseConfig.getPassword());
    }
}