import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class MySQLDatabaseOperations {

    // Database connection variables
    private static final String DB_URL = "jdbc:mysql://localhost:3306/agriproduct"; // Change to your database name
    private static final String USER = "root"; // Change to your MySQL username
    private static final String PASSWORD = System.getenv("MYSQL_PASSWORD"); // Set this before running

    public static void main(String[] args) {
        try {
            // Step 1: Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Step 2: Establish Connection
            Connection conn = DriverManager.getConnection(DB_URL, USER, PASSWORD);
            System.out.println("Connected to the database!");

            // Step 3: Create and Insert Data into Farmer Table
            insertFarmer(conn, "Rajesh", "Verma", "Commercial", 101, "Pune", "9876543210", "rajesh.verma@gmail.com");

            // Step 4: Create and Insert Data into Product Table
            insertProduct(conn, "Tomatoes", 100, 30.50, 1, 11);

            // Step 5: Retrieve and Display Farmers from Database
            retrieveFarmers(conn);

            // Close connection
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Method to insert data into Farmer table
    private static void insertFarmer(Connection conn, String fname, String lname, String farmType, int regNo, String address, String phoneNo, String email) {
        try {
            String query = "INSERT INTO Farmer (Fname, Lname, FarmType, RegistrationNo, F_Address, F_PhoneNo, F_EmailID) VALUES (?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, fname);
            stmt.setString(2, lname);
            stmt.setString(3, farmType);
            stmt.setInt(4, regNo);
            stmt.setString(5, address);
            stmt.setString(6, phoneNo);
            stmt.setString(7, email);
            stmt.executeUpdate();
            System.out.println("Farmer added: " + fname + " " + lname);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Method to insert data into Product table
    private static void insertProduct(Connection conn, String productName, int quantity, double basePrice, int farmerId, int auctionId) {
        try {
            String query = "INSERT INTO Product (ProductName, Quantity, BasePrice, FarmerID, AuctionID) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, productName);
            stmt.setInt(2, quantity);
            stmt.setDouble(3, basePrice);
            stmt.setInt(4, farmerId);
            stmt.setInt(5, auctionId);
            stmt.executeUpdate();
            System.out.println("Product added: " + productName);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Method to retrieve and display farmers from the Farmer table
    private static void retrieveFarmers(Connection conn) {
        try {
            String query = "SELECT * FROM Farmer";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            System.out.println("Farmers in Database:");
            while (rs.next()) {
                System.out.println("FarmerID: " + rs.getInt("FarmerID") + ", Name: " + rs.getString("Fname") + " " + rs.getString("Lname"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
