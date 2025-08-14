import com.mysql.cj.jdbc.StatementImpl;

import java.sql.*;

public class MYJDBC {
    public static void main(String[] args) {
        try {
            // Connect to MySQL database
            Connection connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/JOBPORTAL", "root", "Rakesh9573@"
            );

            // Create a statement
            Statement statement = connection.createStatement();

            // Execute query
            ResultSet resultSet = statement.executeQuery("SELECT * FROM USERS");

            // Loop through result set and print values
            while (resultSet.next()) {
                System.out.println("ID: " + resultSet.getInt("ID"));
                System.out.println("Name: " + resultSet.getString("NAME"));
                System.out.println("Email: " + resultSet.getString("EMAIL"));
                System.out.println("Role: " + resultSet.getString("ROLE"));
                System.out.println("Created At: " + resultSet.getTimestamp("created_at"));
                System.out.println("-----------------------------");
            }

            // Close connection
            connection.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

