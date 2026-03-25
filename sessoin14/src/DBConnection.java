import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DBConnection {

    private static final String SERVER_URL = "jdbc:mysql://localhost:3306/?useSSL=false&serverTimezone=UTC";
    private static final String DB_URL = "jdbc:mysql://localhost:3306/bank_db?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "30063008";

    public static Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");

        try {
            return DriverManager.getConnection(DB_URL, USER, PASSWORD);
        } catch (Exception firstError) {
            try (Connection serverConn = DriverManager.getConnection(SERVER_URL, USER, PASSWORD);
                 Statement st = serverConn.createStatement()) {
                st.executeUpdate("CREATE DATABASE IF NOT EXISTS bank_db");
            }
            return DriverManager.getConnection(DB_URL, USER, PASSWORD);
        }
    }
}
