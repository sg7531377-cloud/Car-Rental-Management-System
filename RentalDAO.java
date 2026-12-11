import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.CallableStatement;

public class RentalDAO {
    public int addRental(String name, int carId, int days, double total) throws Exception {
        String sql = "INSERT INTO rentals (customer_name, car_id, days, total_amount, returned) VALUES (?, ?, ?, ?, FALSE)";
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        ps.setString(1, name);
        ps.setInt(2, carId);
        ps.setInt(3, days);
        ps.setDouble(4, total);
        ps.executeUpdate();

        ResultSet keys = ps.getGeneratedKeys();
        int rentalId = -1;
        if (keys.next()) {
            rentalId = keys.getInt(1);
        }

        keys.close();
        ps.close();
        con.close();
        return rentalId;
    }

    public int returnRental(int rentalId) throws Exception {
        Connection con = DBConnection.getConnection();

        PreparedStatement find = con.prepareStatement(
            "SELECT car_id FROM rentals WHERE rental_id = ? AND returned = FALSE"
        );
        find.setInt(1, rentalId);
        ResultSet rs = find.executeQuery();

        if (!rs.next()) {
            rs.close();
            find.close();
            con.close();
            return -1;
        }

        int carId = rs.getInt("car_id");
        rs.close();
        find.close();

        PreparedStatement update = con.prepareStatement(
            "UPDATE rentals SET returned = TRUE WHERE rental_id = ?"
        );
        update.setInt(1, rentalId);
        update.executeUpdate();

        update.close();
        con.close();
        return carId;
    }

    public void showAllRentals() {
        String sql = "SELECT rental_id, customer_name, car_id, days, total_amount, returned FROM rentals";
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.println("\nRental ID: " + rs.getInt("rental_id"));
                System.out.println("Customer: " + rs.getString("customer_name"));
                System.out.println("Car ID: " + rs.getInt("car_id"));
                System.out.println("Days: " + rs.getInt("days"));
                System.out.println("Total: Rs. " + rs.getDouble("total_amount"));
                System.out.println("Status: " + (rs.getBoolean("returned") ? "Returned" : "Rented"));
            }

            if (!found) System.out.println("No rental records.");
            rs.close();
            ps.close();
            con.close();
        } catch (Exception e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    // CallableStatement example: calls the stored procedure in setup.sql.
    public void showRentalCountUsingProcedure() {
        try {
            Connection con = DBConnection.getConnection();
            CallableStatement cs = con.prepareCall("{CALL get_rental_count(?)}");
            cs.registerOutParameter(1, java.sql.Types.INTEGER);
            cs.execute();
            System.out.println("Total rental records: " + cs.getInt(1));
            cs.close();
            con.close();
        } catch (Exception e) {
            System.out.println("Run setup.sql first for the stored procedure: " + e.getMessage());
        }
    }
}
