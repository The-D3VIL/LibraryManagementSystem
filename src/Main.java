import java .util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);

        System.out.println("==== LIBRARY MANAGEMENT SYSTEM ====");
        
        Book book= new Book(sc);
        while (true){
            System.out.println("1. Add Book");
            System.out.println("2. View all the Books");
            System.out.println("3. Search a Book");
            System.out.println("4. Update a Book");
            System.out.println("5. Return Book");
            System.out.println("6. Exit");
            System.out.printf("Enter your choice: ");
            int choice= sc.nextInt();
            sc.nextLine();

            if (choice==1){
                book.addBook();
            }
            else if (choice ==2){
                book.viewBooks();;  
            }

            else if (choice ==3){
                book.searchBook();;  
            }
            else if (choice ==4){
                book.updateBook();;  
            }
            else if (choice ==5){
                System.out.println("Return Book Selected");  
            }
            else if (choice ==6){
                System.out.println("Exiting Library Management System...");  
                break;
            }
            else{
                System.out.println("Invalid choice!!");
            }
        }
        sc.close();

        
    }
}