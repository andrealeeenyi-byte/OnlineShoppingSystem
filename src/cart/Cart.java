package cart;

import java.util.ArrayList;
import java.util.List;

import exception.InvalidQuantityException;
import products.Product;
import users.Customer;

public class Cart {	
	private Customer owner;
	private List<OrderItem> items;
	
	public Cart(Customer owner) {
		this.owner = owner;
		this.items = new ArrayList<>();
	}
	
	public void addItem(Product product, int quantity) throws InvalidQuantityException {
		if (product == null) {
			throw new IllegalArgumentException("Product cannot be null.");
		}
		if (quantity <= 0) {
			throw new InvalidQuantityException("Quantity must be greater than 0.");
		}
		
		OrderItem existing = findItem(product.getProductID());
		int totalWanted = quantity + (existing == null ? 0 : existing.getQuantity());
		
		if (!product.isInStock(totalWanted)) {
			throw new InvalidQuantityException("Not enough stock for " + product.getName() + ". Available: " + product.getStockQuantity() + ", requested: " + totalWanted + "."); 
		}
		if (existing == null) {
			items.add(new OrderItem(product, quantity));
			System.out.println(quantity + " x " + product.getName() + " added to cart.");
		} else {
			existing.increaseQuantity(quantity);
			System.out.println("Updated " + product.getName() + " quantity to " + existing.getQuantity() + ".");
		}
	}
	
	public boolean removeItem(String productID) {
		OrderItem item = findItem(productID);
		if (item == null) {
			System.out.println("Product [" + productID + "] is not in the cart.");
			return false;
		}
		items.remove(item);
		System.out.println(item.getProduct().getName() + " removed from cart.");
		return true;
	}
	
	public void updateQuantity(String productID, int newQuantity) throws InvalidQuantityException {
		OrderItem item = findItem(productID);
		if (item == null) {
			throw new InvalidQuantityException("Product [" + productID + "] is not in the cart.");
		}
		if (newQuantity <= 0) {
			throw new InvalidQuantityException("Quantity must be greater than 0. Use remove to delete the item.");
		}
		if (!item.getProduct().isInStock(newQuantity)) {
			throw new InvalidQuantityException("Not enough stock for " + item.getProduct().getName() + ". Available: " + item.getProduct().getStockQuantity() + ".");
		}
		item.setQuantity(newQuantity);
		System.out.println("Quantity updated to " + newQuantity + ".");
	}
	
	public double calculateTotal() {
		double total = 0.0;
		for (OrderItem item : items) {
			total += item.getSubtotal();
		}
		return total;
	}
	
	public int getTotalQuantity() {
		int count = 0;
		for (OrderItem item : items) {
			count += item.getQuantity();
		}
		return count;
	}
	
	public void displayCart() {
		System.out.println("\n========== SHOPPING CART ==========");
		System.out.println("Customer: " + owner.getUsername());
		if (isEmpty()) {
			System.out.println("Your cart is empty.");
			System.out.println("===================================");
			return;
		}
		System.out.printf("%-4s %-10s %-20s %-11s %-5s %s%n", "No.", "ID", "Product", "Price", "Qty", "Subtotal");
		System.out.println("-----------------------------------------------------------");
		int no = 1; 
		for (OrderItem item : items) {
            System.out.printf("%-4d %s%n", no++, item.toString());
        }
        System.out.println("-----------------------------------------------------------");
        System.out.printf("Items: %-4d%35s RM%.2f%n", getTotalQuantity(), "TOTAL:", calculateTotal());
        System.out.println("===================================");
	}
	
	public void clear() {
		items.clear();
	}
	
	public boolean isEmpty() {
		return items.isEmpty();
	}
	
	public List<OrderItem> getItems() {
		return new ArrayList<>(items);
	}
	
	public Customer getOwner() {
		return owner;
	}
	
	private OrderItem findItem(String productID) {
		for (OrderItem item : items) {
			if (item.getProduct().getProductID().equalsIgnoreCase(productID)) {
				return item;
			}
		}
		return null;
	}
	
}
