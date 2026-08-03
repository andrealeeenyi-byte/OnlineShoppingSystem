package cart;

import java.util.List;
import java.util.ArrayList;

import users.Customer;

public class OrderHistory {
	private List<Order> orders;
	
	public OrderHistory() {
		this.orders = new ArrayList<>();
	}
	
	public void addOrder(Order order) {
		if (order == null) {
			throw new IllegalArgumentException("Cannot add a null order.");
		}
		orders.add(order);
	}
	
	public List<Order> getOrdersByCustomer(Customer customer) {
		List<Order> result = new ArrayList<>();
		for (Order order : orders) {
			if (order.getCustomer().getUserID().equals(customer.getUserID())) {
				result.add(order);
			}
		}
		return result;
	}
	
	public Order findOrderById(String orderID) {
		for (Order order : orders) {
			if (order.getOrderID().equalsIgnoreCase(orderID)) {
				return order;
			}
		}
		return null;
	}
	
	public void displayHistory(Customer customer) {
		List<Order> customerOrders = getOrdersByCustomer(customer);
		System.out.println("\n=============== ORDER HISTORY ===============");
        System.out.println("Customer: " + customer.getUsername());
        if (customerOrders.isEmpty()) {
            System.out.println("No previous orders found.");
            System.out.println("=============================================");
            return;
        }
        System.out.printf("%-10s %-18s %-12s %-11s %s%n", "Order ID", "Date", "Status", "Items", "Total");
        System.out.println("---------------------------------------------");
        double grandTotal = 0.0;
        for (Order order : customerOrders) {
            System.out.println(order.getSummary());
            grandTotal += order.getTotalAmount();
        }
        System.out.println("---------------------------------------------");
        System.out.printf("Total orders: %d      Lifetime spend: RM%.2f%n",
                customerOrders.size(), grandTotal);
        System.out.println("=============================================");
    }
 
    public List<Order> getAllOrders() {
        return new ArrayList<>(orders);
    }
} 

