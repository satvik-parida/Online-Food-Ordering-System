import java.util.ArrayList;

public class FoodOrder {
    private int orderId;
    private ArrayList<FoodItem> items;
    private double total = 0;

    public FoodOrder(int orderId, ArrayList<FoodItem> cart) {
        this.orderId = orderId;
        this.items = new ArrayList<>(cart);          // copy, so clearing the cart is safe
        for (FoodItem f : items) total += f.getPrice();
    }

    public int getOrderId() { return orderId; }
    public ArrayList<FoodItem> getItems() { return items; }
    public double getTotal() { return total; }
}
