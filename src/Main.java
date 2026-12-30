import java .util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);

        System.out.println("==== LIBRARY MANAGEMENT SYSTEM ====");
    
        while (true){
            System.out.println("1. Book Management");
            System.out.println("2. Member Management");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Exit");
            System.out.printf("Enter your choice: ");
            int choice= sc.nextInt();

            if (choice==1){
                System.out.println("Book Management Selected");
            }

            else if (choice ==2){
                System.out.println("Member Management Selected");  
            }
            else if (choice ==3){
                System.out.println("Issue Book Selected");  
            }
            else if (choice ==4){
                System.out.println("Return Book Selected");  
            }
            else if (choice ==5){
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