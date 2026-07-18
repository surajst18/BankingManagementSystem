package bankManagement;
import java.sql.*;

public class DBConnection {

	private static final String URL = "jdbc:mysql://localhost:3306/bank_db";

    private static final String USER = "root";

    private static final String PASSWORD = "Suraj@1804";

    // Private constructor prevents object creation
    private DBConnection() {
    }

    public static Connection getConnection() {

        try {

            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

            // Check whether connection is null
            if (con == null) {
                System.out.println("Connection object is NULL");
                return null;
            }

            System.out.println("Database connection successful");

            return con;

        } catch (SQLException e) {

            System.out.println("Database connection failed");
            System.out.println(e.getMessage());

            return null;
        }
    }
	
}
