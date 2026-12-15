import java.util.Scanner;

public class Main {
    // The first 3 items match the report's sample; the demo uses only these.
    static FoodOrderingSystem load(boolean full) {
        FoodOrderingSystem s = new FoodOrderingSystem();
        s.addMenuItem(new FoodItem(1, "Veg Burger", "Snacks", 90));
        s.addMenuItem(new FoodItem(2, "Paneer Roll", "Snacks", 120));
        s.addMenuItem(new FoodItem(3, "Masala Dosa", "South Indian", 80));
        if (full) {
            s.addMenuItem(new FoodItem(4, "Veg Biryani", "Main Course", 150));
            s.addMenuItem(new FoodItem(5, "Cold Coffee", "Beverages", 70));
            s.addMenuItem(new FoodItem(6, "Gulab Jamun", "Dessert", 50));
        }
        return s;
    }

    static void demo() {
        FoodOrderingSystem s = load(false);
        System.out.println("Menu sorted by price:");
        s.sortMenuByPrice();
        s.displayMenu();
        System.out.println();
        s.addToCart(0); s.addToCart(2); s.undoLastAddition(); s.addToCart(1);
        System.out.println();
        s.placeOrder();
        System.out.println();
        s.processNextOrder();
        System.out.println();
        s.displayHistory();
    }

    // Reads one line as a number; returns 0 (never a valid choice) if it isn't one.
    static int readInt(Scanner in, String prompt) {
        System.out.print(prompt);
        if (!in.hasNextLine()) return 0;
        try { return Integer.parseInt(in.nextLine().trim()); }
        catch (NumberFormatException e) { return 0; }
    }

    public static void main(String[] args) {
        if (args.length > 0 && args[0].equalsIgnoreCase("demo")) { demo(); return; }

        FoodOrderingSystem system = load(true);
        Scanner in = new Scanner(System.in);
        System.out.println("=== Online Food Ordering System ===");
        while (in.hasNextLine()) {
            System.out.println("\n1. View / sort menu\n2. Add item to cart\n3. Undo last addition\n4. View cart"
                    + "\n5. Place order\n6. Process next order\n7. Order history\n8. Exit");
            switch (readInt(in, "Enter choice: ")) {
                case 1:
                    int sort = readInt(in, "Sort by (1 = price, 2 = name, 0 = as is): ");
                    if (sort == 1) system.sortMenuByPrice();
                    else if (sort == 2) system.sortMenuByName();
                    system.displayMenu();
                    break;
                case 2:
                    system.displayMenu();
                    system.addToCart(readInt(in, "Menu number to add: ") - 1);
                    break;
                case 3: system.undoLastAddition(); break;
                case 4: system.displayCart(); break;
                case 5: system.placeOrder(); break;
                case 6: system.processNextOrder(); break;
                case 7: system.displayHistory(); break;
                case 8:
                    if (system.pendingOrders() > 0) System.out.println(system.pendingOrders() + " order(s) are still pending.");
                    system.displayHistory();
                    System.out.println("Thank you for using the Online Food Ordering System.");
                    return;
                default: System.out.println("Invalid choice. Enter a number from 1 to 8.");
            }
        }
    }
}
