package uk.example.movies.config;

/** Reads database configuration from environment variables
 *
 * This avoids hard-coding usernames, passwords and connection strings
 * directly in the Java source code.
 */

public final class DatabaseConfig {
    private DatabaseConfig() {
        // Utility class: prevents object creation
    }

    public static String getUrl() {
        return getEnvironmentVariable("DB_URL");
    }

    public static String getUser() {
        return getEnvironmentVariable("DB_USER");
    }

    public static String getPassword() {
        return getEnvironmentVariable("DB_PASSWORD");
    }

    private static String getEnvironmentVariable(String variable) {
        String value = System.getenv(variable);
        if (value==null || value.isBlank())
            throw new IllegalStateException("Missing required environment variable: " + variable);
        return value;
    }
}