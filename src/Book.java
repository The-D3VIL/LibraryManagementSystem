import java.util.Scanner;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;


public class Book {
    private Scanner sc;

    public Book(Scanner sc) {
    this.sc = sc;
    }

    public void viewBooks(){
        try(Connection connection= Database.getConnection()){
            if (connection==null){
                System.out.println("Unable to connect to database! ");
                return;
            }

            String sql="Select * from books";
            try(PreparedStatement preparedStatement =connection.prepareStatement(sql)){
                try(ResultSet resultSet = preparedStatement.executeQuery()){
                
                int count=0;
                while (resultSet.next()){
                    int bookId = resultSet.getInt("book_id");
                    String title = resultSet.getString("title");
                    String author = resultSet.getString("author");
                    String isbn = resultSet.getString("isbn");
                    int totalCopies = resultSet.getInt("total_copies");
                    int availableCopies = resultSet.getInt("available_copies");
                    System.out.println("---------------");
                    System.out.println("Book ID: " + bookId);
                    System.out.println("Title: " + title);
                    System.out.println("Author: " + author);
                    System.out.println("ISBN: " + isbn);
                    System.out.println("Total Copies: " + totalCopies);
                    System.out.println("Available Copies: " + availableCopies);
                    count++;

                }
                if (count==0){
                    System.out.println("No books found in the library.");
                }
                }
            }

        }
        catch(SQLException e){
            e.printStackTrace();
        }

    }

    public void searchBook(){
        System.out.print("Enter ISBN of the book: ");
        String isbn = sc.nextLine();

        try(Connection connection=Database.getConnection()){
            if (connection==null){
                System.out.println("Unable to connect to database");
                return;
            }
            String sql = "select * from books where isbn= ?";
            try(PreparedStatement preparedStatement=connection.prepareStatement(sql)){
                preparedStatement.setString(1, isbn);
                try(ResultSet resultSet = preparedStatement.executeQuery()){

                    if (resultSet.next()){
                        System.out.println("Book found ! Details :");
                        int bookId = resultSet.getInt("book_id");
                        String title = resultSet.getString("title");
                        String author = resultSet.getString("author");
                        int totalCopies = resultSet.getInt("total_copies");
                        int availableCopies = resultSet.getInt("available_copies");
                        
                        System.out.println("---------------");
                        System.out.println("Book ID: " + bookId);
                        System.out.println("Title: " + title);
                        System.out.println("Author: " + author);
                        System.out.println("ISBN: " + isbn);
                        System.out.println("Total Copies: " + totalCopies);
                        System.out.println("Available Copies: " + availableCopies);
                           
                        return;                    
                        
                    }
                    else{
                        System.out.println("Book with this ISBN not found!");
                    }
                }
            }
        }
        catch(SQLException e){
            e.printStackTrace();
        }
    }


    public void updateBook(){
        System.out.print("Enter ISBN of the book to update: ");
        String isbn=sc.nextLine();
        System.out.println("what do you want to update: ");
        System.out.println("1. Title");
        System.out.println("2. Author");
        System.out.println("3. Total Copies");

        System.out.print("Enter your choice: ");
        int choice=sc.nextInt();
        sc.nextLine();
        String column="";
        if (choice == 1) {
            column = "title";
        } else if (choice == 2) {
            column = "author";
        } else if (choice == 3) {
            column = "total_copies";
        } else {
            System.out.println("Invalid choice!");
            return;
        }

        String newvalue="";
        int newtotalcopies=0;
        if (choice ==3){
            System.out.print("Enter new total copies :");
            int copies=sc.nextInt();
            sc.nextLine();
            
            if (copies <= 0) {
            System.out.println("Total copies must be greater than 0!");
            return;
            }
            newtotalcopies=copies;
        }
        else{
            System.out.print("Enter new value :");
            newvalue=sc.nextLine();
        }


        try(Connection connection=Database.getConnection()){
            if (connection==null){
                System.out.println("Unable to connect to Database");
                return;
            }
            String sql;
            if (choice==3){
                sql="update books set available_copies= ? -(total_copies - available_copies), total_copies =? where isbn =? and (total_copies-available_copies)<=?";
            }
            else{
                sql= "update books set "+ column+" =? where isbn =?";
            }
            
            try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

                if (choice == 3) {
                    preparedStatement.setInt(1, newtotalcopies);
                    preparedStatement.setInt(2, newtotalcopies);
                    preparedStatement.setString(3, isbn);
                    preparedStatement.setInt(4, newtotalcopies);
                } else {
                    preparedStatement.setString(1, newvalue);
                    preparedStatement.setString(2, isbn);
                }
                int rowsAffected = preparedStatement.executeUpdate();

                if (rowsAffected > 0) {
                    System.out.println("Book updated successfully!");
                } else {
                    System.out.println("Book not found, or new total copies are fewer than copies already issued.");
                }

            }
        }
        catch(SQLException e){
            e.printStackTrace();
        }

    
    }



    public void addBook() {
        System.out.print("Enter Book title : ");
        String title =sc.nextLine();
        
        System.out.print("Enter author name: ");
        String author =sc.nextLine();


        System.out.print("Enter ISBN: ");
        String isbn=sc.nextLine();

        System.out.print("Enter total copies: ");
        int totalCopies= sc.nextInt();
        sc.nextLine();
        if (totalCopies<=0){
            System.out.println("Total copies should be > 0");
            return;
        }

        try(Connection connection = Database.getConnection()){

            if (connection ==null){
                System.out.println("Unable to conect to database! ");
                return;
            }
                
            String sql="insert into books (title, author,isbn,total_copies, available_copies) values ( ?,?,?,?,?)";

            try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
                preparedStatement.setString(1,title);
                preparedStatement.setString(2,author);
                preparedStatement.setString(3,isbn);
                preparedStatement.setInt(4,totalCopies);
                preparedStatement.setInt(5,totalCopies);

                int rowsAffected = preparedStatement.executeUpdate();
                
                if(rowsAffected>0){
                    System.out.println("Book added successfully! ");
                }
                else System.out.println("Book couldnot be added");

            }
        }
        catch (SQLIntegrityConstraintViolationException e){
            System.out.println("Book with this isbn alread exists! ");
        }

        catch(SQLException e){
            e.printStackTrace();
        }

    }
    
}
