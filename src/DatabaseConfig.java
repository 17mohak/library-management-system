import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseConfig {

    // This creates a file named 'library.db' right inside your project folder
    private static final String URL = "jdbc:sqlite:library.db";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    public static void initializeDatabase() {
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {

            String createBooksTable = "CREATE TABLE IF NOT EXISTS books (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "title TEXT NOT NULL, " +
                    "author TEXT, " +
                    "is_available INTEGER DEFAULT 1)";

            stmt.execute(createBooksTable);
            System.out.println("✅ Database connected and tables are ready!");

        } catch (SQLException e) {
            System.out.println("❌ Database setup error: " + e.getMessage());
        }
    }
}