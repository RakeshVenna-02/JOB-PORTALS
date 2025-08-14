package JOBPORTALS;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class ApplyForJob {
    private Connection connection;
    private Scanner scanner;
    private int USER_ID;

    public ApplyForJob(Connection connection, Scanner scanner, int USER_ID) {
        this.connection = connection;
        this.scanner = scanner;
        this.USER_ID = USER_ID;
    }

    public void jobapply() {
        while (true) {
            System.out.println("Enter the Job ID you want to apply to:");
            int JOB_ID;
            try {
                JOB_ID = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid input. Please enter a valid Job ID.");
                continue;
            }

            if (!checkIfJobExists(JOB_ID)) {
                System.out.println("❌ Invalid Job ID. Please enter a valid one.");
                break;
            }

            if (hasAlreadyApplied(JOB_ID)) {
                System.out.println("⚠️ You have already applied to this job.");
                continue;
            }

            System.out.println("Paste your Resume Link:");
            String resumeLink = scanner.nextLine().trim();

            if (resumeLink.isEmpty() || !(resumeLink.startsWith("http://") || resumeLink.startsWith("https://"))) {
                System.out.println("❌ Please enter a valid resume link (must start with http/https).");
                continue;
            }

            String query = "INSERT INTO APPLICATIONS (USER_ID, JOB_ID, RESUME_LINK, STATUS) VALUES (?, ?, ?, 'PENDING')";

            try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
                preparedStatement.setInt(1, USER_ID);
                preparedStatement.setInt(2, JOB_ID);
                preparedStatement.setString(3, resumeLink);

                int rows = preparedStatement.executeUpdate();

                if (rows > 0) {
                    System.out.println("✅ Application Submitted Successfully!");
                } else {
                    System.out.println("❌ Application Failed. Try Again.");
                }
            } catch (SQLException e) {
                System.out.println("❌ ERROR: " + e.getMessage());
            }

            System.out.print("Do you want to apply for another job? (yes/no): ");
            String choice = scanner.nextLine().trim().toLowerCase();
            if (!choice.equals("yes")) {
                break;
            }
        }
    }

    private boolean checkIfJobExists(int jobId) {
        String query = "SELECT 1 FROM JOBS WHERE JOB_ID = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setInt(1, jobId);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                return resultSet.next();
            }
        } catch (SQLException e) {
            System.out.println("❌ Error checking Job ID: " + e.getMessage());
            return false;
        }
    }

    private boolean hasAlreadyApplied(int jobId) {
        String query = "SELECT 1 FROM APPLICATIONS WHERE USER_ID = ? AND JOB_ID = ?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setInt(1, USER_ID);
            stmt.setInt(2, jobId);
            try (
                    ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            System.out.println("❌ Error checking application history: " + e.getMessage());
            return true; // Fallback to avoid duplicate apply in uncertain case
        }
    }
}
