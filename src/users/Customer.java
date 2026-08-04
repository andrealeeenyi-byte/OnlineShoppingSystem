package users;

import products.Inventory;
import products.Product;
import cart.Cart;
import java.util.List;
import java.util.Scanner;


public class Customer extends User {

	private Inventory inventory;
	private Cart cart;
	
	public Customer(String Username, String Email, String Password, Inventory inventory) {
        super(Username, Password, Email);
        this.inventory = inventory;
        this.cart = new Cart(this);
	}
	
    public Customer(String Username, String Email, String Password) {
        super(Username, Password, Email);
        this.cart = new Cart(this);
    }
    
    public void setInventory(Inventory inventory) {
        this.inventory = inventory;
    }
    
    public Cart getCart() {
    	return cart;
    }

    @Override
    public void showDashboard() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n=== Customer Dashboard ===");
            System.out.println("Welcome back, " + getUsername() + "!");
            System.out.println("1. Browse & Search Products");
            System.out.println("2. View Account Detail");
            System.out.println("3. Update Account Detail");
            System.out.println("4. Back to Customer Menu");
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
            	browseProducts(scanner);
            	break;
            	
            case 2:
                System.out.println("\n====== User Detail ======");
                System.out.println("User ID: " + getUserID());
                System.out.println("Username: " + getUsername());
                System.out.println("Email: " + getEmail());
                break;
            case 3:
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
            case 4:
                System.out.println("Returning to Customer Menu...");
                return;
            default:
                System.out.println("Invalid choice! Please select 1, 2, or 3.");
                break;
            }
        }
    }
    
    private void browseProducts(Scanner scanner) {
    	if (inventory == null) {
            System.out.println("[Error] Inventory is not connected!");
            return;
        }
    	
    	boolean back = false;
        while (!back) {
            System.out.println("\n====== Product Storefront ======");
            System.out.println("1. View All Products");
            System.out.println("2. Search Product by Name");
            System.out.println("3. View Product Details by ID");
            System.out.println("4. Back to Customer Dashboard");
            System.out.print("Enter choice: ");
            
            int subChoice;
            try {
                subChoice = scanner.nextInt();
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println("Please enter a number only.");
                scanner.nextLine();
                continue;
            }
            
            switch (subChoice) {
            case 1:
                inventory.displayAll();
                break;
            
            case 2:
                System.out.print("Enter keyword to search: ");
                String keyword = scanner.nextLine();
                List<Product> results = inventory.searchByName(keyword);
                
                if (results.isEmpty()) {
                    System.out.println("No products found matching '" + keyword + "'.");
                } else {
                    System.out.println("\n--- Search Results ---");
                    for (Product p : results) {
                        System.out.println(p);
                    }
                }
                break;
            
            case 3:
                System.out.print("Enter Product ID: ");
                String pId = scanner.nextLine();
                Product p = inventory.findById(pId);
                
                if (p != null) {
                    System.out.println("\nProduct Details:");
                    p.displayDetails(); 
                } else {
                    System.out.println("Product with ID '" + pId + "' not found.");
                }
                break;
                
            case 4:
                back = true;
                break;

            default:
                System.out.println("Invalid choice! Please select 1, 2, 3, or 4.");
            }
        }  
            
    }
}