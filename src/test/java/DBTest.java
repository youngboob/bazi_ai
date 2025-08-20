import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class DBTest {
    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/oracle_db?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "1234";

    public static void main(String[] args) {
        System.out.println("Attempting to connect to the database...");
        Connection connection = null;
        try {
            // Step 1: Explicitly load the driver class. This is the key step for diagnostics.
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("MySQL JDBC Driver registered successfully!");

            // Step 2: Attempt to get a connection
            connection = DriverManager.getConnection(JDBC_URL, USER, PASSWORD);

            if (connection != null) {
                System.out.println("SUCCESS: Connection to the database was established successfully!");
            } else {
                System.out.println("FAILURE: Failed to make connection!");
            }
        } catch (ClassNotFoundException e) {
            System.err.println("FAILURE: MySQL JDBC Driver not found.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("FAILURE: Connection failed.");
            e.printStackTrace();
        } finally {
            if (connection != null) {
                try {
                    connection.close();
                    System.out.println("Connection closed.");
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
