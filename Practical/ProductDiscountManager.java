import java.util.HashMap;
import java.util.Map;

class ProductNotFoundException extends Exception {
    public ProductNotFoundException(String message) {
        super(message);
    }
}

public class ProductDiscountManager {
    private Map<String, Double> products;
    public ProductDiscountManager() {
        products = new HashMap<>();
    }

    public void addProduct(String productId, double price) {
        products.put(productId, price);
    }

    public void applyDiscount(String productId, double discountPercentage) 
            throws ProductNotFoundException {
        if (discountPercentage < 0 || discountPercentage > 100) {
            throw new IllegalArgumentException("Discount must be between 0 and 100.");
        }
        if (!products.containsKey(productId)) {
            throw new ProductNotFoundException("Product ID " + productId + " not found.");
        }
        double oldPrice = products.get(productId);
        double newPrice = oldPrice - oldPrice * (discountPercentage / 100);
        products.put(productId, newPrice);
        System.out.println("Discount applied. New price of " + productId + " = " + newPrice);
    }

    public void displayProducts() {
        if (products.isEmpty()) {
            System.out.println("No products available.");
        } else {
            for (Map.Entry<String, Double> entry : products.entrySet()) {
                System.out.println("ID: " + entry.getKey() + ", Price: " + entry.getValue());
            }
        }
    }

    public static void main(String[] args) {
        ProductDiscountManager manager = new ProductDiscountManager();
        manager.addProduct("P101", 500.0);
        manager.addProduct("P102", 1200.0);
        manager.addProduct("P103", 750.0);

        manager.displayProducts();

        try {
            manager.applyDiscount("P101", 20);
            manager.applyDiscount("P105", 10);
        } catch (ProductNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid Discount: " + e.getMessage());
        }

        try {
            manager.applyDiscount("P102", -5);
        } catch (ProductNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid Discount: " + e.getMessage());
        }

        manager.displayProducts();
    }
}