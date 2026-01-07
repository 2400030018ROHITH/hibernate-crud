package HibernateDemo.hibernate_crud;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class AppTest {
    public static void main(String[] args) {

        // MySQL connection details
        String url = "jdbc:mysql://localhost:3306/testdb?useSSL=false&serverTimezone=UTC";
        String user = "root";
        String password = "yourpassword"; // change to your MySQL password

        try {
            // 1. Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2. Connect to MySQL
            Connection con = DriverManager.getConnection(url, user, password);
            System.out.println("Connected Successfully!");

            // 3. SQL query
            String sql = "CREATE TABLE IF NOT EXISTS students ("
                    + "id INT PRIMARY KEY AUTO_INCREMENT, "
                    + "name VARCHAR(50), "
                    + "age INT)";

            // 4. Execute SQL
            Statement stmt = con.createStatement();
            stmt.executeUpdate(sql);
            System.out.println("Table created successfully!");

            // 5. Close connection
            stmt.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
