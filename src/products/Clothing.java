package products;

public class Clothing extends Product {
	
	private static final double SALE_DISCOUNT_RATE = 0.20;
	private String size;
	private String material;
	private boolean onSale;

	public Clothing(String productID, String name, double basePrice, int stockQuantity, String size, String material, boolean onSale) {
		super(productID, name, basePrice, stockQuantity);
		setSize(size);
		setMaterial(material);
		this.onSale = onSale; //impossible to be empty or null, no validation needed
	}
	
	//Override
	public double calculatePrice() {
		if(onSale) {
			return getBasePrice() * (1-SALE_DISCOUNT_RATE);
		}
		return getBasePrice();
	}
	
	public void displayDetails() {
        System.out.println("--------------------------------------------------");
        System.out.println("Category      : Clothing");
        System.out.println("Product ID    : " + getProductID());
        System.out.println("Name          : " + getName());
        System.out.println("Size          : " + size);
        System.out.println("Material      : " + material);
        System.out.println("On Sale       : " + (onSale ? "Yes (20% off)" : "No"));
        System.out.printf ("Base Price    : RM%.2f%n", getBasePrice());
        System.out.printf ("Final Price   : RM%.2f%n", calculatePrice());
        System.out.println("In Stock      : " + getStockQuantity());
        System.out.println("--------------------------------------------------");
    }
	
	public String getCategory() {
        return "Clothing";
    }

	public String getSize() {
		return size;
	}

	public void setSize(String size) {
		if (size == null || size.trim().isEmpty()) {
            throw new IllegalArgumentException("Size cannot be empty.");
        }
        this.size = size.trim().toUpperCase();
	}

	public String getMaterial() {
		return material;
	}

	public void setMaterial(String material) {
		if (material == null || material.trim().isEmpty()) {
            throw new IllegalArgumentException("Material cannot be empty.");
        }
        this.material = material.trim();
	}

	public boolean isOnSale() {
		return onSale;
	}

	public void setOnSale(boolean onSale) {
		this.onSale = onSale;
	}
	
}

