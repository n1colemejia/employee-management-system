import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {
    private static final String url = System.getenv("DATABASE_URL");
    private static final String username = System.getenv("DATABASE_USERNAME");
    private static final String password = System.getenv("DATABASE_PASSWORD");
    
    public static Connection getConnection() throws SQLException { 
        if (url == null) {
            throw new SQLException("Error: DATABASE_URL is not set.");
        } else if (username == null) {
            throw new SQLException("Error: DATABASE_USERNAME is not set.");
        } else if (password == null) {
            throw new SQLException("Error: DATABASE_PASSWORD is not set.");
        }
        return DriverManager.getConnection(url, username, password);
    }
}
