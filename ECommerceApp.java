import java.util.ArrayList;
import java.util.Scanner;

// 1. PAYMENT METHODS (Polymorphism)
// We create a "template" called PaymentProcessor. 
// Every payment method MUST have a processPayment method.
interface PaymentProcessor {
    void processPayment(double amount);
}

class CardPayment implements PaymentProcessor {
    public void processPayment(double amount) {
        System.out.println("\n[PAYMENT] Paying ₹" + amount + " using Debit/Credit Card.");
    }
}

class UPIPayment implements PaymentProcessor {
    public void processPayment(double amount) {
        System.out.println("\n[PAYMENT] Opening UPI Apps... Paid ₹" + amount);
    }
}

class CryptoPayment implements PaymentProcessor {
    public void processPayment(double amount) {
        System.out.println("\n[PAYMENT] Transferring ₹" + amount + " via Bitcoin Wallet.");
    }
}

// 2. PRODUCT CLASS
class Product {
    String name;
    double price;

    Product(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

// 3. MAIN APP
public class ECommerceApp {
    public static void main(String[] args) {
        // Scanner is used to take input from your keyboard
        Scanner sc = new Scanner(System.in);
        
        // This list acts as our Shopping Cart (Composition)
        ArrayList<Product> cart = new ArrayList<>();

        System.out.println("--- WELCOME TO DESI STORE ---");

        // STEP 1: ADDING ITEMS
        while (true) {
            System.out.print("Enter item name (or type 'exit' to pay): ");
            String itemName = sc.nextLine();

            if (itemName.equalsIgnoreCase("exit")) {
                break;
            }

            System.out.print("Enter price for " + itemName + " (in ₹): ");
            double itemPrice = Double.parseDouble(sc.nextLine());

            // Create a new Product and put it in the cart
            cart.add(new Product(itemName, itemPrice));
            System.out.println("Added " + itemName + " to cart!");
        }

        // Check if cart is empty
        if (cart.isEmpty()) {
            System.out.println("Your cart is empty. See you next time!");
            return;
        }

        // STEP 2: CALCULATE TOTAL
        double subtotal = 0;
        for (Product p : cart) {
            subtotal += p.price;
        }

        System.out.println("\nYour Subtotal: ₹" + subtotal);

        // STEP 3: APPLY DISCOUNT
        System.out.print("Do you have a coupon? (yes/no): ");
        String hasCoupon = sc.nextLine();
        double finalTotal = subtotal;

        if (hasCoupon.equalsIgnoreCase("yes")) {
            finalTotal = subtotal * 0.90; // 10% discount
            System.out.println("Coupon Applied! 10% discount given.");
        }

        System.out.println("Final Amount to Pay: ₹" + finalTotal);

        // STEP 4: CHOOSE PAYMENT (Polymorphism in action)
        System.out.println("\nHow would you like to pay?");
        System.out.println("1. Card\n2. UPI\n3. Crypto");
        System.out.print("Select (1-3): ");
        int choice = Integer.parseInt(sc.nextLine());

        PaymentProcessor myPayment;

        // Depending on user choice, "myPayment" becomes a different object
        if (choice == 1) {
            myPayment = new CardPayment();
        } else if (choice == 2) {
            myPayment = new UPIPayment();
        } else {
            myPayment = new CryptoPayment();
        }

        // This one line works for ANY payment method you chose above!
        myPayment.processPayment(finalTotal);

        System.out.println("\n--- THANK YOU FOR SHOPPING! ---");
        sc.close();
    }
}