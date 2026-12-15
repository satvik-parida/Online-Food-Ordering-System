public class FoodItem {
    private int id;
    private String name, category;
    private double price;

    public FoodItem(int id, String name, String category, double price) {
        this.id = id; this.name = name; this.category = category; this.price = price;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }

    public String toString() {
        return String.format("%s (%s) - Rs. %.2f", name, category, price);
    }
}
