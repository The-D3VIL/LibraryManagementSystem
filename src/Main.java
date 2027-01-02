import java .util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);

        System.out.println("==== LIBRARY MANAGEMENT SYSTEM ====");
        
        Book book= new Book(sc);
        Member member= new Member(sc);
        while (true){
            System.out.println("1. Add Book");
            System.out.println("2. View all the Books");
            System.out.println("3. Search a Book");
            System.out.println("4. Update a Book");
            System.out.println("5. Add Member");
            System.out.println("6. View all the Members");
            System.out.println("7. Search a Member");
            System.out.println("8. Exit");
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
                member.addMember();  
            }
            else if (choice ==6){
                member.viewMembers();  
            }
            else if (choice ==7){
                member.searchMember();  
            }

            else if (choice ==8){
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