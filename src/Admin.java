import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Admin extends User {
    public Admin(String id, String username, String password, String name) {
        super(id, username, password, name);
    }

    public void addEmployee(Scanner scanner) {
        System.out.print("Enter employee ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter job title: ");
        String job = scanner.nextLine();

        // String data = employee.toString();
        Employee employee = new Employee(id, password, name, job);
        FileHandler.writeToFile("data/employees.txt", employee.toString());
        System.out.println("Employee added successfully.");
    }

    public void listEmployees() {
        List<String> employees = FileHandler.readFromFile("data/employees.txt");
        System.out.println("\nEmployee List:");
        System.out.println("ID\tName\tJob");
        for (String empData : employees) {
            String[] parts = empData.split(",");
            if (parts.length >= 4) {
                System.out.printf("%s\t%s\t%s%n", parts[0], parts[2], parts[3]);
            }
        }
    }

    public void addMeal(Meal meal) {
        String data = meal.getId() + "," + meal.getName() + "," + meal.getPrice();
        FileHandler.writeToFile("data/meals.txt", data);
        System.out.println("Meal added successfully.");
    }

public void generateReport(Scanner scanner) {
    System.out.println("\n=== Generate Report ===");
    System.out.println("1. Customers Report");
    System.out.println("2. Employees Report");
    System.out.println("3. Back to Main Menu");
    System.out.print("Choose option: ");
    
    int choice = scanner.nextInt();
    scanner.nextLine(); // Consume newline
    
    switch (choice) {
        case 1:
            generateCustomersReport();
            break;
        case 2:
            generateEmployeesReport();
            break;
        case 3:
            System.out.println("Returning to main menu...");
            break;
        default:
            System.out.println("Invalid choice!");
    }
}

private void generateCustomersReport() {
    List<String> customers = FileHandler.readFromFile("data/customers.txt");
    System.out.println("\n=== Customers Report ===");
    System.out.println("Total Customers: " + customers.size());
    System.out.println("\nCustomer Details:");
    System.out.println("ID\tName\tPhone\tLoyalty Points");
    
    int totalLoyaltyPoints = 0;
    
    for (String customerData : customers) {
        String[] parts = customerData.split(",");
        if (parts.length >= 4) {
            System.out.printf("%s\t%s\t%s\t%s%n", 
                parts[0], parts[1], parts[2], parts[3]);
            
            try {
                totalLoyaltyPoints += Integer.parseInt(parts[3]);
            } catch (NumberFormatException e) {
                System.out.println("Warning: Invalid loyalty points for customer " + parts[0]);
            }
        }
    }
    
    System.out.println("\nTotal Loyalty Points: " + totalLoyaltyPoints);
}

private void generateEmployeesReport() {
    List<String> employees = FileHandler.readFromFile("data/employees.txt");
    System.out.println("\n=== Employees Report ===");
    System.out.println("Total Employees: " + employees.size());
    System.out.println("\nEmployee Details:");
    System.out.println("ID\tName\tJob");
    
    for (String empData : employees) {
        String[] parts = empData.split(",");
        if (parts.length >= 4) {
            System.out.printf("%s\t%s\t%s%n", 
                parts[0], parts[2], parts[3]);
        }
    }
    
    // إحصائيات إضافية حسب الوظيفة
    Map<String, Long> jobCount = employees.stream()
        .map(e -> e.split(",")[3])
        .collect(Collectors.groupingBy(job -> job, Collectors.counting()));
    
    System.out.println("\nEmployees by Job:");
    jobCount.forEach((job, count) -> 
        System.out.println(job + ": " + count + " employee(s)"));
}

    public void changePassword(Scanner scanner) {
        System.out.print("Current password: ");
        String currentPass = scanner.nextLine();

        if (!currentPass.equals(this.getPassword())) {
            System.out.println("Incorrect password!");
            return;
        }

        System.out.print("New password: ");
        String newPass = scanner.nextLine();
        this.password = newPass;
        System.out.println("Password changed successfully.");
    }

    public void updateEmployee(Scanner scanner) {
    System.out.print("Enter employee ID to update: ");
    String empId = scanner.nextLine();
    
    List<String> employees = FileHandler.readFromFile("data/employees.txt");
    boolean found = false;
    
    for (int i = 0; i < employees.size(); i++) {
        String[] parts = employees.get(i).split(",");
        if (parts[0].equals(empId)) {
            System.out.println("Current employee data: " + employees.get(i));
            
            System.out.print("Enter new password (leave empty to keep current): ");
            String password = scanner.nextLine();
            if (password.isEmpty()) password = parts[1];
            
            System.out.print("Enter new name (leave empty to keep current): ");
            String name = scanner.nextLine();
            if (name.isEmpty()) name = parts[2];
            
            System.out.print("Enter new job title (leave empty to keep current): ");
            String job = scanner.nextLine();
            if (job.isEmpty()) job = parts[3];
            
            Employee updatedEmp = new Employee(empId, password, name, job);
            employees.set(i, updatedEmp.toString());
            found = true;
            break;
        }
    }
    
    if (found) {
        FileHandler.overwriteFile("data/employees.txt", employees);
        System.out.println("Employee updated successfully!");
    } else {
        System.out.println("Employee not found!");
    }
}

public void deleteEmployee(Scanner scanner) {
    System.out.print("Enter employee ID to delete: ");
    String empId = scanner.nextLine();
    
    List<String> employees = FileHandler.readFromFile("data/employees.txt");
    boolean removed = employees.removeIf(emp -> emp.startsWith(empId + ","));
    
    if (removed) {
        FileHandler.overwriteFile("data/employees.txt", employees);
        System.out.println("Employee deleted successfully!");
    } else {
        System.out.println("Employee not found!");
    }
}

public void updateMeal(Scanner scanner) {
    System.out.print("Enter meal ID to update: ");
    String mealId = scanner.nextLine();
    
    List<String> meals = FileHandler.readFromFile("data/meals.txt");
    boolean found = false;
    
    for (int i = 0; i < meals.size(); i++) {
        String[] parts = meals.get(i).split(",");
        if (parts[0].equals(mealId)) {
            System.out.println("Current meal data: " + meals.get(i));
            
            System.out.print("Enter new name (leave empty to keep current): ");
            String name = scanner.nextLine();
            if (name.isEmpty()) name = parts[1];
            
            System.out.print("Enter new price (leave empty to keep current): ");
            String priceStr = scanner.nextLine();
            double price = priceStr.isEmpty() ? Double.parseDouble(parts[2]) : Double.parseDouble(priceStr);
            
            Meal updatedMeal = new Meal(mealId, name, price);
            meals.set(i, updatedMeal.toString());
            found = true;
            break;
        }
    }
    
    if (found) {
        FileHandler.overwriteFile("data/meals.txt", meals);
        System.out.println("Meal updated successfully!");
    } else {
        System.out.println("Meal not found!");
    }
}

public void deleteMeal(Scanner scanner) {
    System.out.print("Enter meal ID to delete: ");
    String mealId = scanner.nextLine();
    
    List<String> meals = FileHandler.readFromFile("data/meals.txt");
    boolean removed = meals.removeIf(meal -> meal.startsWith(mealId + ","));
    
    if (removed) {
        FileHandler.overwriteFile("data/meals.txt", meals);
        System.out.println("Meal deleted successfully!");
    } else {
        System.out.println("Meal not found!");
    }
}

@Override
public String toString() {
    return String.join(",", id, password, name, "Admin");
}

    public void searchEmployees(String searchTerm) {
        List<String> employees = FileHandler.readFromFile("data/employees.txt");
        System.out.println("\n=== Employee Search Results ===");
        System.out.println("ID\tName\tJob\tPassword");
        
        for (String empData : employees) {
            String[] parts = empData.split(",");
            if (parts.length >= 4 && 
                (parts[0].toLowerCase().contains(searchTerm.toLowerCase()) || 
                parts[2].toLowerCase().contains(searchTerm.toLowerCase()) || 
                parts[3].toLowerCase().contains(searchTerm.toLowerCase()))) {
                System.out.printf("%s\t%s\t%s\t%s%n", 
                    parts[0], parts[2], parts[3], parts[1].replaceAll(".", "*"));
            }
        }
    }
}
