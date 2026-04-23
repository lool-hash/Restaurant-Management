import java.util.List;
import java.util.Scanner;

public class Employee extends User {
    private String job;

    public Employee(String id, String password, String name, String job) {
        super(id, "", password, name); // نترك username فارغاً
        this.job = job;
    }

    public String getJob() {
        return job;
    }

    public void setJob(String job) {
        this.job = job;
    }

    public void addCustomer(Customer customer) {
        String data = customer.toString();  // استخدام toString() الجديدة
        FileHandler.writeToFile("data/customers.txt", data);
        System.out.println("Customer added successfully.");
    }

    public void createOrder(Order order) {
        String data = order.getOrderId() + "," + order.getCustomerId() + "," + order.getMealId() + "," + order.getQuantity();
        FileHandler.writeToFile("data/orders.txt", data);
        System.out.println("Order created successfully.");
        
        updateLoyaltyPoints(order.getCustomerId(), order.getQuantity());
    }

    private void updateLoyaltyPoints(String customerId, int quantity) {
        List<String> customers = FileHandler.readFromFile("data/customers.txt");
        for (int i = 0; i < customers.size(); i++) {
            String[] parts = customers.get(i).split(",");
            if (parts[0].equals(customerId)) {
                int currentPoints = Integer.parseInt(parts[3]);
                int newPoints = currentPoints + (quantity * 5); // 5 نقاط لكل عنصر
                
                Customer updatedCust = new Customer(parts[0], parts[1], parts[2], newPoints);
                customers.set(i, updatedCust.toString());
                FileHandler.overwriteFile("data/customers.txt", customers);
                
                // التحقق من الهدايا
                checkForGifts(customerId, newPoints);
                break;
            }
        }
    }
        public void cancelOrder(String orderId) {
        List<String> orders = FileHandler.readFromFile("data/orders.txt");
        boolean removed = orders.removeIf(order -> order.startsWith(orderId + ","));
        
        if (removed) {
            FileHandler.overwriteFile("data/orders.txt", orders);
            System.out.println("Order cancelled successfully!");
        } else {
            System.out.println("Order not found!");
        }
    }


    @Override
    public String toString() {
        return String.join(",", getId(), getPassword(), getName(), job);
    }

    
public void deleteCustomer(String customerId) {
    List<String> customers = FileHandler.readFromFile("data/customers.txt");
    boolean removed = customers.removeIf(cust -> cust.startsWith(customerId + ","));
    
    if (removed) {
        FileHandler.overwriteFile("data/customers.txt", customers);
        System.out.println("Customer deleted successfully!");
    } else {
        System.out.println("Customer not found!");
    }
}

public void updateCustomer(Scanner scanner, String customerId) {
    List<String> customers = FileHandler.readFromFile("data/customers.txt");
    boolean found = false;
    
    for (int i = 0; i < customers.size(); i++) {
        String[] parts = customers.get(i).split(",");
        if (parts[0].equals(customerId)) {
            System.out.println("Current customer data: " + customers.get(i));
            
            System.out.print("Enter new name (leave empty to keep current): ");
            String name = scanner.nextLine();
            if (name.isEmpty()) name = parts[1];
            
            System.out.print("Enter new phone (leave empty to keep current): ");
            String phone = scanner.nextLine();
            if (phone.isEmpty()) phone = parts[2];
            
            System.out.print("Enter new loyalty points (leave empty to keep current): ");
            String pointsStr = scanner.nextLine();
            int points = pointsStr.isEmpty() ? Integer.parseInt(parts[3]) : Integer.parseInt(pointsStr);
            
            Customer updatedCust = new Customer(customerId, name, phone, points);
            customers.set(i, updatedCust.toString());
            found = true;
            break;
        }
    }
    
    if (found) {
        FileHandler.overwriteFile("data/customers.txt", customers);
        System.out.println("Customer updated successfully!");
    } else {
        System.out.println("Customer not found!");
    }
}

public void listCustomers() {
    List<String> customers = FileHandler.readFromFile("data/customers.txt");
    System.out.println("\nCustomer List:");
    System.out.println("ID\tName\tPhone\tLoyalty Points");
    for (String custData : customers) {
        String[] parts = custData.split(",");
        if (parts.length >= 4) {
            System.out.printf("%s\t%s\t%s\t%s%n", parts[0], parts[1], parts[2], parts[3]);
        }
    }
}

    public void searchCustomers(String searchTerm) {
        List<String> customers = FileHandler.readFromFile("data/customers.txt");
        System.out.println("\nSearch Results:");
        System.out.println("ID\tName\tPhone\tPoints");
        
        for (String custData : customers) {
            String[] parts = custData.split(",");
            if (parts.length >= 4 && 
                (parts[0].contains(searchTerm) || 
                parts[1].contains(searchTerm) || 
                parts[2].contains(searchTerm))) {
                System.out.printf("%s\t%s\t%s\t%s%n", 
                    parts[0], parts[1], parts[2], parts[3]);
            }
        }
    }
    // public class Employee extends User {
    // ... الكود الحالي ...

    // إنشاء فاتورة
    public void generateBill(String orderId) {
        List<String> orders = FileHandler.readFromFile("data/orders.txt");
        List<String> meals = FileHandler.readFromFile("data/meals.txt");
        
        for (String orderData : orders) {
            String[] orderParts = orderData.split(",");
            if (orderParts[0].equals(orderId)) {
                String mealId = orderParts[2];
                int quantity = Integer.parseInt(orderParts[3]);
                
                for (String mealData : meals) {
                    String[] mealParts = mealData.split(",");
                    if (mealParts[0].equals(mealId)) {
                        double price = Double.parseDouble(mealParts[2]);
                        double total = price * quantity;
                        
                        System.out.println("\n=== Bill ===");
                        System.out.println("Order ID: " + orderId);
                        System.out.println("Meal: " + mealParts[1]);
                        System.out.println("Price: " + price);
                        System.out.println("Quantity: " + quantity);
                        System.out.println("Total: " + total);
                        return;
                    }
                }
            }
        }
        System.out.println("Order not found!");
    
}

    private void checkForGifts(String customerId, int points) {
        if (points >= 100) { // إذا وصلت النقاط إلى 100
            Notification.sendGiftNotification(customerId, 
                "Congratulations! You've earned a free dessert for reaching 100 points!");
            
            // إعادة تعيين النقاط بعد منح الهدية
            List<String> customers = FileHandler.readFromFile("data/customers.txt");
            for (int i = 0; i < customers.size(); i++) {
                String[] parts = customers.get(i).split(",");
                if (parts[0].equals(customerId)) {
                    Customer updatedCust = new Customer(parts[0], parts[1], parts[2], points - 100);
                    customers.set(i, updatedCust.toString());
                    FileHandler.overwriteFile("data/customers.txt", customers);
                    break;
                }
            }
        }
    }

public void sendOfferNotification(String message) {
    List<String> customers = FileHandler.readFromFile("data/customers.txt");
    for (String custData : customers) {
        String[] parts = custData.split(",");
        if (parts.length >= 4) {
            Notification.sendOfferNotification(parts[0], message);
        }
    }
    System.out.println("Offer notifications sent to all customers!");
}

}