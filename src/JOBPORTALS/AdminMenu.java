package JOBPORTALS;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;
public class AdminMenu {
    private Connection connection;
    private Scanner scanner;

    public AdminMenu(Connection connection, Scanner scanner) {
        this.connection = connection;
        this.scanner = scanner;
    }

    public void showAdminMenu() {
        while (true) {
            System.out.println("\n--- 👨‍💼 Admin Panel ---");
            System.out.println("1. View All Users");
            System.out.println("2. View All Jobs");
            System.out.println("3. View All Applications");
            System.out.println("4. Exit");

            System.out.print("Choose an option: ");
            try {
                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1:
                        viewAllUsers();
                        break;
                    case 2:
                        viewAllJobs();
                        break;
                    case 3:
                        viewAllApplications();
                        break;
                    case 4:
                        return;
                    default:
                        System.out.println("❌ Invalid option. Try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("❌ Please enter a valid number.");
            }
        }
    }

    // ✅ View all registered users
    public void viewAllUsers() {
//        String query = "SELECT ID, NAME, EMAIL, ROLE FROM USERS";
//        try {
//            PreparedStatement preparedStatement = connection.prepareStatement(query);
//            ResultSet resultSet = preparedStatement.executeQuery();
//
//            System.out.println("\n👥 All Users:");
//            while (resultSet.next()) {
//                System.out.println("----------------------------");
//                System.out.println("ID       : " + resultSet.getInt("ID"));
//                System.out.println("Name     : " + resultSet.getString("NAME"));
//                System.out.println("Email    : " + resultSet.getString("EMAIL"));
//                System.out.println("Role     : " + resultSet.getString("ROLE"));
//            }
//        } catch (SQLException e) {
//            System.out.println("❌ Error fetching users: " + e.getMessage());
//        }
        String Query="Select id,name,emailid,role form users ";
        try{
            PreparedStatement statement=connection.prepareStatement(Query);
            ResultSet rs=statement.executeQuery();
            if(rs.next()){
                System.out.println("All USers Data");
                System.out.println("ID:"+rs.getInt("ID"));
                System.out.println("NAME:"+ rs.getString("name"));
                System.out.println("EMAIL:"+ rs.getString("email"));
                System.out.println("ROLE:"+ rs.getString("Role"));
            }
        }catch (Exception e){
            e.getMessage();
        }
    }

    // ✅ View all jobs
    public void viewAllJobs() {
        String query = "SELECT JOB_ID, TITLE, DESCRIPTION, LOCATION, POSTED_BY, DATE_POSTED FROM JOBS\n";
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            ResultSet resultSet = preparedStatement.executeQuery();

            boolean Jobsexist=false;
            while (resultSet.next()) {
                Jobsexist=true;
                System.out.println("\n📋 All Job Postings:");
                System.out.println("----------------------------");
                System.out.println("Job ID     : " + resultSet.getInt("JOB_ID"));
                System.out.println("Title      : " + resultSet.getString("TITLE"));
                System.out.println("Description: " + resultSet.getString("DESCRIPTION"));
                System.out.println("Location   : " + resultSet.getString("LOCATION"));
                System.out.println("Posted By  : " + resultSet.getInt("POSTED_BY"));
                System.out.println("Posted On  : " + resultSet.getTimestamp("DATE_POSTED"));
            }
            if(!Jobsexist){
                System.out.println("❌ NO JOB FOUND");
            }
        } catch (SQLException e) {
            System.out.println("❌ Error fetching jobs: " + e.getMessage());
        }
    }

    // ✅ View all applications with joined info
    public void viewAllApplications() {
        String query = "SELECT A.APP_ID, U.NAME AS USER_NAME, J.TITLE AS JOB_TITLE, " +
                "A.RESUME_LINK, A.STATUS, A.APPLIED_AT " +
                "FROM APPLICATIONS A " +
                "JOIN USERS U ON A.USER_ID = U.ID " +
                "JOIN JOBS J ON A.JOB_ID = J.JOB_ID";

        try (PreparedStatement stmt = connection.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            System.out.println("\n📄 All Applications:");
            while (rs.next()) {
                System.out.println("----------------------------");
                System.out.println("Application ID : " + rs.getInt("APP_ID"));
                System.out.println("Applicant Name : " + rs.getString("USER_NAME"));
                System.out.println("Job Title      : " + rs.getString("JOB_TITLE"));
                System.out.println("Resume Link    : " + rs.getString("RESUME_LINK"));
                System.out.println("Status         : " + rs.getString("STATUS"));
                System.out.println("Applied At     : " + rs.getTimestamp("APPLIED_AT"));
            }
        } catch (SQLException e) {
            System.out.println("❌ Error fetching applications: " + e.getMessage());
        }
    }
}
