package week6;

import java.util.*;

/** Represents a store product. */
class Product {
    private String productId, name;
    private double price;
    private int stockQuantity;

    public Product(String productId, String name, double price, int stockQuantity) {
        this.productId = productId; this.name = name; this.price = price; this.stockQuantity = stockQuantity;
    }

    public String getName() { return name; }
    public double getPrice() { return price; }
    /** Shows product details. */
    public void getDetails() { System.out.println(name + " | Rs." + price + " | Stock: " + stockQuantity); }
    /** Checks stock availability. */
    public boolean checkAvailability() { return stockQuantity > 0; }
}

/** Holds products and quantities for a customer. */
class ShoppingCart {
    private Map<Product, Integer> cartItems = new HashMap<>();
    private double totalPrice;

    /** Adds product to cart. */
    public void addProduct(Product p, int qty) {
        if (p.checkAvailability()) {
            cartItems.put(p, cartItems.getOrDefault(p, 0) + qty);
        }
    }
    /** Removes product from cart. */
    public void removeProduct(Product p) { cartItems.remove(p); }
    /** Calculates total price. */
    public double calculateTotalPrice() {
        totalPrice = 0;
        for (Map.Entry<Product, Integer> e : cartItems.entrySet())
            totalPrice += e.getKey().getPrice() * e.getValue();
        return totalPrice;
    }
    /** Displays cart items. */
    public void viewCartItems() {
        for (Map.Entry<Product, Integer> e : cartItems.entrySet())
            System.out.println(e.getKey().getName() + " x" + e.getValue());
        System.out.println("Total: Rs." + calculateTotalPrice());
    }
}

/** E-commerce customer. */
class Customer {
    private String customerId, name, email, password;
    private ShoppingCart cart = new ShoppingCart();
    private List<Product> products = new ArrayList<>();

    public Customer(String customerId, String name, String email, String password) {
        this.customerId = customerId; this.name = name; this.email = email; this.password = password;
    }

    /** Registers customer. */
    public void register() { System.out.println("Registered: " + name); }
    /** Logs in customer. */
    public void login() { System.out.println("Logged in: " + email); }
    /** Shows all products. */
    public void viewProducts() { for (Product p : products) p.getDetails(); }
    /** Adds product to cart. */
    public void addToCart(Product p, int qty) { cart.addProduct(p, qty); }
    /** Completes checkout. */
    public void checkout() { System.out.println("Checked out. Total: Rs." + cart.calculateTotalPrice()); }
    public void addStoreProduct(Product p) { products.add(p); }
    public ShoppingCart getCart() { return cart; }
}

/** Test runner for E-Commerce Shopping Cart System. */
public class ECommerceSystem {
    public static void main(String[] args) {
        Product p1 = new Product("1", "Laptop", 90000, 5);
        Product p2 = new Product("2", "Mouse", 1500, 10);

        Customer c = new Customer("C1", "Arnav", "a@mail.com", "123");
        c.addStoreProduct(p1);
        c.addStoreProduct(p2);

        c.register();
        c.login();
        c.viewProducts();
        c.addToCart(p1, 1);
        c.addToCart(p2, 2);
        c.getCart().viewCartItems();
        c.checkout();
    }
}