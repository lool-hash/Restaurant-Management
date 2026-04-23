public class Meal {
    private String id;
    private String name;
    private double price;

    public Meal(String id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    // Getters
    public String getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }

    @Override
    public String toString() {
        return String.join(",", id, name, String.valueOf(price));
}
}