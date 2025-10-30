import java.sql.*;

public class JDBCFullExample {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/studentdb";
        String user = "root";
        String password = "jessie2006";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, password);
            System.out.println("Database connected successfully!");

            // ---------- INSERT ----------
            String insertSQL = "INSERT INTO members (age, course) VALUES (?, ?)";
            PreparedStatement psInsert = con.prepareStatement(insertSQL);
            psInsert.setInt(1, 21);              // age
            psInsert.setString(2, "Computer Science"); // course
            psInsert.executeUpdate();
            System.out.println("Record inserted successfully!");

            // ---------- UPDATE ----------
            String updateSQL = "UPDATE members SET course = ? WHERE id = ?";
            PreparedStatement psUpdate = con.prepareStatement(updateSQL);
            psUpdate.setString(1, "Data Science");
            psUpdate.setInt(2, 1); // update record with id=1
            psUpdate.executeUpdate();
            System.out.println("Record updated successfully!");

            // ---------- DELETE ----------
            String deleteSQL = "DELETE FROM members WHERE id = ?";
            PreparedStatement psDelete = con.prepareStatement(deleteSQL);
            psDelete.setInt(1, 1); // delete record with id=1
            psDelete.executeUpdate();
            System.out.println("Record deleted successfully!");

            con.close();
            System.out.println("Connection closed.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}