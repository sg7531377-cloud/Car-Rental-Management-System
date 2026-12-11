import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DBConnection {
    // Change these values to match your MySQL installation.
    private static final String URL = "jdbc:mysql://localhost:3306/driveease";
    private static final String USER = "root";
    private static final String PASSWORD = "YOUR_MYSQL_PASSWORD";

    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void createTables() throws Exception {
        Connection con = getConnection();
        Statement stmt = con.createStatement();

        stmt.executeUpdate(
            "CREATE TABLE IF NOT EXISTS cars (" +
            "car_id INT PRIMARY KEY, " +
            "brand VARCHAR(50), " +
            "model VARCHAR(50), " +
            "rent_per_day DOUBLE, " +
            "available BOOLEAN)"
        );

        stmt.executeUpdate(
            "CREATE TABLE IF NOT EXISTS rentals (" +
            "rental_id INT AUTO_INCREMENT PRIMARY KEY, " +
            "customer_name VARCHAR(100), " +
            "car_id INT, " +
            "days INT, " +
            "total_amount DOUBLE, " +
            "returned BOOLEAN DEFAULT FALSE)"
        );

        stmt.close();
        con.close();
    }
}
