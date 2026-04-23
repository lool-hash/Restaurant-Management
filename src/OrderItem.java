public class OrderItem {
    private String mealId;
    private String mealName;
    private double price;
    private int quantity;

    public OrderItem(String mealId, String mealName, double price, int quantity) {
        this.mealId = mealId;
        this.mealName = mealName;
        this.price = price;
        this.quantity = quantity;
    }

    public double getSubtotal() {
        return price * quantity;
    }

    // Getters
    public String getMealId() { return mealId; }
    public String getMealName() { return mealName; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }
}