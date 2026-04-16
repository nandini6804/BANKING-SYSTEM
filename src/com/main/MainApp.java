package com.main;
import java.util.Scanner;
import com.service.BankService;
import com.model.user;

public class MainApp {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        BankService service = new BankService();

        System.out.println("===== Welcome to Bank =====");
        System.out.print("Username: ");
        String username = sc.nextLine();
        System.out.print("Password: ");
        String password = sc.nextLine();

        user currentUser;
        currentUser = service.login(username, password);  
        System.out.println("LOGIN SUCCESFULLY COMPLETED.... WELCOME  DEAR" + currentUser.getName());

        int choice;
        do {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Transfer");
            System.out.println("4. Show Balance");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch(choice) {
                case 1:
                    System.out.print("Enter Deposit Amount: ");
                    double d = sc.nextDouble();
                    service.deposit(currentUser.getId(), d);
                    break;
                case 2:
                    System.out.print("Enter Withdr amount: ");
                    double w = sc.nextDouble();
                    service.withdraw(currentUser.getId(), w);
                    break;
                case 3:
                    System.out.print("Enter receiver user id: ");
                    int toId = sc.nextInt();
                    System.out.print("Enter amount: ");
                    double t = sc.nextDouble();
                    service.transfer(currentUser.getId(), toId, t);
                    break;
                case 4:
                    System.out.println(" Remaining Balance: " + currentUser.getBalance());
                    break;
                case 5:
                    System.out.println("Thank you For visting 👋");
                    break;
                default:
                    System.out.println("Invalid choice");
            }

        } while(choice != 5);
    }
}