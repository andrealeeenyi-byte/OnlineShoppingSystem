package users;

import java.util.Scanner;
import products.Inventory;
import products.Product;
import products.Electronics;
import products.Clothing;
import products.Grocery;
import java.util.List;
import exception.InvalidQuantityException;

public class Admin extends User {
	
	private Inventory inventory;
	
	public void setInventory(Inventory inventory) {
		this.inventory = inventory;
	}
	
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
            	//Open the Inventory Management Sub-Menu
                manageInventory(scanner);
                break;

            case 3:
                System.out.println("Logging out...");
                return;

            default:
                System.out.println("Invalid choice! Please select 1, 2, or 3.");
            }
        }
    }
    
    private void manageInventory(Scanner scanner) {
    	if(inventory == null) {
    		System.out.println("ERROR! Inventory system is not connected!");
    		return;
    	}
    	
    	boolean back = false;
    	
    	while(!back) {
    		System.out.println("\n====== Inventory Management ======");
            System.out.println("1. View All Products");
            System.out.println("2. Find Product by ID");
            System.out.println("3. Search Product by Name/Category");
            System.out.println("4. Add New Product");
            System.out.println("5. Remove Product");
            System.out.println("6. Restock Product");
            System.out.println("7. Back to Admin Dashboard");
            System.out.print("Enter choice: ");
            
            int choice;
            try {
            	choice=scanner.nextInt();
            	scanner.nextLine();
            }catch (Exception e) {
            	System.out.println("Please enter a valid number.");
                scanner.nextLine();
                continue;
            }
            
            switch(choice) {
            case 1:
            	inventory.displayAll();
                break;
                
            case 2: //find product by ID
            	inventory.displayAll();
            	System.out.print("Enter Product ID: ");
                String searchId = scanner.nextLine();
                Product foundProduct = inventory.findById(searchId);
                if (foundProduct != null) {
                    System.out.println("\nProduct Found:");
                    System.out.println(foundProduct);
                } else {
                    System.out.println("No product found with ID '" + searchId + "'.");
                }
                break;
                
            case 3: //search by name or category
            	System.out.print("Enter product name to search: ");
                String keyword = scanner.nextLine();
                System.out.print("Enter category (or press Enter to skip): ");
                String category = scanner.nextLine();
                
                List<Product> searchResults;
                if (category.trim().isEmpty()) {
                    searchResults = inventory.searchByName(keyword);
                } else {
                    searchResults = inventory.searchByName(keyword, category);
                }
                if (searchResults.isEmpty()) {
                    System.out.println("No matching products found.");
                } else {
                    System.out.println("\n--- Search Results ---");
                    for (Product p : searchResults) {
                        System.out.println(p);
                    }
                }
                break;
                
            case 4: //Add new product
            	System.out.println("\n--- Add New Product ---");
                System.out.println("Choose Type: 1. Electronics  2. Clothing  3. Grocery");
                System.out.print("Enter choice: ");
                String typeChoice = scanner.nextLine();
                
                try {
                    System.out.print("Enter Product ID: ");
                    String id = scanner.nextLine();
                    System.out.print("Enter Product Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter Base Price: ");
                    double price = Double.parseDouble(scanner.nextLine());
                    System.out.print("Enter Initial Stock: ");
                    int stock = Integer.parseInt(scanner.nextLine());

                    Product newProduct = null;
                    
                    if (typeChoice.equals("1")) {
                        System.out.print("Enter Brand: ");
                        String brand = scanner.nextLine();
                        System.out.print("Enter Warranty (months): ");
                        int warranty = Integer.parseInt(scanner.nextLine());
                        newProduct = new Electronics(id, name, price, stock, brand, warranty);
                    } else if (typeChoice.equals("2")) {
                        System.out.print("Enter Size (S/M/L): ");
                        String size = scanner.nextLine();
                        System.out.print("Enter Material: ");
                        String material = scanner.nextLine();
                        newProduct = new Clothing(id, name, price, stock, size, material, true);
                    } else if (typeChoice.equals("3")) {
                        System.out.print("Enter Days Until Expiry (e.g., 7): ");
                        int daysUntilExpiry = Integer.parseInt(scanner.nextLine().trim());
                        
                        System.out.print("Is it refrigerated? (true/false): ");
                        boolean refrigerated = Boolean.parseBoolean(scanner.nextLine().trim());
                        
                        newProduct = new Grocery(id, name, price, stock, daysUntilExpiry, refrigerated);
                    } else {
                        System.out.println("Invalid product type selected!");
                        break;
                    }
                    inventory.addProduct(newProduct);
                    System.out.println("Product added successfully!");
                    
                	}catch(Exception e) {
                		System.out.println("[Failed to Add Product] " + e.getMessage());
                	}
                	break;
                	
            case 5: //remove product
            	inventory.displayAll();
            	System.out.print("Enter Product ID to remove: ");
                String removeId = scanner.nextLine();
                boolean removed = inventory.removeProduct(removeId);

                if (removed) {
                    System.out.println("Product '" + removeId + "' removed successfully.");
                } else {
                    System.out.println("Product ID '" + removeId + "' not found.");
                }
                break;
            
            case 6: //restock product
            	inventory.displayAll();
            	System.out.print("Enter Product ID to restock: ");
                String restockId = scanner.nextLine();
                System.out.print("Enter quantity to add: ");
                try {
                    int qty = Integer.parseInt(scanner.nextLine());
                    inventory.restock(restockId, qty);
                    System.out.println("Product restocked successfully!");
                } catch (Exception e) {
                    System.out.println("[Restock Failed] " + e.getMessage());
                }
                break;
                
            case 7:
            	back=true;
            	break;
            	
            default:
            	System.out.println("Invalid choice! Choose between 1 and 7.");
            }
            	
    	}
    }
}