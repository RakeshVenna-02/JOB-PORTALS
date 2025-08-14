package JOBPORTALS;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;
public class Mainmenu {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/JOBPORTAL";
    private static final String DB_USER = "root";
    private static final String DB_PASS = "Rakesh9573@"; // ✅ Replace with your actual password
    public static void main(String[] args) {
        try (
                Connection connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
                Scanner scanner = new Scanner(System.in)
        )
        {
            while (true) {
                System.out.println("\n🌐 Welcome to the Job Portal System");
                System.out.println("1. Admin Panel");
                System.out.println("2. HR Login");
                System.out.println("3. User Login");
                System.out.println("4. Register as User");
                System.out.println("5. Exit");
                System.out.print("Choose an option: ");

                String input = scanner.nextLine();
                switch (input) {
                    case "1":
                        AdminMenu adminMenu = new AdminMenu(connection, scanner);
                        adminMenu.showAdminMenu();
                        break;

                    case "2":
                        System.out.print("Enter HR ID: ");
                        int hrId = Integer.parseInt(scanner.nextLine());
                        showHrMenu(connection, scanner, hrId);
                        break;

                    case "3":
                        LoginUsers loginUsers=new LoginUsers(connection,scanner);
                        loginUsers.login();
                        break;
                    case "4":
                        RegistrationForUsers registrationForUsers=new RegistrationForUsers(connection, scanner);
                        // ✅ User Registration Call
                        registrationForUsers.addUser();
                        break;

                    case "5":
                        System.out.println("👋 Exiting. Thank you!");
                        return;

                    default:
                        System.out.println("❌ Invalid choice. Try again.");
                }
            }
        } catch (SQLException e) {
            System.out.println("❌ Database connection failed: " + e.getMessage());
        }
    }

    private static void showHrMenu(Connection connection, Scanner scanner, int hrId) {
        while (true) {
            System.out.println("\n👔 HR Panel");
            System.out.println("1. Post a Job");
            System.out.println("2. View My Posted Jobs");
            System.out.println("3. Back to Main Menu");
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine();

            HrJobPost hrJobPost = new HrJobPost(connection, scanner, hrId);
            ViewJobs viewJobs = new ViewJobs(connection, scanner);

            switch (choice) {
                case "1":
                    hrJobPost.JobPost();
                    break;
                case "2":
                    viewJobs.JobspostedByHr(hrId);
                    break;
                case "3":
                    return;
                default:
                    System.out.println("❌ Invalid option.");
            }
        }
    }

    public static void showUserMenu(Connection connection, Scanner scanner, int userId) {
        while (true) {
            System.out.println("\n🧑‍💼 User Panel");
            System.out.println("1. View Available Jobs");
            System.out.println("2. Apply for a Job");
            System.out.println("3. Back to Main Menu");
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine();

            ViewJobs viewJobs = new ViewJobs(connection, scanner);
            ApplyForJob applyForJob = new ApplyForJob(connection, scanner, userId);

            switch (choice) {
                case "1":
                    viewJobs.JobPosts();
                    break;
                case "2":
                    applyForJob.jobapply();
                    break;
                case "3":
                    return;
                default:
                    System.out.println("❌ Invalid option.");
            }
        }
    }
}

