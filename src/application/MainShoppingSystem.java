package application;

import java.util.Scanner;

import cart.Cart;
import cart.Order;
import cart.OrderHistory;
import exception.InvalidLoginException;
import exception.InvalidPaymentException;
import exception.InvalidQuantityException;
import payment.CashOnDelivery;
import payment.CreditCardPayment;
import payment.EWalletPayment;
import payment.Payment;
import products.Clothing;
import products.Electronics;
import products.Grocery;
import products.Inventory;
import products.Product;
import users.Admin;
import users.Customer;
import users.User;
import util.InputValidator;

//ties together User, Product, Cart, Order, and Payment
//A complete full customer shopping session
public class MainShoppingSystem {

//set the cancel keyword to 0 (later use <3)
	private static final String CANCEL_KEYWORD = "0";

	private Inventory inventory;
	private OrderHistory orderHistory;
	private Scanner scan;

//constructor
	public MainShoppingSystem() {
		inventory = new Inventory();
		orderHistory = new OrderHistory();
		scan = new Scanner(System.in);
		seedData();
	}

//entry point
	public static void main(String[] args) {
		new MainShoppingSystem().start();
	}

//create a default admin account IMPORTANT IMPORTANT IMPORTANT
//USE admin@gmail.com and 123456 to log in admin user acc.
//samples products for the demo purposes
	private void seedData() {
		Admin admin = new Admin();
		admin.setInventory(inventory);  

		try {
			inventory.addProduct(new Electronics("E001", "Wireless Mouse", 49.90, 20, "Logitech", 12));
			inventory.addProduct(new Clothing("C001", "Cotton T-Shirt", 29.90, 50, "M", "Cotton", true));
			inventory.addProduct(new Grocery("G001", "Fresh Milk 1L", 6.50, 30, 5, true));
		} catch (Exception e) {
			System.out.println("[Startup Warning] Could not seed sample products: " + e.getMessage());
		}
	}

//for the purpose of exiting a process (type 0 <CANCEL_KEYWORD>)
//so it read every line in a multi-step process and detect for 0
//once the user input 0, return null and exit the process
	private String readOrCancel(String label) {
		System.out.print(label + " (or 0 to cancel): ");
		String input = scan.nextLine();
		if (input.trim().equals(CANCEL_KEYWORD)) {
			return null;
		}
		return input;
	}

//main menu
	private void start() {
		int option = 0;
		do {
			System.out.println("\n===== Online Shopping System =====");
			System.out.println("1. Register");
			System.out.println("2. Login");
			System.out.println("3. Exit");
			System.out.print("Enter your choice (1..3): ");

			try {
				option = Integer.parseInt(scan.nextLine().trim());
				switch (option) {
				case 1: registerCustomer(); break;
				case 2: login(); break;
				case 3: System.out.println("Thank you for shopping with us!"); break;
				default: System.out.println("Invalid choice. Please try again.");
				}
			} catch (NumberFormatException e) {
				System.out.println("Invalid input. Please enter a number.");
				option = 0;
			}

		} while (option != 3);
	}

//register a customer, scanned all the field and check if the information are all unique
	private void registerCustomer() {
		System.out.println("\n--- Customer Registration ---");
		System.out.println("(Enter 0 at any prompt to cancel registration.)");

		String username;
		while (true) {
			username = readOrCancel("Enter username");
			if (username == null) {
				System.out.println("Registration cancelled.");
				return;
			}
			if (!InputValidator.isValidUsername(username)) {
				System.out.println("Username cannot be empty. Please try again.");
			} else if (isUsernameTaken(username)) {
				System.out.println("That username is already taken. Please choose another.");
			} else {
				break;
			}
		}

		String email;
		while (true) {
			email = readOrCancel("Enter email (must contain '@' and 'gmail.com')");
			if (email == null) {
				System.out.println("Registration cancelled.");
				return;
			}
			if (!InputValidator.isValidEmail(email)) {
				System.out.println("Invalid email. Email must contain '@' and 'gmail.com'. Please try again.");
			} else if (isEmailTaken(email)) {
				System.out.println("An account with this email already exists. Please log in instead, or use a different email.");
			} else {
				break;
			}
		}

		String password;
		while (true) {
			password = readOrCancel("Enter password (6 digits)");
			if (password == null) {
				System.out.println("Registration cancelled.");
				return;
			}
			if (!InputValidator.isValidPassword(password)) {
				System.out.println("Password must be exactly 6 digits. Please try again.");
			} else {
				break;
			}
		}

		Customer customer = new Customer(username, email, password, inventory);
		System.out.println("Registration successful! Your User ID is: " + customer.getUserID());
		System.out.println("Please remember your User ID - you'll need it to verify your identity when updating your account details.");
	}

//reject if the username is taken
	private boolean isUsernameTaken(String username) {
		for (User u : User.userList) {
			if (u.getUsername().equalsIgnoreCase(username)) {
				return true;
			}
		}
		return false;
	}

//reject if the email is taken
	private boolean isEmailTaken(String email) {
		for (User u : User.userList) {
			if (u.getEmail().equalsIgnoreCase(email)) {
				return true;
			}
		}
		return false;
	}

//authenticates email then is categorised to different dashboard by user (customer or admin)
	private void login() {
		System.out.println("\n--- Login ---");
		System.out.println("(Enter 0 at any prompt to cancel.)");

		String email = readOrCancel("Enter email");
		if (email == null) {
			System.out.println("Login cancelled.");
			return;
		}
		String password = readOrCancel("Enter password");
		if (password == null) {
			System.out.println("Login cancelled.");
			return;
		}

		try {
			User user = authenticateUser(email, password);
			System.out.println("\nLogin successful! Welcome, " + user.getUsername() + ".");

			// Customers get Main's own session or dashboard using the method in user java
			// Admin gets polymorphic for own dashboard.
			if (user instanceof Customer) {
				customerSession((Customer) user);
			} else {
				user.showDashboard();
			}
		} catch (InvalidLoginException e) {
			System.out.println("[Login Failed] " + e.getMessage());
		}
	}

//verify inputed email and password , throwing InvalidLoginException if either check fails.
	private User authenticateUser(String email, String password) throws InvalidLoginException {
		for (User u : User.userList) {
			if (u.getEmail().equalsIgnoreCase(email)) {
				if (u.authenticate(password)) {
					return u;
				} else {
					throw new InvalidLoginException("Incorrect password.");
				}
			}
		}
		throw new InvalidLoginException("No account found with email '" + email + "'.");
	}

//Customer session (downward)

//most outer layer of logged in customer's menu (dashboard, cart, order history, logout)
	private void customerSession(Customer customer) {
		int choice = 0;
		do {
			System.out.println("\n===== Customer Menu =====");
			System.out.println("1. Account Dashboard (browse products, manage account)");
			System.out.println("2. My Cart & Checkout");
			System.out.println("3. View Order History");
			System.out.println("4. Logout");
			System.out.print("Enter your choice (1..4): ");

			try {
				choice = Integer.parseInt(scan.nextLine().trim());
				switch (choice) {
				case 1: customer.showDashboard(); break;  
				case 2: manageCart(customer); break;
				case 3: orderHistory.displayHistory(customer); break;
				case 4: System.out.println("Logging out..."); break;
				default: System.out.println("Invalid choice. Please try again.");
				}
			} catch (NumberFormatException e) {
				System.out.println("Invalid input. Please enter a number.");
				choice = 0;
			}
		} while (choice != 4);
	}

//	cart menu (view,add, remove, update quantity, to checkout page)
	private void manageCart(Customer customer) {
		Cart cart = customer.getCart();  
		boolean back = false;

		while (!back) {
			System.out.println("\n====== My Cart & Checkout ======");
			System.out.println("1. View Cart");
			System.out.println("2. Add Item to Cart");
			System.out.println("3. Remove Item from Cart");
			System.out.println("4. Update Item Quantity");
			System.out.println("5. Checkout");
			System.out.println("6. Back to Customer Menu");
			System.out.print("Enter choice: ");

			int choice;
			try {
				choice = Integer.parseInt(scan.nextLine().trim());
			} catch (NumberFormatException e) {
				System.out.println("Please enter a valid number.");
				continue;
			}

			switch (choice) {
			case 1:
				cart.displayCart();
				break;

			case 2: {
				inventory.displayAll();
				String addId = readOrCancel("Enter Product ID");
				if (addId == null) {
					System.out.println("Add to cart cancelled.");
					break;
				}
				Product product = inventory.findById(addId);
				if (product == null) {
					System.out.println("Product with ID '" + addId + "' not found.");
					break;
				}
				String qtyInput = readOrCancel("Enter quantity");
				if (qtyInput == null) {
					System.out.println("Add to cart cancelled.");
					break;
				}
				try {
					int qty = Integer.parseInt(qtyInput.trim());
					cart.addItem(product, qty);
				} catch (NumberFormatException e) {
					System.out.println("Invalid quantity.");
				} catch (InvalidQuantityException e) {
					System.out.println("[Add to Cart Failed] " + e.getMessage());
				}
				break;
			}

			case 3: {
				cart.displayCart();
				String removeId = readOrCancel("Enter Product ID to remove");
				if (removeId == null) {
					System.out.println("Remove cancelled.");
					break;
				}
				cart.removeItem(removeId);
				break;
			}

			case 4: {
				cart.displayCart();
				String updateId = readOrCancel("Enter Product ID to update");
				if (updateId == null) {
					System.out.println("Update cancelled.");
					break;
				}
				String newQtyInput = readOrCancel("Enter new quantity");
				if (newQtyInput == null) {
					System.out.println("Update cancelled.");
					break;
				}
				try {
					int newQty = Integer.parseInt(newQtyInput.trim());
					cart.updateQuantity(updateId, newQty);
				} catch (NumberFormatException e) {
					System.out.println("Invalid quantity.");
				} catch (InvalidQuantityException e) {
					System.out.println("[Update Failed] " + e.getMessage());
				}
				break;
			}

			case 5:
				checkout(customer, cart);
				break;

			case 6:
				back = true;
				break;

			default:
				System.out.println("Invalid choice! Please select between 1 and 6.");
			}
		}
	}

//Built order accordingly to the cart, loop on payment until succeeds, payment canceled or stock run out
	private void checkout(Customer customer, Cart cart) {
		if (cart.isEmpty()) {
			System.out.println("Your cart is empty. Add some items before checking out.");
			return;
		}

		cart.displayCart();

		Order order;
		try {
			order = new Order(customer, cart);
		} catch (IllegalArgumentException e) {
			System.out.println("[Checkout Failed] " + e.getMessage());
			return;
		}

		System.out.println("\n--- Choose Payment Method ---");

		boolean paid = false;
		while (!paid) {
			System.out.println("1. Credit Card");
			System.out.println("2. E-Wallet");
			System.out.println("3. Cash on Delivery");
			System.out.print("Enter choice (or 0 to cancel checkout): ");

			int payChoice;
			try {
				payChoice = Integer.parseInt(scan.nextLine().trim());
			} catch (NumberFormatException e) {
				System.out.println("Invalid input. Please enter 1, 2, 3, or 0 to cancel.\n");
				continue;
			}

			if (payChoice == 0) {
				System.out.println("Checkout cancelled.");
				order.cancelOrder();
				return;
			}

			Payment payment = null;
			String paymentId = "PAY" + order.getOrderID();

			try {
				switch (payChoice) {
				case 1: {
					String cardNumber = readOrCancel("Enter card number (16 digits)");
					if (cardNumber == null) { System.out.println("Checkout cancelled."); order.cancelOrder(); return; }
					String cvv = readOrCancel("Enter CVV");
					if (cvv == null) { System.out.println("Checkout cancelled."); order.cancelOrder(); return; }
					String expiry = readOrCancel("Enter expiry date (MM/YY)");
					if (expiry == null) { System.out.println("Checkout cancelled."); order.cancelOrder(); return; }
					payment = new CreditCardPayment(paymentId, order.getTotalAmount(), customer.getUsername(), cardNumber, cvv, expiry);
					break;
				}

				case 2: {
					String provider = readOrCancel("Enter wallet provider (e.g. GrabPay)");
					if (provider == null) { System.out.println("Checkout cancelled."); order.cancelOrder(); return; }
					String walletId = readOrCancel("Enter wallet ID");
					if (walletId == null) { System.out.println("Checkout cancelled."); order.cancelOrder(); return; }
					payment = new EWalletPayment(paymentId, order.getTotalAmount(), customer.getUsername(), provider, walletId);
					break;
				}

				case 3: {
					String address = readOrCancel("Enter delivery address");
					if (address == null) { System.out.println("Checkout cancelled."); order.cancelOrder(); return; }
					payment = new CashOnDelivery(paymentId, order.getTotalAmount(), customer.getUsername(), address);
					break;
				}

				default:
					System.out.println("Invalid payment method. Please select 1, 2, 3, or 0 to cancel.\n");
					continue;
				}

				payment.processPayment();
				order.confirmOrder();
				orderHistory.addOrder(order);
				cart.clear();

				System.out.println("\nOrder placed successfully!");
				System.out.println(payment.generateReceipt());
				paid = true;

			} catch (InvalidPaymentException e) {
				// when the payment details do not pass, ask user to reinput without exiting the payment page
				System.out.println("[Payment Failed] " + e.getMessage());
				System.out.println("Let's try again.\n");
			} catch (InvalidQuantityException e) {
				// Stock ran out, prevent the order from continueing the payment
				System.out.println("[Order Failed] " + e.getMessage());
				order.cancelOrder();
				return;
			}
		}
	}
}