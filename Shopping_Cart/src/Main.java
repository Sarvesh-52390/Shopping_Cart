import java.util.*;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static ProductDAO productDAO = new ProductDAO();
    static CartDAO cartDAO = new CartDAO();
    static OrderDAO orderDAO = new OrderDAO();

    public static void main(String[] args) {
        System.out.println("=== Shopping Cart Management System ===");

        while (true) {
            System.out.println("\n1. Admin\n2. Customer\n3. Exit");
            System.out.print("Choose: ");
            String c = sc.nextLine();

            try {
                switch (c) {
                    case "1": adminMenu(); break;
                    case "2": customerMenu(); break;
                    case "3": System.exit(0);
                    default: System.out.println("Invalid option");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }

    static void adminMenu() throws Exception {
        while (true) {
            System.out.println("\n--- Admin Menu ---");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Back");
            System.out.print("Choose: ");

            String c = sc.nextLine();
            if (c.equals("1")) {
                System.out.print("Product name: "); String name = sc.nextLine();
                System.out.print("Price: "); double price = Double.parseDouble(sc.nextLine());
                System.out.print("Stock: "); int stock = Integer.parseInt(sc.nextLine());
                productDAO.addProduct(name, price, stock);
                System.out.println("Product added.");
            } else if (c.equals("2")) {
                List<Product> pro = productDAO.getAllProducts();
                for (Product p : pro) {
                    System.out.println(p.id + ") " + p.name + " - Rs." + p.price + " | Stock: " + p.stock);
                }
            } else if (c.equals("3")) return;
            else System.out.println("Invalid.");
        }
    }

    static void customerMenu() throws Exception {
        System.out.print("\nEnter your email: ");
        String email = sc.nextLine();

        while (true) {
            System.out.println("\n--- Customer Menu ---");
            System.out.println("1. View Products");
            System.out.println("2. Add to Cart");
            System.out.println("3. View Cart");
            System.out.println("4. Place Order");
            System.out.println("5. Back");
            System.out.print("Choose: ");

            String c = sc.nextLine();
            if (c.equals("1")) {
                List<Product> products = productDAO.getAllProducts();
                for (Product p : products)
                    System.out.println(p.id + ") " + p.name + " - Rs." + p.price + " | Stock:" + p.stock);

            } else if (c.equals("2")) {
                System.out.print("Product ID: "); int pid = Integer.parseInt(sc.nextLine());
                System.out.print("Quantity: "); int qty = Integer.parseInt(sc.nextLine());
                cartDAO.addToCart(email, pid, qty);
                System.out.println("Added to cart!");

            } else if (c.equals("3")) {
                List<CartItem> cart = cartDAO.getCart(email);
                System.out.println("Your Cart:");
                for (CartItem it : cart)
                    System.out.println(it.cartId + ") Product " + it.productId + " qty=" + it.quantity);

            } else if (c.equals("4")) {
                List<CartItem> cart = cartDAO.getCart(email);
                if (cart.isEmpty()) {
                    System.out.println("Cart is empty!");
                    continue;
                }
                int orderId = orderDAO.placeOrder(email);
                for (CartItem it : cart) {
                    orderDAO.addOrderItem(orderId, it.productId, it.quantity);
                    productDAO.reduceStock(it.productId, it.quantity);
                }
                cartDAO.clearCart(email);
                System.out.println("Order placed! Order ID: " + orderId);

            } else if (c.equals("5")) return;
            else System.out.println("Invalid.");
        }
    }
}
