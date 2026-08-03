package users;

import java.util.Scanner;

public class Customer extends User {

    public Customer(String Username, String Email, String Password) {
        super(Username, Password, Email);
    }

    @Override
    public void showDashboard() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n=== Customer Dashboard ===");
            System.out.println("Welcome back, " + getUsername() + "!");
            System.out.println("1. View Account Detail");
            System.out.println("2. Update Account Detail");
            System.out.println("3. Logout");
            System.out.print("Enter your choice: ");
            int choice;
            try {
                choice = scanner.nextInt();
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println("Please enter a number only.");
                scanner.nextLine();
                continue;
            }
            switch (choice) {
            case 1:
                System.out.println("\n====== User Detail ======");
                System.out.println("User ID: " + getUserID());
                System.out.println("Username: " + getUsername());
                System.out.println("Email: " + getEmail());
                break;
            case 2:
                System.out.println("\n====== Update Account Detail ======");
                System.out.print("Enter Your UserID: ");
                String verifyUserID = scanner.nextLine();
                if (!verifyUserID.equals(getUserID())) {
                    System.out.println("Invalid UserID! Update failed.");
                    break;
                }
                System.out.println("1. Update Username");
                System.out.println("2. Update Email");
                System.out.println("3. Update Password");
                System.out.print("Enter update choice: ");
                int updateChoice;
                try {
                    updateChoice = scanner.nextInt();
                    scanner.nextLine();
                } catch (Exception e) {
                    System.out.println("Invalid input.");
                    scanner.nextLine();
                    break;
                }
                switch (updateChoice) {
                case 1:
                    while (true) {
                        System.out.print("Enter a new Username: ");
                        String newUsername = scanner.nextLine();
                        if (setUsername(newUsername)) {
                            System.out.println("Username updated successfully.");
                            break;
                        }
                    }
                    break;
                case 2:
                    while (true) {
                        System.out.print("Enter a new Email: ");
                        String newEmail = scanner.nextLine();
                        if (setEmail(newEmail)) {
                            System.out.println("Email updated successfully.");
                            break;
                        }
                    }
                    break;
                case 3:
                    while (true) {
                        System.out.print("Enter a new Password (6 digits): ");
                        String newPassword = scanner.nextLine();
                        if (setPassword(newPassword)) {
                            System.out.println("Password updated successfully.");
                            break;
                        }
                    }
                    break;
                default:
                    System.out.println("Invalid update choice.");
                    break;
                }
                break;
            case 3:
                System.out.println("Logging out...");
                return;
            default:
                System.out.println("Invalid choice! Please select 1, 2, or 3.");
                break;
            }
        }
    }
}