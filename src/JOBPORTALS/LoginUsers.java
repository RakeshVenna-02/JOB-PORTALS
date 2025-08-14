package JOBPORTALS;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class LoginUsers {
    private Connection connection;
    private Scanner scanner;

    public LoginUsers(Connection connection, Scanner scanner) {
        this.connection = connection;
        this.scanner = scanner;
    }

    public void login() {
        System.out.println("Enter Your Email ID:");
        String email = scanner.nextLine();
        System.out.println("Enter Your Password:");
        String password = scanner.nextLine();

        String query = "SELECT * FROM USERS WHERE EMAIL = ? AND PASSWORD = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setString(1, email);
            preparedStatement.setString(2, password);

            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                int userId = resultSet.getInt("ID");
                String name = resultSet.getString("NAME");
                String role = resultSet.getString("ROLE");

                System.out.println("✅ Login Successful! Welcome, " + name);
                System.out.println("🎯 Your Role is: " + role);

                switch (role.toUpperCase()) {
                    case "HR":
                        redirectToHR(userId);
                        break;
                    case "ADMIN":
                        redirectToAdmin();
                        break;
                    case "JOBSEEKER":
                        redirectToJobSeeker(userId);
                        break;
                    default:
                        System.out.println("⚠️ Unrecognized role: " + role);
                        break;
                }

            } else {
                System.out.println("❌ Invalid Email or Password. Please try again.");
            }

        } catch (SQLException e) {
            System.out.println("❌ Login failed due to a database error: " + e.getMessage());
        }
    }

    private void redirectToHR(int userId) {
        System.out.println("📂 Redirecting to HR Dashboard...");
        HrJobPost hrJobPost = new HrJobPost(connection, scanner, userId);
        hrJobPost.JobPost();
    }

    private void redirectToAdmin() {
        System.out.println("📊 Redirecting to Admin Panel...");
        AdminMenu adminMenu = new AdminMenu(connection, scanner);
        adminMenu.showAdminMenu();
    }

    private void redirectToJobSeeker(int userId) {
        System.out.println("🔍 Redirecting to Job Seeker Page...");
        Mainmenu.showUserMenu(connection,scanner,userId);
    }
}
