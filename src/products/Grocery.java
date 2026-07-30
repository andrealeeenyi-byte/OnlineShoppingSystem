package products;

public class Grocery extends Product{
	
	private int daysUntilExpiry;
	private boolean refrigerated;
	
	public Grocery(String productId, String name, double basePrice, int stockQuantity, int daysUntilExpiry, boolean refrigerated) {
		super(productId, name, basePrice, stockQuantity);
		setDaysUntilExpiry(daysUntilExpiry);
		this.refrigerated = refrigerated;
	}
	
	private double getExpiryDiscountRate() {
        if (daysUntilExpiry <= 2) {
            return 0.40;
        } else if (daysUntilExpiry <= 5) {
            return 0.25;
        } else if (daysUntilExpiry <= 10) {
            return 0.10;
        }
        return 0.0;
    }
	
	public double calculatePrice() {
        return getBasePrice() * (1 - getExpiryDiscountRate());
    }
	
	//Override
	public void displayDetails() {
        int discountPercent = (int) Math.round(getExpiryDiscountRate() * 100);
        System.out.println("--------------------------------------------------");
        System.out.println("Category      : Grocery");
        System.out.println("Product ID    : " + getProductID());
        System.out.println("Name          : " + getName());
        System.out.println("Expires in    : " + daysUntilExpiry + " day(s)");
        System.out.println("Refrigerated  : " + (refrigerated ? "Yes" : "No"));
        System.out.println("Expiry Discount: " + discountPercent + "%");
        System.out.printf ("Base Price    : RM%.2f%n", getBasePrice());
        System.out.printf ("Final Price   : RM%.2f%n", calculatePrice());
        System.out.println("In Stock      : " + getStockQuantity());
        System.out.println("--------------------------------------------------");
    }
	
	public String getCategory() {
        return "Grocery";
    }

	public int getDaysUntilExpiry() {
		return daysUntilExpiry;
	}

	public void setDaysUntilExpiry(int daysUntilExpiry) {
		if (daysUntilExpiry < 0) {
            throw new IllegalArgumentException("Days until expiry cannot be negative.");
        }
        this.daysUntilExpiry = daysUntilExpiry;
	}

	public boolean isRefrigerated() {
		return refrigerated;
	}

	public void setRefrigerated(boolean refrigerated) {
		this.refrigerated = refrigerated;
	}
	
}

