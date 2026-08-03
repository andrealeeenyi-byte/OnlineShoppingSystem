package cart;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import exception.InvalidQuantityException;
import users.Customer;

public class Order {
	
	public enum OrderStatus {
		PENDING, PAID, SIPPED, DELIOVERED, CANCELLED
	}
	
	private static int orderCounter = 1000;
	
	private String orderID;
	private Customer customer;
	private List<OrderItem> items;
	private LocalDateTime orderDate;
	private OrderStatus status;
	private double totalAmount;
	
	public Order(Customer customer, Cart cart) {
		if (cart == null || cart.isEmpty()) {
			throw new IllegalArgumentException("Cannot create an order from an empty cart.");
		}
		this.orderID = "ORD" + (++orderCounter);
		this.customer = customer;
		this.orderDate = LocalDateTime.now();
		this.status = OrderStatus.PENDING;
		
		this.items = new ArrayList<>();
		for(OrderItem cartItem : cart.getItems()) {
			this.items.add(new OrderItem(cartItem));
		}
		
		this.totalAmount = calculateTotal();
	}
	
	public double calculateTotal() {
		double total = 0.0;
		for (OrderItem item : items) {
			total += item.getSubtotal();
		}
		return total;
	}
	
	public void confirmOrder() throws InvalidQuantityException {
		if (status != OrderStatus.PENDING) {
			throw new IllegalStateException("Order " + orderID + " is already " + status + ".");
		}
		for (OrderItem item : items) {
			item.getProduct().reduceStock(item.getQuantity());
		}
		this.status = OrderStatus.PAID;
	}
	
	public void cancelOrder() {
		if (status == OrderStatus.PENDING) {
			this.status = OrderStatus.CANCELLED;
			System.out.println("Order " + orderID + " has been calcelled.");
		} else {
			System.out.println("Order " + orderID + " cannot be cancelled (status: " + status + ").");
		}
	}
	
	public void displayOrder() {
		DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
		System.out.println("\n============== ORDER DETAILS ==============");
        System.out.println("Order ID : " + orderID);
        System.out.println("Customer : " + customer.getUsername() + " (" + customer.getUserID() + ")");
        System.out.println("Date     : " + orderDate.format(fmt));
        System.out.println("Status   : " + status);
        System.out.println("-------------------------------------------");
        System.out.printf("%-4s %-10s %-20s %-11s %-5s %s%n", "No.", "ID", "Product", "Price", "Qty", "Subtotal");
        int no = 1;
        for (OrderItem item : items) {
        	System.out.printf("%-4d %s%n", no++, item.toString());
        }
        System.out.println("-------------------------------------------");
        System.out.printf("%42s RM%.2f%n", "TOTAL:", totalAmount);
        System.out.println("===========================================");
	}

	public String getSummary() {
		DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
		return String.format("%-10s %-18s %-12s %d item(s)   RM%.2f", orderID, orderDate.format(fmt), status, items.size(), totalAmount);
	}
	
	public String getOrderID() {
		return orderID;
	}

	public Customer getCustomer() {
		return customer;
	}

	public List<OrderItem> getItems() {
		return new ArrayList<>(items);
	}
	
	public LocalDateTime getOrderDate() {
		return orderDate;
	}

	public OrderStatus getStatus() {
		return status;
	}

	public void setStatus(OrderStatus status) {
		this.status = status;
	}

	public double getTotalAmount() {
		return totalAmount;
	}

	@Override
	public String toString() {
		return getSummary();
	}	
}
