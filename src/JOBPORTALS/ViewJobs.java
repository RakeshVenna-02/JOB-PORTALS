package JOBPORTALS;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class ViewJobs {
    private Connection connection;
    private Scanner scanner;

    public ViewJobs(Connection connection, Scanner scanner) {
        this.scanner = scanner;
        this.connection = connection;
    }

    // View all jobs
    public void JobPosts() {
        String query = "SELECT JOB_ID, TITLE, DESCRIPTION, LOCATION, POSTED_BY, DATE_POSTED FROM JOBS";
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            ResultSet resultSet = preparedStatement.executeQuery();


              boolean Hirng=false;
            while (resultSet.next()) {
                Hirng=true;
                System.out.println("\n📋 Available Jobs:\n-----------------------------");
                int jobId = resultSet.getInt("JOB_ID");
                String title = resultSet.getString("TITLE");
                String description = resultSet.getString("DESCRIPTION");
                String location = resultSet.getString("LOCATION");
                System.out.println("🆔 Job ID: " + jobId);
                System.out.println("📌 Title: " + title);
                System.out.println("📝 Description: " + description);
                System.out.println("🌍 Location: " + location);
                System.out.println("-----------------------------");
            }
            if(!Hirng){
                System.out.println("Sorry We are Not Hiring");
                System.out.println("We Will Notify You ");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // View jobs posted by HR
    public void JobspostedByHr(int hrid) {
        String query = "SELECT JOB_ID, TITLE, DESCRIPTION, LOCATION, DATE_POSTED FROM JOBS WHERE POSTED_BY = ?";
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1, hrid);
            ResultSet resultSet = preparedStatement.executeQuery();
            System.out.println("\n📋 Jobs Posted by HR:\n-----------------------------");
            boolean hasData = false;
            while (resultSet.next()) {
                hasData = true;
                int jobId = resultSet.getInt("JOB_ID");
                String title = resultSet.getString("TITLE");
                String description = resultSet.getString("DESCRIPTION");
                String location = resultSet.getString("LOCATION");
                String datePosted = resultSet.getString("DATE_POSTED");

                System.out.println("🆔 Job ID: " + jobId);
                System.out.println("📌 Title: " + title);
                System.out.println("📝 Description: " + description);
                System.out.println("🌍 Location: " + location);
                System.out.println("📅 Posted On: " + datePosted);
                System.out.println("-----------------------------");
            }

            if (!hasData) {
                System.out.println("⚠️ No jobs found from this HR.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}

