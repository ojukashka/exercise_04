package utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseUtil {
    private static final String JDBC_URL = "jdbc:h2:~/moviedb"; // DB wird im Home-Verzeichnis gespeichert
    private static final String USER = "user";
    private static final String PASSWORD = ""; // Kein Passwort

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(JDBC_URL, USER, PASSWORD);
    }

    public static void initDatabase() {
        String createTableSQL = "CREATE TABLE IF NOT EXISTS movies ("
                + "id UUID PRIMARY KEY, "
                + "title VARCHAR(255) NOT NULL, "
                + "genre VARCHAR(100) NOT NULL, "
                + "release_year INT NOT NULL"
                + ");";

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(createTableSQL);
            System.out.println("Database initialized and 'movies' table is ready.");
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to initialize the database.", e);
        }
    }
}