import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.Scanner;




public class Member {
    private Scanner sc;
    
    public Member(Scanner sc){
        this.sc=sc;
    }


    public void addMember(){
        System.out.print("Enter the name of the Member: ");
        String name = sc.nextLine();

        System.out.print("Enter memeber's email id : ");
        String email= sc.nextLine();

        System.out.print("Enter members phone no. : ");
        String phone=sc.nextLine();

        try (Connection connection= Database.getConnection()){
            if(connection==null){
                System.out.println("Unable to connect to the database! ");
                return ;
            }

            String sql= "Insert into members (name , email, phone) values (?,?,?)";

            try(PreparedStatement preparedStatement=connection.prepareStatement(sql)){

                preparedStatement.setString(1,name);
                preparedStatement.setString(2,email);
                preparedStatement.setString(3,phone);

                int rowsaffected= preparedStatement.executeUpdate();

                if(rowsaffected>0){
                    System.out.println("Member added successfully !");
                }
                else{
                    System.out.println("Unable to add member !");
                }
            }

        }

        catch(SQLIntegrityConstraintViolationException e){
            System.out.println("A member with this email already exists!");
        }
        catch(SQLException e){
            e.printStackTrace();
        }
    }


    public void viewMembers(){
        try(Connection connection= Database.getConnection()){
            if (connection==null){
                System.out.println("Unable to connect to database! ");
                return;
            }

            String sql="Select * from members";
            try(PreparedStatement preparedStatement =connection.prepareStatement(sql)){
                try(ResultSet resultSet = preparedStatement.executeQuery()){
                
                int count=0;
                while (resultSet.next()){
                    int memberId = resultSet.getInt("member_id");
                    String name = resultSet.getString("name");
                    String phone = resultSet.getString("phone");
                    String email = resultSet.getString("email");
                    
                    System.out.println("---------------");
                    System.out.println("Member ID: " + memberId);
                    System.out.println("Name: " + name);
                    System.out.println("Email: " + email);
                    System.out.println("Phone: " + phone);
                    count++;
                }
                if (count==0){
                    System.out.println("No member found in records .");
                }
                }
            }

        }
        catch(SQLException e){
            e.printStackTrace();
        }

    }

    public void searchMember(){
        System.out.print("Enter email Id of the member: ");
        String email = sc.nextLine();

        try(Connection connection=Database.getConnection()){
            if (connection==null){
                System.out.println("Unable to connect to database");
                return;
            }
            String sql = "select * from members where email= ?";
            try(PreparedStatement preparedStatement=connection.prepareStatement(sql)){
                preparedStatement.setString(1, email);
                try(ResultSet resultSet = preparedStatement.executeQuery()){

                    if (resultSet.next()){
                        System.out.println("Member found ! Details :");
                        int memberId = resultSet.getInt("member_id");
                        String name = resultSet.getString("name");
                        String phone = resultSet.getString("phone");

                        
                        System.out.println("---------------");
                        System.out.println("Member ID: " + memberId);
                        System.out.println("Name: " + name);
                        System.out.println("Email: " + email);
                        System.out.println("Phone: " + phone);
                           
                        return;                    
                        
                    }
                    else{
                        System.out.println("Member with this email Id not found!");
                    }
                }
            }
        }
        catch(SQLException e){
            e.printStackTrace();
        }
    }


}
