import java.util.*;

class Product {
    int id;
    String name;
    double price;

    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }
}

class CartItem {
    Product product;
    int quantity;

    CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }
}

public class ECommerceApp {

    static ArrayList<Product> products = new ArrayList<>();
    static ArrayList<CartItem> cart = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // Add sample products
        products.add(new Product(1, "Laptop", 60000));
        products.add(new Product(2, "Mobile", 20000));
        products.add(new Product(3, "Headphones", 2000));
        products.add(new Product(4, "Keyboard", 1500));

        int choice;

        do {
            System.out.println("\n===== E-Commerce Menu =====");
            System.out.println("1. View Products");
            System.out.println("2. Add to Cart");
            System.out.println("3. View Cart");
            System.out.println("4. Checkout");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    viewProducts();
                    break;

                case 2:
                    addToCart();
                    break;

                case 3:
                    viewCart();
                    break;

                case 4:
                    checkout();
                    break;

                case 5:
                    System.out.println("Thank you for shopping!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);
    }

    // View all products
    static void viewProducts() {
        System.out.println("\n--- Product List ---");
        for (Product p : products) {
            System.out.println(p.id + ". " + p.name + " - ₹" + p.price);
        }
    }

    // Add product to cart
    static void addToCart() {
        viewProducts();
        System.out.print("Enter Product ID: ");
        int pid = sc.nextInt();

        Product selected = null;

        for (Product p : products) {
            if (p.id == pid) {
                selected = p;
                break;
            }
        }

        if (selected == null) {
            System.out.println("Product not found!");
            return;
        }

        System.out.print("Enter Quantity: ");
        int qty = sc.nextInt();

        cart.add(new CartItem(selected, qty));
        System.out.println("Item added to cart!");
    }

    // View cart
    static void viewCart() {
        if (cart.isEmpty()) {
            System.out.println("Cart is empty!");
            return;
        }

        System.out.println("\n--- Your Cart ---");
        for (CartItem item : cart) {
            System.out.println(item.product.name +
                    " | Qty: " + item.quantity +
                    " | Price: ₹" + item.product.price);
        }
    }

    // Checkout and bill generation
    static void checkout() {
        if (cart.isEmpty()) {
            System.out.println("Cart is empty!");
            return;
        }

        double total = 0;

        System.out.println("\n===== BILL =====");
        for (CartItem item : cart) {
            double cost = item.product.price * item.quantity;
            System.out.println(item.product.name +
                    " x " + item.quantity +
                    " = ₹" + cost);
            total += cost;
        }

        System.out.println("---------------------");
        System.out.println("Total Amount: ₹" + total);
        System.out.println("Thank you for shopping!");

        cart.clear();
    }
}