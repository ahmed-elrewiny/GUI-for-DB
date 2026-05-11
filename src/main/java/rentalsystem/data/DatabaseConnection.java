package rentalsystem.data;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
/**
 * Helper for database connections to SQL Server.
 */
public final class DatabaseConnection {

    private static final String URL = "jdbc:sqlserver://localhost:1433;databaseName=RentalSystemDB;encrypt=true;trustServerCertificate=true";
    private static final String USER = "sa";
    private static final String PASSWORD = "123456";

    private DatabaseConnection() {
        // Prevent instantiation.
    }

    /**
     * Establishes and returns a connection to the SQL Server database.
     *
     * @return a database connection
     * @throws SQLException if connection fails
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    /**
     * Safely closes a resource without throwing checked exceptions.
     *
     * @param resource the AutoCloseable resource to close
     */
    public static void closeQuietly(AutoCloseable resource) {
        if (resource != null) {
            try {
                resource.close();
            } catch (Exception ignored) {
                // ignore quietly
            }
        }
    }
}