package products;
import exception.InvalidQuantityException;
public abstract class Product {
	
	//Attributes
	private String productID;
	private String name;
	private double basePrice;
	private int stockQuantity;
	
	//Constructor
	public Product(String productID, String name, double basePrice, int stockQuantity) {
		setProductID(productID);
		setName(name);
		setBasePrice(basePrice);
		
		//Ensure stock is not negative when make new product
		if (stockQuantity < 0) {
			throw new IllegalArgumentException("Initial stock cannot be negative.");
		}
		
		this.stockQuantity = stockQuantity;
	}
	
	//Abstract (Polymorphism)
	public abstract double calculatePrice();
	public abstract void displayDetails();
	public abstract String getCategory();
	
	//Add stock
	public void addStock(int amount) throws InvalidQuantityException{
		if (amount <= 0) {
			throw new InvalidQuantityException("Restock amount must be greater than 0.");
		}
		this.stockQuantity += amount;
	}
	
	//Remove stock
	public void reduceStock(int amount) throws InvalidQuantityException{
		if (amount<= 0) {
			throw new InvalidQuantityException("Amount to remove must be greater than 0.");
		}
		if (amount > this.stockQuantity) {
			throw new InvalidQuantityException("Not enough stock for " + name +". Stock left: " + stockQuantity);
		}
		this.stockQuantity -= amount;
	}
	
	//Check if the product is available
	public boolean isInStock() {
		return stockQuantity > 0;
	}
	
	public boolean isInStock(int qty) {
		return qty > 0 && stockQuantity >= qty;
	}

	//Getter and setter
	public String getProductID() {
		return productID;
	}

	public void setProductID(String productID) {
		if (productID == null || productID.trim().isEmpty()) {
			throw new IllegalArgumentException("Product ID cannot be empty.");
		}
		this.productID = productID.trim();
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		if(name == null || name.trim().isEmpty()) {
			throw new IllegalArgumentException("Product name cannot be empty.");
		}
		this.name = name.trim();
	}

	public double getBasePrice() {
		return basePrice;
	}

	public void setBasePrice(double basePrice) {
		if (basePrice < 0) {
			throw new IllegalArgumentException("Base price cannot be negative.");
		}
		this.basePrice = basePrice;
	}

	public int getStockQuantity() {
		return stockQuantity;
	}

	public void setStockQuantity(int stockQuantity) throws InvalidQuantityException {
		if (stockQuantity < 0) {
			throw new InvalidQuantityException("Stock quantity cannot be negative.");
		}
		this.stockQuantity = stockQuantity;
	}
	
	//override
	public String toString() {
		return "[" + productID + "] " + name + " | Category: " + getCategory() + 
	               " | Price: RM" + String.format("%.2f", calculatePrice()) + 
	               " | Stock: " + stockQuantity;
	    }
	}
	
	
