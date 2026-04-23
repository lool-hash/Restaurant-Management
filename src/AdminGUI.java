// AdminGUI.java
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.*;

public class AdminGUI {
    private JFrame parentFrame;
    private Admin admin;

    public AdminGUI(JFrame parentFrame, Admin admin) {
        this.parentFrame = parentFrame;
        this.admin = admin;
        createAdminPanel();
    }

    private void createAdminPanel() {
        JFrame frame = new JFrame("Admin Dashboard");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(900, 600);
        frame.setLocationRelativeTo(parentFrame);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel titleLabel = new JLabel("Admin Dashboard - Welcome " + admin.getName(), JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        panel.add(titleLabel, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new GridLayout(0, 2, 15, 15));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        String[] buttonLabels = {
            "Add Employee", "Delete Employee", "Update Employee", "List Employees",
            "Search Employees", "Add Meal", "Delete Meal", "Update Meal",
            "List Meals", "Generate Reports", "Change Password", "Logout"
        };

        for (String label : buttonLabels) {
            JButton button = new JButton(label);
            button.addActionListener(new AdminButtonListener(label));
            buttonPanel.add(button);
        }

        panel.add(new JScrollPane(buttonPanel), BorderLayout.CENTER);
        frame.add(panel);
        frame.setVisible(true);
    }

    private class AdminButtonListener implements ActionListener {
        private String action;

        public AdminButtonListener(String action) {
            this.action = action;
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            switch (action) {
                case "Add Employee":
                    showAddEmployeeDialog();
                    break;
                case "Delete Employee":
                    showDeleteEmployeeDialog();
                    break;
                case "Update Employee":
                    showUpdateEmployeeDialog();
                    break;
                case "List Employees":
                    showEmployeeList();
                    break;
                case "Search Employees":
                    showEmployeeSearchDialog();
                    break;
                case "Add Meal":
                    showAddMealDialog();
                    break;
                case "Delete Meal":
                    showDeleteMealDialog();
                    break;
                case "Update Meal":
                    showUpdateMealDialog();
                    break;
                case "List Meals":
                    showMealList();
                    break;
                case "Generate Reports":
                    showReportOptions();
                    break;
                case "Change Password":
                    showChangePasswordDialog();
                    break;
                case "Logout":
                    parentFrame.setVisible(true);
                    ((JFrame) SwingUtilities.getWindowAncestor((JButton) e.getSource())).dispose();
                    break;
            }
        }
    }

    private void showAddEmployeeDialog() {
        JDialog dialog = new JDialog();
        dialog.setTitle("Add Employee");
        dialog.setSize(400, 300);
        dialog.setModal(true);
        dialog.setLocationRelativeTo(parentFrame);

        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JTextField idField = new JTextField();
        JTextField passField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField jobField = new JTextField();

        panel.add(new JLabel("Employee ID:"));
        panel.add(idField);
        panel.add(new JLabel("Password:"));
        panel.add(passField);
        panel.add(new JLabel("Name:"));
        panel.add(nameField);
        panel.add(new JLabel("Job Title:"));
        panel.add(jobField);

        JButton addButton = new JButton("Add");
        JButton cancelButton = new JButton("Cancel");

        addButton.addActionListener(e -> {
            Employee emp = new Employee(idField.getText(), passField.getText(), 
                                       nameField.getText(), jobField.getText());
            FileHandler.writeToFile("data/employees.txt", emp.toString());
            JOptionPane.showMessageDialog(dialog, "Employee added successfully!");
            dialog.dispose();
        });

        cancelButton.addActionListener(e -> dialog.dispose());

        panel.add(addButton);
        panel.add(cancelButton);

        dialog.add(panel);
        dialog.setVisible(true);
    }

    private void showDeleteEmployeeDialog() {
        JDialog dialog = new JDialog();
        dialog.setTitle("Delete Employee");
        dialog.setSize(400, 150);
        dialog.setModal(true);
        dialog.setLocationRelativeTo(parentFrame);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel inputPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        inputPanel.add(new JLabel("Employee ID:"));
        JTextField idField = new JTextField();
        inputPanel.add(idField);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton deleteButton = new JButton("Delete");
        JButton cancelButton = new JButton("Cancel");

        deleteButton.addActionListener(e -> {
            List<String> employees = FileHandler.readFromFile("data/employees.txt");
            boolean removed = employees.removeIf(emp -> emp.startsWith(idField.getText() + ","));
            
            if (removed) {
                FileHandler.overwriteFile("data/employees.txt", employees);
                JOptionPane.showMessageDialog(dialog, "Employee deleted successfully!");
                dialog.dispose();
            } else {
                JOptionPane.showMessageDialog(dialog, "Employee not found!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        cancelButton.addActionListener(e -> dialog.dispose());

        buttonPanel.add(deleteButton);
        buttonPanel.add(cancelButton);

        panel.add(inputPanel, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        dialog.add(panel);
        dialog.setVisible(true);
    }

    private void showUpdateEmployeeDialog() {
        JDialog dialog = new JDialog();
        dialog.setTitle("Update Employee");
        dialog.setSize(400, 350);
        dialog.setModal(true);
        dialog.setLocationRelativeTo(parentFrame);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        inputPanel.add(new JLabel("Employee ID to Update:"));
        JTextField idField = new JTextField();
        inputPanel.add(idField);

        JTextField passField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField jobField = new JTextField();

        inputPanel.add(new JLabel("New Password (leave blank to keep):"));
        inputPanel.add(passField);
        inputPanel.add(new JLabel("New Name (leave blank to keep):"));
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("New Job Title (leave blank to keep):"));
        inputPanel.add(jobField);

        JButton searchButton = new JButton("Search");
        inputPanel.add(searchButton);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton updateButton = new JButton("Update");
        JButton cancelButton = new JButton("Cancel");

        searchButton.addActionListener(e -> {
            List<String> employees = FileHandler.readFromFile("data/employees.txt");
            for (String empData : employees) {
                String[] parts = empData.split(",");
                if (parts.length >= 4 && parts[0].equals(idField.getText())) {
                    passField.setText(parts[1]);
                    nameField.setText(parts[2]);
                    jobField.setText(parts[3]);
                    return;
                }
            }
            JOptionPane.showMessageDialog(dialog, "Employee not found!", "Error", JOptionPane.ERROR_MESSAGE);
        });

        updateButton.addActionListener(e -> {
            List<String> employees = FileHandler.readFromFile("data/employees.txt");
            for (int i = 0; i < employees.size(); i++) {
                String[] parts = employees.get(i).split(",");
                if (parts[0].equals(idField.getText())) {
                    String password = passField.getText().isEmpty() ? parts[1] : passField.getText();
                    String name = nameField.getText().isEmpty() ? parts[2] : nameField.getText();
                    String job = jobField.getText().isEmpty() ? parts[3] : jobField.getText();
                    
                    Employee updatedEmp = new Employee(idField.getText(), password, name, job);
                    employees.set(i, updatedEmp.toString());
                    FileHandler.overwriteFile("data/employees.txt", employees);
                    JOptionPane.showMessageDialog(dialog, "Employee updated successfully!");
                    dialog.dispose();
                    return;
                }
            }
            JOptionPane.showMessageDialog(dialog, "Employee not found!", "Error", JOptionPane.ERROR_MESSAGE);
        });

        cancelButton.addActionListener(e -> dialog.dispose());

        buttonPanel.add(updateButton);
        buttonPanel.add(cancelButton);

        panel.add(inputPanel, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        dialog.add(panel);
        dialog.setVisible(true);
    }

    private void showEmployeeList() {
        JDialog dialog = new JDialog();
        dialog.setTitle("Employee List");
        dialog.setSize(600, 400);
        dialog.setLocationRelativeTo(parentFrame);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        List<String> employees = FileHandler.readFromFile("data/employees.txt");
        String[] columnNames = {"ID", "Name", "Job"};
        Object[][] data = new Object[employees.size()][3];

        for (int i = 0; i < employees.size(); i++) {
            String[] parts = employees.get(i).split(",");
            if (parts.length >= 4) {
                data[i][0] = parts[0];
                data[i][1] = parts[2];
                data[i][2] = parts[3];
            }
        }

        JTable table = new JTable(data, columnNames);
        JScrollPane scrollPane = new JScrollPane(table);

        panel.add(scrollPane, BorderLayout.CENTER);

        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(e -> dialog.dispose());
        panel.add(closeButton, BorderLayout.SOUTH);

        dialog.add(panel);
        dialog.setVisible(true);
    }

    private void showEmployeeSearchDialog() {
        JDialog dialog = new JDialog();
        dialog.setTitle("Search Employees");
        dialog.setSize(600, 400);
        dialog.setLocationRelativeTo(parentFrame);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        searchPanel.add(new JLabel("Search Term:"));
        JTextField searchField = new JTextField(20);
        searchPanel.add(searchField);

        JButton searchButton = new JButton("Search");
        searchPanel.add(searchButton);

        String[] columnNames = {"ID", "Name", "Job"};
        Object[][] initialData = {};
        JTable table = new JTable(initialData, columnNames);
        JScrollPane scrollPane = new JScrollPane(table);

        searchButton.addActionListener(e -> {
            String searchTerm = searchField.getText().toLowerCase();
            List<String> employees = FileHandler.readFromFile("data/employees.txt");
            java.util.List<Object[]> filteredData = new java.util.ArrayList<>();

            for (String empData : employees) {
                String[] parts = empData.split(",");
                if (parts.length >= 4 && 
                    (parts[0].toLowerCase().contains(searchTerm) || 
                     parts[2].toLowerCase().contains(searchTerm) || 
                     parts[3].toLowerCase().contains(searchTerm))) {
                    filteredData.add(new Object[]{parts[0], parts[2], parts[3]});
                }
            }

            Object[][] newData = new Object[filteredData.size()][3];
            for (int i = 0; i < filteredData.size(); i++) {
                newData[i] = filteredData.get(i);
            }

            table.setModel(new javax.swing.table.DefaultTableModel(newData, columnNames));
        });

        panel.add(searchPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);

        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(e -> dialog.dispose());
        panel.add(closeButton, BorderLayout.SOUTH);

        dialog.add(panel);
        dialog.setVisible(true);
    }

    private void showAddMealDialog() {
        JDialog dialog = new JDialog();
        dialog.setTitle("Add Meal");
        dialog.setSize(400, 250);
        dialog.setModal(true);
        dialog.setLocationRelativeTo(parentFrame);

        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField priceField = new JTextField();

        panel.add(new JLabel("Meal ID:"));
        panel.add(idField);
        panel.add(new JLabel("Meal Name:"));
        panel.add(nameField);
        panel.add(new JLabel("Price:"));
        panel.add(priceField);

        JButton addButton = new JButton("Add");
        JButton cancelButton = new JButton("Cancel");

        addButton.addActionListener(e -> {
            try {
                double price = Double.parseDouble(priceField.getText());
                Meal meal = new Meal(idField.getText(), nameField.getText(), price);
                admin.addMeal(meal);
                JOptionPane.showMessageDialog(dialog, "Meal added successfully!");
                dialog.dispose();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "Invalid price format!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        cancelButton.addActionListener(e -> dialog.dispose());

        panel.add(addButton);
        panel.add(cancelButton);

        dialog.add(panel);
        dialog.setVisible(true);
    }

    private void showDeleteMealDialog() {
        JDialog dialog = new JDialog();
        dialog.setTitle("Delete Meal");
        dialog.setSize(400, 150);
        dialog.setModal(true);
        dialog.setLocationRelativeTo(parentFrame);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel inputPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        inputPanel.add(new JLabel("Meal ID:"));
        JTextField idField = new JTextField();
        inputPanel.add(idField);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton deleteButton = new JButton("Delete");
        JButton cancelButton = new JButton("Cancel");

        deleteButton.addActionListener(e -> {
            List<String> meals = FileHandler.readFromFile("data/meals.txt");
            boolean removed = meals.removeIf(meal -> meal.startsWith(idField.getText() + ","));
            
            if (removed) {
                FileHandler.overwriteFile("data/meals.txt", meals);
                JOptionPane.showMessageDialog(dialog, "Meal deleted successfully!");
                dialog.dispose();
            } else {
                JOptionPane.showMessageDialog(dialog, "Meal not found!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        cancelButton.addActionListener(e -> dialog.dispose());

        buttonPanel.add(deleteButton);
        buttonPanel.add(cancelButton);

        panel.add(inputPanel, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        dialog.add(panel);
        dialog.setVisible(true);
    }

    private void showUpdateMealDialog() {
        JDialog dialog = new JDialog();
        dialog.setTitle("Update Meal");
        dialog.setSize(400, 300);
        dialog.setModal(true);
        dialog.setLocationRelativeTo(parentFrame);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        inputPanel.add(new JLabel("Meal ID to Update:"));
        JTextField idField = new JTextField();
        inputPanel.add(idField);

        JTextField nameField = new JTextField();
        JTextField priceField = new JTextField();

        inputPanel.add(new JLabel("New Name (leave blank to keep):"));
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("New Price (leave blank to keep):"));
        inputPanel.add(priceField);

        JButton searchButton = new JButton("Search");
        inputPanel.add(searchButton);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton updateButton = new JButton("Update");
        JButton cancelButton = new JButton("Cancel");

        searchButton.addActionListener(e -> {
            List<String> meals = FileHandler.readFromFile("data/meals.txt");
            for (String mealData : meals) {
                String[] parts = mealData.split(",");
                if (parts.length >= 3 && parts[0].equals(idField.getText())) {
                    nameField.setText(parts[1]);
                    priceField.setText(parts[2]);
                    return;
                }
            }
            JOptionPane.showMessageDialog(dialog, "Meal not found!", "Error", JOptionPane.ERROR_MESSAGE);
        });

        updateButton.addActionListener(e -> {
            List<String> meals = FileHandler.readFromFile("data/meals.txt");
            for (int i = 0; i < meals.size(); i++) {
                String[] parts = meals.get(i).split(",");
                if (parts[0].equals(idField.getText())) {
                    String name = nameField.getText().isEmpty() ? parts[1] : nameField.getText();
                    String priceStr = priceField.getText().isEmpty() ? parts[2] : priceField.getText();
                    
                    try {
                        double price = Double.parseDouble(priceStr);
                        Meal updatedMeal = new Meal(idField.getText(), name, price);
                        meals.set(i, updatedMeal.toString());
                        FileHandler.overwriteFile("data/meals.txt", meals);
                        JOptionPane.showMessageDialog(dialog, "Meal updated successfully!");
                        dialog.dispose();
                        return;
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(dialog, "Invalid price format!", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                }
            }
            JOptionPane.showMessageDialog(dialog, "Meal not found!", "Error", JOptionPane.ERROR_MESSAGE);
        });

        cancelButton.addActionListener(e -> dialog.dispose());

        buttonPanel.add(updateButton);
        buttonPanel.add(cancelButton);

        panel.add(inputPanel, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        dialog.add(panel);
        dialog.setVisible(true);
    }

    private void showMealList() {
        JDialog dialog = new JDialog();
        dialog.setTitle("Meal List");
        dialog.setSize(500, 400);
        dialog.setLocationRelativeTo(parentFrame);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        List<String> meals = FileHandler.readFromFile("data/meals.txt");
        String[] columnNames = {"ID", "Name", "Price"};
        Object[][] data = new Object[meals.size()][3];

        for (int i = 0; i < meals.size(); i++) {
            String[] parts = meals.get(i).split(",");
            if (parts.length >= 3) {
                data[i][0] = parts[0];
                data[i][1] = parts[1];
                data[i][2] = parts[2];
            }
        }

        JTable table = new JTable(data, columnNames);
        JScrollPane scrollPane = new JScrollPane(table);

        panel.add(scrollPane, BorderLayout.CENTER);

        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(e -> dialog.dispose());
        panel.add(closeButton, BorderLayout.SOUTH);

        dialog.add(panel);
        dialog.setVisible(true);
    }

    private void showReportOptions() {
        JDialog dialog = new JDialog();
        dialog.setTitle("Generate Reports");
        dialog.setSize(400, 200);
        dialog.setModal(true);
        dialog.setLocationRelativeTo(parentFrame);

        JPanel panel = new JPanel(new GridLayout(3, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JButton customersBtn = new JButton("Customers Report");
        JButton employeesBtn = new JButton("Employees Report");
        JButton closeBtn = new JButton("Close");

        customersBtn.addActionListener(e -> showCustomersReport());
        employeesBtn.addActionListener(e -> showEmployeesReport());
        closeBtn.addActionListener(e -> dialog.dispose());

        panel.add(customersBtn);
        panel.add(employeesBtn);
        panel.add(closeBtn);

        dialog.add(panel);
        dialog.setVisible(true);
    }

    private void showCustomersReport() {
        JDialog dialog = new JDialog();
        dialog.setTitle("Customers Report");
        dialog.setSize(600, 500);
        dialog.setLocationRelativeTo(parentFrame);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        List<String> customers = FileHandler.readFromFile("data/customers.txt");
        String[] columnNames = {"ID", "Name", "Phone", "Loyalty Points"};
        Object[][] data = new Object[customers.size()][4];

        int totalPoints = 0;
        for (int i = 0; i < customers.size(); i++) {
            String[] parts = customers.get(i).split(",");
            if (parts.length >= 4) {
                data[i][0] = parts[0];
                data[i][1] = parts[1];
                data[i][2] = parts[2];
                data[i][3] = parts[3];
                try {
                    totalPoints += Integer.parseInt(parts[3]);
                } catch (NumberFormatException e) {
                    // Ignore invalid points
                }
            }
        }

        JTable table = new JTable(data, columnNames);
        JScrollPane scrollPane = new JScrollPane(table);

        JPanel infoPanel = new JPanel(new GridLayout(2, 1));
        infoPanel.add(new JLabel("Total Customers: " + customers.size()));
        infoPanel.add(new JLabel("Total Loyalty Points: " + totalPoints));

        panel.add(infoPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);

        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(e -> dialog.dispose());
        panel.add(closeButton, BorderLayout.SOUTH);

        dialog.add(panel);
        dialog.setVisible(true);
    }

    private void showEmployeesReport() {
        JDialog dialog = new JDialog();
        dialog.setTitle("Employees Report");
        dialog.setSize(600, 500);
        dialog.setLocationRelativeTo(parentFrame);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        List<String> employees = FileHandler.readFromFile("data/employees.txt");
        String[] columnNames = {"ID", "Name", "Job"};
        Object[][] data = new Object[employees.size()][3];

        for (int i = 0; i < employees.size(); i++) {
            String[] parts = employees.get(i).split(",");
            if (parts.length >= 4) {
                data[i][0] = parts[0];
                data[i][1] = parts[2];
                data[i][2] = parts[3];
            }
        }

        JTable table = new JTable(data, columnNames);
        JScrollPane scrollPane = new JScrollPane(table);

        JPanel infoPanel = new JPanel(new GridLayout(1, 1));
        infoPanel.add(new JLabel("Total Employees: " + employees.size()));

        panel.add(infoPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);

        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(e -> dialog.dispose());
        panel.add(closeButton, BorderLayout.SOUTH);

        dialog.add(panel);
        dialog.setVisible(true);
    }
private void showChangePasswordDialog() {
    JDialog dialog = new JDialog();
    dialog.setTitle("Change Password");
    dialog.setSize(400, 200);
    dialog.setModal(true);
    dialog.setLocationRelativeTo(parentFrame);

    JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
    panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

    JPasswordField currentPassField = new JPasswordField();
    JPasswordField newPassField = new JPasswordField();
    JPasswordField confirmPassField = new JPasswordField();

    panel.add(new JLabel("Current Password:"));
    panel.add(currentPassField);
    panel.add(new JLabel("New Password:"));
    panel.add(newPassField);
    panel.add(new JLabel("Confirm Password:"));
    panel.add(confirmPassField);

    JButton changeButton = new JButton("Change");
    JButton cancelButton = new JButton("Cancel");

    changeButton.addActionListener(e -> {
        String currentPass = new String(currentPassField.getPassword());
        String newPass = new String(newPassField.getPassword());
        String confirmPass = new String(confirmPassField.getPassword());

        if (!currentPass.equals(admin.getPassword())) {
            JOptionPane.showMessageDialog(dialog, "Current password is incorrect!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!newPass.equals(confirmPass)) {
            JOptionPane.showMessageDialog(dialog, "New passwords do not match!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // استدعاء الدالة الأصلية من كلاس Admin
        // هنا نحتاج إلى محاكاة كائن Scanner للإدخال
        // سنقوم بإنشاء سلسلة نصية تحتوي على كلمة المرور الجديدة
        // ثم نمررها كمصدر للإدخال لكائن Scanner
        String simulatedInput = newPass + "\n"; // إضافة سطر جديد لمحاكاة إدخال المستخدم
        java.util.Scanner scanner = new java.util.Scanner(simulatedInput);
        
        admin.changePassword(scanner);
        scanner.close();
        
        JOptionPane.showMessageDialog(dialog, "Password changed successfully!");
        dialog.dispose();
    });

    cancelButton.addActionListener(e -> dialog.dispose());

    panel.add(changeButton);
    panel.add(cancelButton);

    dialog.add(panel);
    dialog.setVisible(true);
}
}