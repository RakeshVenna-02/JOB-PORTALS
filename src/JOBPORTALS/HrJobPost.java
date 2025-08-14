package JOBPORTALS;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Collections;
import java.util.Scanner;

public class HrJobPost {
    private Connection connection;
    private Scanner scanner;
    int hrid;
    public HrJobPost(Connection connection,Scanner scanner,int hrid){
        this.connection=connection;
        this.scanner=scanner;
        this.hrid=hrid;
    }
    public void JobPost(){
            System.out.println("Enter JobTitle name");
            String title=scanner.nextLine();
            System.out.println("Enter JobDescription");
            String  Description=scanner.nextLine();
            System.out.println("Enter Location");
            String Location=scanner.nextLine();
            String Query="Insert into JOBS(Title,Description,Location,Posted_by) Values(?,?,?,?)";
            try{
                PreparedStatement preparedStatement=connection.prepareStatement(Query);
                preparedStatement.setString(1,title);
                preparedStatement.setString(2,Description);
                preparedStatement.setString(3,Location);
                preparedStatement.setInt(4,hrid);
                int affectedrows=preparedStatement.executeUpdate();
                if (affectedrows > 0) {
                    System.out.println("✅ Job Posted Successfully!");
                } else {
                    System.out.println("❌ Failed to Post Job.");
                }
            }catch (SQLException e){
                e.printStackTrace();
            }

        }

}
