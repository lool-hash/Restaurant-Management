import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileHandler {
    private static final String[] REQUIRED_FILES = {
        "data/admins.txt",
        "data/employees.txt",
        "data/customers.txt",
        "data/meals.txt",
        "data/orders.txt"
    };

    public static void initializeFiles() {
        new File("data").mkdir();
        
        for (String filename : REQUIRED_FILES) {
            try {
                File file = new File(filename);
                if (!file.exists()) {
                    file.createNewFile();
                    System.out.println("Created file: " + filename);
                }
            } catch (IOException e) {
                System.out.println("Error creating file: " + filename);
                e.printStackTrace();
            }
            
            if (new File("data/admins.txt").length() == 0) {
                String defaultAdmin = "A001,sara,sara123,Sara Admin";
                writeToFile("data/admins.txt", defaultAdmin);
            }
        }
    }

    public static void writeToFile(String filename, String data) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename, true))) {
            writer.write(data);
            writer.newLine();
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }

    public static List<String> readFromFile(String filename) {
        List<String> data = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                data.add(line);
            }
        } catch (IOException e) {
            System.out.println("Error reading from file: " + e.getMessage());
        }
        return data;
    }

    public static void overwriteFile(String filename, List<String> data) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            for (String line : data) {
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error overwriting file: " + e.getMessage());
        }
    }
}