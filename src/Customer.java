public class Customer {
    private String id;
    private String name;
    private String phone;
    private int loyaltyPoints;

    public Customer(String id, String name, String phone, int loyaltyPoints) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.loyaltyPoints = loyaltyPoints;
    }

    @Override
    public String toString() {
        return String.join(",", id, name, phone, String.valueOf(loyaltyPoints));
    }

    public void registerForLoyaltyProgram() {
        this.loyaltyPoints = 0;
        System.out.println("Registered for loyalty program. Current points: " + loyaltyPoints);
    }

    public void addLoyaltyPoints(int points) {
        this.loyaltyPoints += points;
        System.out.println("Added " + points + " loyalty points. Total: " + loyaltyPoints);
    }
        public void viewLoyaltyPoints() {
        System.out.println("Your current loyalty points: " + loyaltyPoints);
        System.out.println("Equivalent discount: " + (loyaltyPoints / 10) + "%");
    }

    // Getters
    public String getId() { return id; }
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public int getLoyaltyPoints() { return loyaltyPoints; }
}