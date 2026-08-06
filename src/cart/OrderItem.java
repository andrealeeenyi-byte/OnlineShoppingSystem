package cart;

import exception.InvalidQuantityException;
import products.Product;

public class OrderItem {
	private Product product;
	private int quantity;
	private double unitPrice;
	
	public OrderItem(Product product, int quantity) throws InvalidQuantityException {
		if (product == null) {
			throw new IllegalArgumentException("Product cannot be null.");
		}
		if (quantity <= 0) {
			throw new InvalidQuantityException("Quantity must be greater than 0.");
		}
		this.product = product;
		this.quantity = quantity;
		this.unitPrice = product.calculatePrice();
	}
	
	public OrderItem(OrderItem other) {
		this.product = other.product;
		this.quantity = other.quantity;
		this.unitPrice = other.unitPrice;
	}
	
	public double getSubtotal() {
		return unitPrice*quantity;
	}
	
	public Product getProduct() {
		return product;
	}
	
	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) throws InvalidQuantityException{
		if (quantity <= 0) {
			throw new InvalidQuantityException("Quantity must be greater than 0.");
		}
		this.quantity = quantity;
	}

	public void increaseQuantity(int amount) throws InvalidQuantityException {
		if (amount <= 0) {
			throw new InvalidQuantityException("Quantity to add must be greater than 0.");
		}
		this.quantity += amount;
	}

	public double getUnitPrice() {
		return unitPrice;
	}
	
	@Override
	public String toString() {
		return String.format("%-10s %-20s RM%-9.2f x%-4d RM%.2f",
				product.getProductID(),
				product.getName(),
				unitPrice,
				quantity,
				getSubtotal());
	}
}
