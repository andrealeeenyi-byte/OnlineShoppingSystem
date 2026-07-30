package users;

import java.util.Scanner;

public class Admin extends User {

    public Admin() {
        super("A100", "Admin", "123456", "admin@gmail.com");
    }

    @Override
    public void showDashboard() {

        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.println("\n=== Admin Dashboard ===");
            System.out.println("Welcome back, " + getUsername() + "!");
            System.out.println("1. View Registered Users");
            System.out.println("2. Manage Inventory Item");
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
                System.out.println("\n====== Registered Users ======");

                if (User.userList.isEmpty()) {
                    System.out.println("No registered users found.");
                } else {
                    for (User user : User.userList) {

                        System.out.println("-------------------------");
                        System.out.println("User ID: " + user.getUserID());
                        System.out.println("Username: " + user.getUsername());
                        System.out.println("Email: " + user.getEmail());

                        if (user instanceof Admin) {
                            System.out.println("Role: Admin");
                        } else if (user instanceof Customer) {
                            System.out.println("Role: Customer");
                        }
                    }
                }
                break;

            case 2:
                System.out.println("\n====== Inventory Management ======");
                System.out.println("Inventory management function coming soon...");
                break;

            case 3:
                System.out.println("Logging out...");
                return;

            default:
                System.out.println("Invalid choice! Please select 1, 2, or 3.");
            }
        }
    }
}