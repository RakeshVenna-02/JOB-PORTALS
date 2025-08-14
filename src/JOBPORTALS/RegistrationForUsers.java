package JOBPORTALS;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class RegistrationForUsers {
    private Connection connection;
    private Scanner scanner;
    public RegistrationForUsers(Connection connection , Scanner scanner) {
        this.connection = connection;
        this.scanner = scanner;
    }
    public void addUser() {
        try {
            System.out.println("Enter User's Name:");
            String name = scanner.nextLine();

            System.out.println("Enter User's Password:");
            String password = scanner.nextLine();

            System.out.println("Enter User's Email:");
            String email = scanner.nextLine();

            System.out.println("Enter User Role (JOBSEEKER / HR / ADMIN):");
            String role = scanner.nextLine().toUpperCase();

            if (!role.equals("JOBSEEKER") && !role.equals("HR") && !role.equals("ADMIN")) {
                System.out.println("❌ Invalid role. Please enter one of: JOBSEEKER, HR, ADMIN.");
                return;
            }

            if (emailExists(email)) {
                System.out.println("⚠️ Email already registered. Try logging in.");
                return;
            }

            String query = "INSERT INTO USERS (NAME, PASSWORD, EMAIL, ROLE) VALUES (?, ?, ?, ?)";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1, name);
            preparedStatement.setString(2, password);
            preparedStatement.setString(3, email);
            preparedStatement.setString(4, role);

            int affectedRows = preparedStatement.executeUpdate();

            if (affectedRows > 0) {
                System.out.println("✅ User added successfully.");
            } else {
                System.out.println("❌ Failed to add user.");
            }

        } catch (SQLException e) {
            System.out.println("❌ Database error: " + e.getMessage());
        }
    }

    private boolean emailExists(String email) {
        String query = "SELECT 1 FROM USERS WHERE EMAIL = ?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setString(1, email);
            return stmt.executeQuery().next();
        } catch (SQLException e) {
            System.out.println("❌ Error checking email: " + e.getMessage());
            return true;
        }
    }
//    private Connection connection;
//    private Scanner scanner;
//    public RegistrationForUsers(Connection connection,Scanner scanner){
//        this.connection=connection;
//        this.scanner=scanner;
//    }
//    public void adduser() {
//      try{
//            System.out.println("Enter User's Name");
//            String name=scanner.nextLine();
//            System.out.println("Enter User's Password");
//            String password=scanner.nextLine();
//          System.out.println("Enter User's Email");
//            String email=scanner.nextLine();
//          System.out.println("Enter User's Role:JobSeeker/HR/Admin");
//          String role=scanner.nextLine();
//          if(emailexist(email)){
//              System.out.println("User already Exist");
//          }
//          String Query="Insert into USERS (NAME,PASSWORD,EMAIL,ROLE) values (?,?,?,?)";
//          try {
//          PreparedStatement preparedStatement=connection.prepareStatement(Query);
//          preparedStatement.setString(1,name);
//          preparedStatement.setString(2,password);
//          preparedStatement.setString(3,email);
//          preparedStatement.setString(4,role);
//          int affectedrows=preparedStatement.executeUpdate();
//              if (affectedrows > 0) {
//                  System.out.println("User added successfully");
//              }
//              else{
//                  System.out.println("Error when adding user");
//              }
//          }catch (Exception e){
//              e.getMessage();
//          }
//
//        }catch (Exception e){
//          e.getMessage();
//      }
//    }
//    public boolean emailexist(String email){
//        String query="Select 1 from USERS where email=?";
//        try{
//            PreparedStatement preparedStatement=connection.prepareStatement(query);
//            preparedStatement.setString(1,email);
//            return preparedStatement.executeQuery().next();
//        }catch (Exception e){
//            e.getMessage();
//            return false;
//        }
//    }
}
