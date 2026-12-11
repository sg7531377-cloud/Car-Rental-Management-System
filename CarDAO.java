import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class CarDAO {
    public boolean addCar(Car car) {
        String sql = "INSERT INTO cars (car_id, brand, model, rent_per_day, available) VALUES (?, ?, ?, ?, ?)";
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, car.getId());
            ps.setString(2, car.getBrand());
            ps.setString(3, car.getModel());
            ps.setDouble(4, car.getRentPerDay());
            ps.setBoolean(5, true);
            int rows = ps.executeUpdate();
            ps.close();
            con.close();
            return rows > 0;
        } catch (Exception e) {
            System.out.println("Database error: " + e.getMessage());
            return false;
        }
    }

    public ArrayList<Car> getAllCars() {
        ArrayList<Car> cars = new ArrayList<Car>();
        String sql = "SELECT * FROM cars";
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Car car = new Car(
                    rs.getInt("car_id"),
                    rs.getString("brand"),
                    rs.getString("model"),
                    rs.getDouble("rent_per_day"),
                    rs.getBoolean("available")
                );
                cars.add(car);
            }

            rs.close();
            ps.close();
            con.close();
        } catch (Exception e) {
            System.out.println("Database error: " + e.getMessage());
        }
        return cars;
    }

    public Car findCar(int id) {
        String sql = "SELECT * FROM cars WHERE car_id = ?";
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Car car = new Car(
                    rs.getInt("car_id"),
                    rs.getString("brand"),
                    rs.getString("model"),
                    rs.getDouble("rent_per_day"),
                    rs.getBoolean("available")
                );
                rs.close();
                ps.close();
                con.close();
                return car;
            }

            rs.close();
            ps.close();
            con.close();
        } catch (Exception e) {
            System.out.println("Database error: " + e.getMessage());
        }
        return null;
    }

    public void updateAvailability(int carId, boolean available) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
            "UPDATE cars SET available = ? WHERE car_id = ?"
        );
        ps.setBoolean(1, available);
        ps.setInt(2, carId);
        ps.executeUpdate();
        ps.close();
        con.close();
    }
}
