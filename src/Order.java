
public class Order {
    private String orderId;
    private String customerId;
    private String mealId;
    private int quantity;

    public Order(String orderId, String customerId, String mealId, int quantity) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.mealId = mealId;
        this.quantity = quantity;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getMealId() {
        return mealId;
    }

    public int getQuantity() {
        return quantity;
    }

    @Override
    public String toString() {
        return String.join(",", orderId, customerId, mealId, String.valueOf(quantity));
    }
}
