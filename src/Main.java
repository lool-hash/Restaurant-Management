import java.util.*;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static Admin admin = new Admin("A001", "sara", "sara123", "Sara Admin");
    private static Employee currentEmployee = null;

    public static void main(String[] args) {
        FileHandler.initializeFiles();

        boolean running = true;
        while (running) {
            System.out.println("\n=== Restaurant Management System ===");
            System.out.println("1. Admin Login");
            System.out.println("2. Employee Login");
            System.out.println("3. Customer Menu");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");

            int choice = safeIntInput();
//            scanner.nextLine(); // تستهلك أي إدخال زائد

            switch (choice) {
                case 1:
                    if(authenticateAdmin()) adminMenu();
                    else System.out.println("Invalid credentials!");
                    break;
                case 2:
                    employeeLogin();
                    break;
                case 3:
                    customerMenu();
                    break;
                case 4:
                    System.out.println("Exiting program...");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }
        scanner.close();
    }

    private static int safeIntInput() {
        int input = -1;
        try {
            input = scanner.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Invalid input. Please enter a number.");
        }
        scanner.nextLine(); // consume newline
        return input;
    }

    private static boolean authenticateAdmin() {
        System.out.print("Username: ");
        String user = scanner.nextLine();
        System.out.print("Password: ");
        String pass = scanner.nextLine();
        return user.equals(admin.getUsername()) && pass.equals(admin.getPassword());
    }

private static void adminMenu() {
    boolean loggedIn = true;
    while (loggedIn) {
        System.out.println("\n--- Admin Menu ---");
        System.out.println("1. Add Employee");
        System.out.println("2. Delete Employee");
        System.out.println("3. Update Employee");
        System.out.println("4. List Employees");
        System.out.println("5. Search Employees");
        System.out.println("6. Add Meal");
        System.out.println("7. Delete Meal");
        System.out.println("8. Update Meal");
        System.out.println("9. List Meals");
        System.out.println("10. Generate Reports");
        System.out.println("11. Change Password");
        System.out.println("12. Logout");
        System.out.print("Choose option: ");

        int choice = safeIntInput();
        scanner.nextLine(); // Consume newline
        
        switch (choice) {
            case 1: addEmployee(); break;
            case 2: deleteEmployee(); break;
            case 3: updateEmployee(); break;
            case 4: admin.listEmployees(); break;
            case 5: searchEmployees(); break; // الخيار الجديد
            case 6: addMeal(); break;
            case 7: admin.deleteMeal(scanner); break;
            case 8: admin.updateMeal(scanner); break;
            case 9: listMeals(); break;
            case 10: admin.generateReport(scanner); break;
            case 11: admin.changePassword(scanner); break;
            case 12: loggedIn = false; break;
            default: System.out.println("Invalid choice!");
        }
    }
}

private static void searchEmployees() {
    System.out.print("Enter search term (ID, Name, or Job): ");
    String term = scanner.nextLine();
    admin.searchEmployees(term);
}

    private static void addEmployee() {
        System.out.print("Enter employee ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter job title: ");
        String job = scanner.nextLine();

        Employee emp = new Employee(id, password, name, job);
        admin.addEmployee(scanner); // الآن ستعمل بشكل صحيح
    }

    private static void deleteEmployee() {
        System.out.println("\n--- Delete Employee ---");
        System.out.print("Enter employee ID to delete: ");
        String id = scanner.nextLine().trim();
        
        // التحقق من وجود الموظف أولاً
        List<String> employees = FileHandler.readFromFile("data/employees.txt");
        boolean exists = employees.stream().anyMatch(emp -> emp.startsWith(id + ","));
        
        if (!exists) {
            System.out.println("Employee with ID " + id + " not found!");
            return;
        }
        
        System.out.print("Are you sure you want to delete this employee? (Y/N): ");
        String confirmation = scanner.nextLine().trim().toUpperCase();
        
        if (confirmation.equals("Y")) {
            admin.deleteEmployee(scanner); // استدعاء الدالة من Admin
            System.out.println("Employee deleted successfully!");
        } else {
            System.out.println("Deletion canceled.");
        }
    }

    private static void updateEmployee() {
        System.out.println("\n--- Update Employee ---");
        System.out.print("Enter employee ID to update: ");
        String id = scanner.nextLine().trim();
        
        // التحقق من وجود الموظف أولاً
        List<String> employees = FileHandler.readFromFile("data/employees.txt");
        boolean exists = employees.stream().anyMatch(emp -> emp.startsWith(id + ","));
        
        if (!exists) {
            System.out.println("Employee with ID " + id + " not found!");
            return;
        }
        
        admin.updateEmployee(scanner); // استدعاء الدالة من Admin
        System.out.println("Employee updated successfully!");
    }

    private static void addMeal() {
        System.out.print("Enter meal ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter meal name: ");
        String name = scanner.nextLine();
        System.out.print("Enter meal price: ");
        double price = 0;
        try {
            price = Double.parseDouble(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid price input.");
            return;
        }
        Meal meal = new Meal(id, name, price);
        admin.addMeal(meal);
    }

    private static void deleteMeal() {
        System.out.print("Enter meal ID to delete: ");
        String id = scanner.nextLine();
        // TODO: implement delete meal logic
        System.out.println("Delete meal feature not implemented yet.");
    }

    private static void updateMeal() {
        System.out.print("Enter meal ID to update: ");
        String id = scanner.nextLine();
        // TODO: implement update meal logic
        System.out.println("Update meal feature not implemented yet.");
    }

    private static void listMeals() {
        List<String> meals = FileHandler.readFromFile("data/meals.txt");
        System.out.println("\nMeal List:");
        System.out.println("ID\tName\tPrice");
        for (String mealData : meals) {
            String[] parts = mealData.split(",");
            if (parts.length >= 3) {
                System.out.printf("%s\t%s\t%s\n", parts[0], parts[1], parts[2]);
            }
        }
    }

    private static void generateReports() {
        System.out.println("Report feature not implemented yet.");
    }

    private static void employeeLogin() {
        System.out.print("Enter your employee ID: ");
        String id = scanner.nextLine();
        List<String> employees = FileHandler.readFromFile("data/employees.txt");
        for (String empData : employees) {
            String[] parts = empData.split(",");
            if (parts.length >= 4 && parts[0].equals(id)) {
                currentEmployee = new Employee(parts[0], parts[1], parts[2], parts[3]);
                employeeMenu();
                return;
            }
        }
        System.out.println("Employee not found.");
    }

private static void employeeMenu() {
    boolean loggedIn = true;
    while (loggedIn) {
        System.out.println("\n--- Employee Menu ---");
        System.out.println("1. Add Customer");
        System.out.println("2. Delete Customer");
        System.out.println("3. Update Customer");
        System.out.println("4. List Customers");
        System.out.println("5. Search Customers");
        System.out.println("6. Create Order");
        System.out.println("7. Cancel Order");
        System.out.println("8. Generate Bill");
        System.out.println("9. Send Offer Notification");
        System.out.println("10. View My Info");
        System.out.println("11. Logout");
        System.out.print("Choose option: ");

        int choice = safeIntInput();
        scanner.nextLine(); // Consume newline
        
        switch (choice) {
            case 1: addCustomer(); break;
            case 2: deleteCustomer(); break;
            case 3: updateCustomer(); break;
            case 4: currentEmployee.listCustomers(); break;
            case 5: searchCustomers(); break;
            case 6: createOrder(); break;
            case 7: cancelOrder(); break;
            case 8: generateBill(); break;
            case 9: sendOfferNotification(); break;
            case 10: viewEmployeeInfo(); break;
            case 11: loggedIn = false; break;
            default: System.out.println("Invalid choice!");
        }
    }
}

private static void searchCustomers() {
    System.out.print("Enter search term: ");
    String term = scanner.nextLine();
    currentEmployee.searchCustomers(term);
}

private static void cancelOrder() {
    System.out.print("Enter order ID to cancel: ");
    String orderId = scanner.nextLine();
    currentEmployee.cancelOrder(orderId);
}

private static void generateBill() {
    System.out.print("Enter order ID to generate bill: ");
    String orderId = scanner.nextLine();
    currentEmployee.generateBill(orderId);
}

private static void sendOfferNotification() {
    System.out.print("Enter offer message: ");
    String message = scanner.nextLine();
    currentEmployee.sendOfferNotification(message);
}


    private static void deleteCustomer() {
    System.out.print("Enter customer ID to delete: ");
    String id = scanner.nextLine();
    currentEmployee.deleteCustomer(id);
}

private static void updateCustomer() {
    System.out.print("Enter customer ID to update: ");
    String id = scanner.nextLine();
    currentEmployee.updateCustomer(scanner, id);
}

    private static void addCustomer() {
        System.out.print("Enter customer ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter phone: ");
        String phone = scanner.nextLine();
        Customer customer = new Customer(id, name, phone, 0);
        currentEmployee.addCustomer(customer);
    }

    private static void createOrder() {
        System.out.print("Enter order ID: ");
        String orderId = scanner.nextLine();
        System.out.print("Enter customer ID: ");
        String custId = scanner.nextLine();
        System.out.print("Enter meal ID: ");
        String mealId = scanner.nextLine();
        System.out.print("Enter quantity: ");
        int quantity = safeIntInput();
        if (quantity <= 0) {
            System.out.println("Quantity must be greater than zero.");
            return;
        }
        Order order = new Order(orderId, custId, mealId, quantity);
        currentEmployee.createOrder(order);
    }

    private static void viewEmployeeInfo() {
        System.out.println("\nEmployee Information:");
        System.out.println("ID: " + currentEmployee.getId());
        System.out.println("Name: " + currentEmployee.getName());
        System.out.println("Job: " + currentEmployee.getJob());
    }

    private static void customerMenu() {
        boolean running = true;
        while (running) {
            System.out.println("\n--- Customer Menu ---");
            System.out.println("1. View Menu");
            System.out.println("2. Place Order");
            System.out.println("3. View Loyalty Points");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");

            int choice = safeIntInput();
            switch (choice) {
                case 1: displayMenu(); break;
                case 2: placeOrder(); break;
                case 3: viewLoyaltyPoints(); break;
                case 4: running = false; break;
                default: System.out.println("Invalid choice!");
            }
        }
    }

    private static void displayMenu() {
        List<String> meals = FileHandler.readFromFile("data/meals.txt");
        System.out.println("\n=== Restaurant Menu ===");
        System.out.println("ID\tName\tPrice");
        for (String mealData : meals) {
            String[] parts = mealData.split(",");
            if (parts.length >= 3) {
                System.out.printf("%s\t%s\t%s\n", parts[0], parts[1], parts[2]);
            }
        }
    }

    private static void placeOrder() {
        displayMenu();
        System.out.print("Enter your customer ID: ");
        String custId = scanner.nextLine();
        System.out.print("Enter meal ID to order: ");
        String mealId = scanner.nextLine();
        System.out.print("Enter quantity: ");
        int quantity = safeIntInput();
        if (quantity <= 0) {
            System.out.println("Quantity must be greater than zero.");
            return;
        }
        String orderId = UUID.randomUUID().toString();
        Order order = new Order(orderId, custId, mealId, quantity);
        // يمكن تطوير ربط الطلب مع الموظف أو تخزين منفصل لاحقًا
        System.out.println("Order placed successfully! Order ID: " + orderId);
        FileHandler.writeToFile("data/orders.txt", order.toString());
    }

    private static void viewLoyaltyPoints() {
        System.out.print("Enter your customer ID: ");
        String custId = scanner.nextLine();
        List<String> customers = FileHandler.readFromFile("data/customers.txt");
        for (String custData : customers) {
            String[] parts = custData.split(",");
            if (parts.length >= 4 && parts[0].equals(custId)) {
                System.out.println("\nCustomer Loyalty Points:");
                System.out.println("Name: " + parts[1]);
                System.out.println("Phone: " + parts[2]);
                System.out.println("Loyalty Points: " + parts[3]);
                return;
            }
        }
        System.out.println("Customer not found!");
    }
}