import java.util.*;

public class FoodOrderingSystem {
    private ArrayList<FoodItem> menu = new ArrayList<>();
    private ArrayList<FoodItem> cart = new ArrayList<>();
    private Stack<FoodItem> actionStack = new Stack<>();     // undo
    private Queue<FoodOrder> orderQueue = new LinkedList<>(); // pending, FIFO
    private Stack<FoodOrder> history = new Stack<>();        // processed
    private int nextOrderId = 1;

    public void addMenuItem(FoodItem item) { menu.add(item); }
    public int pendingOrders() { return orderQueue.size(); }

    public void sortMenuByPrice() {
        Collections.sort(menu, new Comparator<FoodItem>() {
            public int compare(FoodItem a, FoodItem b) { return Double.compare(a.getPrice(), b.getPrice()); }
        });
    }

    public void sortMenuByName() {
        Collections.sort(menu, new Comparator<FoodItem>() {
            public int compare(FoodItem a, FoodItem b) { return a.getName().compareToIgnoreCase(b.getName()); }
        });
    }

    public void displayMenu() {
        for (int i = 0; i < menu.size(); i++) System.out.println((i + 1) + ". " + menu.get(i));
    }

    public void addToCart(int index) {
        if (index < 0 || index >= menu.size()) { System.out.println("Invalid menu selection."); return; }
        FoodItem item = menu.get(index);
        cart.add(item);
        actionStack.push(item);
        System.out.println("Added: " + item.getName());
    }

    public void undoLastAddition() {
        if (actionStack.isEmpty()) { System.out.println("Nothing to undo."); return; }
        FoodItem last = actionStack.pop();
        cart.remove(last);
        System.out.println("Removed latest addition: " + last.getName());
    }

    public void displayCart() {
        if (cart.isEmpty()) { System.out.println("Cart is empty."); return; }
        double total = 0;
        for (FoodItem item : cart) { System.out.println("  - " + item); total += item.getPrice(); }
        System.out.printf("  Cart total: Rs. %.2f%n", total);
    }

    public void placeOrder() {
        if (cart.isEmpty()) { System.out.println("Cart is empty. Add items before placing an order."); return; }
        FoodOrder order = new FoodOrder(nextOrderId++, cart);
        orderQueue.add(order);
        cart.clear();
        actionStack.clear();
        System.out.printf("Order #%d placed. Total: Rs. %.2f%n", order.getOrderId(), order.getTotal());
    }

    public void processNextOrder() {
        if (orderQueue.isEmpty()) { System.out.println("No pending orders."); return; }
        FoodOrder order = orderQueue.remove();
        System.out.println("Processing order #" + order.getOrderId());
        for (FoodItem item : order.getItems()) System.out.println("  - " + item);
        history.push(order);
    }

    public void displayHistory() {
        if (history.isEmpty()) { System.out.println("No processed orders yet."); return; }
        System.out.println("Order History (latest first):");
        for (int i = history.size() - 1; i >= 0; i--) {
            FoodOrder o = history.get(i);
            System.out.printf("  Order #%d - %d item(s) - Rs. %.2f%n", o.getOrderId(), o.getItems().size(), o.getTotal());
        }
    }
}
