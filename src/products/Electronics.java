package products;

public class Electronics extends Product{
	
	private static final double PROMO_DISCOUNT_RATE = 0.05;
	private static final double WARRANTY_FEE_PER_MONTH = 2.00;
	private String brand;
	private int warrantyMonths;
	
	public Electronics(String productID, String name, double basePrice, int stockQuantity, String brand, int warrantyMonths) {
		super(productID, name, basePrice, stockQuantity);
		setBrand(brand);
		setWarrantyMonths(warrantyMonths);
	}
	
	//Override
	public double calculatePrice() {
		double discounted = getBasePrice() * (1-PROMO_DISCOUNT_RATE);
		double warrantyFee = warrantyMonths * WARRANTY_FEE_PER_MONTH;
		return discounted + warrantyFee;
	}
	
	public void displayDetails() {
		System.out.println("--------------------------------------------------");
		System.out.println("Category      : Electronics");
        System.out.println("Product ID    : " + getProductID());
        System.out.println("Name          : " + getName());
        System.out.println("Brand         : " + brand);
        System.out.println("Warranty      : " + warrantyMonths + " month(s)");
        System.out.printf("Base Price    : RM%.2f%n", getBasePrice());
        System.out.printf("Final Price   : RM%.2f (5%% promo + warranty fee)%n", calculatePrice());
        System.out.println("In Stock      : " + getStockQuantity());
        System.out.println("--------------------------------------------------");
	}
	
	public String getCategory() {
		return "Electronics";
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		if (brand == null || brand.trim().isEmpty()) {
            throw new IllegalArgumentException("Brand cannot be empty.");
        }
        this.brand = brand.trim();
	}

	public int getWarrantyMonths() {
		return warrantyMonths;
	}

	public void setWarrantyMonths(int warrantyMonths) {
		if (warrantyMonths < 0) {
            throw new IllegalArgumentException("Warranty months cannot be negative.");
        }
        this.warrantyMonths = warrantyMonths;
    }
}
	
	
	


