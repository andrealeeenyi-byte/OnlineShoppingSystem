//This is the class for admin to use
package products;
import exception.InvalidQuantityException;
import java.util.ArrayList;
import java.util.List;

public class Inventory {
	
	private final List<Product> products;
	
	public Inventory() {
        this.products = new ArrayList<>();
    }
	
	//Add new product 
	public void addProduct(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Cannot add a null product.");
        }
        if (findById(product.getProductID()) != null) {
            throw new IllegalArgumentException(
                    "A product with ID '" + product.getProductID() + "' already exists.");
        }
        products.add(product);
    }
	
	//Remove product
	public boolean removeProduct(String productID) {
        Product target = findById(productID);
        if (target == null) {
            return false;
        }
        products.remove(target);
        return true;
    }
	
	//Helper method to return copy of the product list
	public List<Product> getProducts() {
        return new ArrayList<>(this.products);
    }

    // Private helper method required by restock() and updateStock()
    private Product requireProduct(String productId) {
        Product target = findById(productId);
        if (target == null) {
            throw new IllegalArgumentException("Product with ID '" + productId + "' not found.");
        }
        return target;
    }
	
	//Restock (add product quantity)
	public void restock(String productID, int amount) throws InvalidQuantityException {
        Product target = requireProduct(productID);
        target.addStock(amount); 
    }
	
	//Overwrites the stock level of an existing product
	public void updateStock(String productId, int newQuantity) throws InvalidQuantityException {
        Product target = requireProduct(productId);
        target.setStockQuantity(newQuantity);
    }
	
	//Find a product using productID
	public Product findById(String productId) {
        if (productId == null) {
            return null;
        }
        for (Product p : products) {
            if (p.getProductID().equalsIgnoreCase(productId.trim())) {
                return p;
            }
        }
        return null;
    }
	
	//Search product using names
	public List<Product> searchByName(String keyword) {
	    List<Product> results = new ArrayList<>();

	    if (keyword == null || keyword.trim().isEmpty()) {
	        return results;
	    }

	    String searchText = keyword.trim().toLowerCase();

	    for (Product p : products) {
	        String productName = p.getName().toLowerCase();
	        
	        if (productName.contains(searchText)) {
	            results.add(p);
	        }
	    }

	    return results;
	}
	
	//Search products in a specific category
	public List<Product> searchByName(String keyword, String category) {
	    List<Product> results = new ArrayList<>();

	    if (category == null || category.trim().isEmpty()) {
	        return results;
	    }

	    for (Product p : searchByName(keyword)) {
	        if (p.getCategory().equalsIgnoreCase(category.trim())) {
	            results.add(p);
	        }
	    }

	    return results;
	}
	
	//Display product 
	 public void displayAll() {
	        if (products.isEmpty()) {
	            System.out.println("(Inventory is empty.)");
	            return;
	        }
	        System.out.println("===================== INVENTORY =====================");
	        for (Product p : products) {
	            System.out.println(p);
	        }
	        System.out.println("=====================================================");
	    }
	
	
}

