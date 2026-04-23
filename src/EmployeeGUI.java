// EmployeeGUI.java
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.UUID;
import javax.swing.*;

public class EmployeeGUI {
    private JFrame parentFrame;
    private Employee employee;

    public EmployeeGUI(JFrame parentFrame, Employee employee) {
        this.parentFrame = parentFrame;
        this.employee = employee;
        createEmployeePanel();
    }

    private void createEmployeePanel() {
        JFrame frame = new JFrame("Employee Dashboard");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(900, 600);
        frame.setLocationRelativeTo(parentFrame);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel titleLabel = new JLabel("Employee Dashboard - Welcome " + employee.getName(), JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        panel.add(titleLabel, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new GridLayout(0, 2, 15, 15));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        String[] buttonLabels = {
            "Add Customer", "Delete Customer", "Update Customer", "List Customers",
            "Search Customers", "Create Order", "Cancel Order", "Generate Bill",
            "Send Offer Notification", "View My Info", "Logout"
        };

        for (String label : buttonLabels) {
            JButton button = new JButton(label);
            button.addActionListener(new EmployeeButtonListener(label));
            buttonPanel.add(button);
        }

        panel.add(new JScrollPane(buttonPanel), BorderLayout.CENTER);
        frame.add(panel);
        frame.setVisible(true);
    }

    private class EmployeeButtonListener implements ActionListener {
        private String action;

        public EmployeeButtonListener(String action) {
            this.action = action;
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            switch (action) {
                case "Add Customer":
                    showAddCustomerDialog();
                    break;
                case "Delete Customer":
                    showDeleteCustomerDialog();
                    break;
                case "Update Customer":
                    showUpdateCustomerDialog();
                    break;
                case "List Customers":
                    showCustomerList();
                    break;
                case "Search Customers":
                    showCustomerSearchDialog();
                    break;
                case "Create Order":
                    showCreateOrderDialog();
                    break;
                case "Cancel Order":
                    showCancelOrderDialog();
                    break;
                case "Generate Bill":
                    showGenerateBillDialog();
                    break;
                case "Send Offer Notification":
                    showSendOfferDialog();
                    break;
                case "View My Info":
                    showEmployeeInfo();
                    break;
                case "Logout":
                    parentFrame.setVisible(true);
                    ((JFrame) SwingUtilities.getWindowAncestor((JButton) e.getSource())).dispose();
                    break;
            }
        }
    }

    private void showAddCustomerDialog() {
        JDialog dialog = new JDialog();
        dialog.setTitle("Add Customer");
        dialog.setSize(400, 250);
        dialog.setModal(true);
        dialog.setLocationRelativeTo(parentFrame);

        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField phoneField = new JTextField();

        panel.add(new JLabel("Customer ID:"));
        panel.add(idField);
        panel.add(new JLabel("Name:"));
        panel.add(nameField);
        panel.add(new JLabel("Phone:"));
        panel.add(phoneField);

        JButton addButton = new JButton("Add");
        JButton cancelButton = new JButton("Cancel");

        addButton.addActionListener(e -> {
            Customer customer = new Customer(idField.getText(), nameField.getText(), 
                                          phoneField.getText(), 0);
            employee.addCustomer(customer);
            JOptionPane.showMessageDialog(dialog, "Customer added successfully!");
            dialog.dispose();
        });

        cancelButton.addActionListener(e -> dialog.dispose());

        panel.add(addButton);
        panel.add(cancelButton);

        dialog.add(panel);
        dialog.setVisible(true);
    }

    private void showDeleteCustomerDialog() {
        JDialog dialog = new JDialog();
        dialog.setTitle("Delete Customer");
        dialog.setSize(400, 150);
        dialog.setModal(true);
        dialog.setLocationRelativeTo(parentFrame);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel inputPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        inputPanel.add(new JLabel("Customer ID:"));
        JTextField idField = new JTextField();
        inputPanel.add(idField);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton deleteButton = new JButton("Delete");
        JButton cancelButton = new JButton("Cancel");

        deleteButton.addActionListener(e -> {
            employee.deleteCustomer(idField.getText());
            JOptionPane.showMessageDialog(dialog, "Customer deleted successfully!");
            dialog.dispose();
        });

        cancelButton.addActionListener(e -> dialog.dispose());

        buttonPanel.add(deleteButton);
        buttonPanel.add(cancelButton);

        panel.add(inputPanel, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        dialog.add(panel);
        dialog.setVisible(true);
    }

    private void showUpdateCustomerDialog() {
        JDialog dialog = new JDialog();
        dialog.setTitle("Update Customer");
        dialog.setSize(400, 300);
        dialog.setModal(true);
        dialog.setLocationRelativeTo(parentFrame);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        inputPanel.add(new JLabel("Customer ID to Update:"));
        JTextField idField = new JTextField();
        inputPanel.add(idField);

        JTextField nameField = new JTextField();
        JTextField phoneField = new JTextField();
        JTextField pointsField = new JTextField();

        inputPanel.add(new JLabel("New Name (leave blank to keep):"));
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("New Phone (leave blank to keep):"));
        inputPanel.add(phoneField);
        inputPanel.add(new JLabel("New Points (leave blank to keep):"));
        inputPanel.add(pointsField);

        JButton searchButton = new JButton("Search");
        inputPanel.add(searchButton);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton updateButton = new JButton("Update");
        JButton cancelButton = new JButton("Cancel");

        searchButton.addActionListener(e -> {
            List<String> customers = FileHandler.readFromFile("data/customers.txt");
            for (String custData : customers) {
                String[] parts = custData.split(",");
                if (parts.length >= 4 && parts[0].equals(idField.getText())) {
                    nameField.setText(parts[1]);
                    phoneField.setText(parts[2]);
                    pointsField.setText(parts[3]);
                    return;
                }
            }
            JOptionPane.showMessageDialog(dialog, "Customer not found!", "Error", JOptionPane.ERROR_MESSAGE);
        });

        updateButton.addActionListener(e -> {
            List<String> customers = FileHandler.readFromFile("data/customers.txt");
            for (int i = 0; i < customers.size(); i++) {
                String[] parts = customers.get(i).split(",");
                if (parts[0].equals(idField.getText())) {
                    String name = nameField.getText().isEmpty() ? parts[1] : nameField.getText();
                    String phone = phoneField.getText().isEmpty() ? parts[2] : phoneField.getText();
                    String pointsStr = pointsField.getText().isEmpty() ? parts[3] : pointsField.getText();
                    
                    try {
                        int points = Integer.parseInt(pointsStr);
                        Customer updatedCust = new Customer(idField.getText(), name, phone, points);
                        customers.set(i, updatedCust.toString());
                        FileHandler.overwriteFile("data/customers.txt", customers);
                        JOptionPane.showMessageDialog(dialog, "Customer updated successfully!");
                        dialog.dispose();
                        return;
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(dialog, "Invalid points format!", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                }
            }
            JOptionPane.showMessageDialog(dialog, "Customer not found!", "Error", JOptionPane.ERROR_MESSAGE);
        });

        cancelButton.addActionListener(e -> dialog.dispose());

        buttonPanel.add(updateButton);
        buttonPanel.add(cancelButton);

        panel.add(inputPanel, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        dialog.add(panel);
        dialog.setVisible(true);
    }

    private void showCustomerList() {
        JDialog dialog = new JDialog();
        dialog.setTitle("Customer List");
        dialog.setSize(600, 400);
        dialog.setLocationRelativeTo(parentFrame);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        List<String> customers = FileHandler.readFromFile("data/customers.txt");
        String[] columnNames = {"ID", "Name", "Phone", "Loyalty Points"};
        Object[][] data = new Object[customers.size()][4];

        for (int i = 0; i < customers.size(); i++) {
            String[] parts = customers.get(i).split(",");
            if (parts.length >= 4) {
                data[i][0] = parts[0];
                data[i][1] = parts[1];
                data[i][2] = parts[2];
                data[i][3] = parts[3];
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

    private void showCustomerSearchDialog() {
        JDialog dialog = new JDialog();
        dialog.setTitle("Search Customers");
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

        String[] columnNames = {"ID", "Name", "Phone", "Loyalty Points"};
        Object[][] initialData = {};
        JTable table = new JTable(initialData, columnNames);
        JScrollPane scrollPane = new JScrollPane(table);

        searchButton.addActionListener(e -> {
            String searchTerm = searchField.getText().toLowerCase();
            List<String> customers = FileHandler.readFromFile("data/customers.txt");
            java.util.List<Object[]> filteredData = new java.util.ArrayList<>();

            for (String custData : customers) {
                String[] parts = custData.split(",");
                if (parts.length >= 4 && 
                    (parts[0].toLowerCase().contains(searchTerm) || 
                     parts[1].toLowerCase().contains(searchTerm) || 
                     parts[2].toLowerCase().contains(searchTerm))) {
                    filteredData.add(new Object[]{parts[0], parts[1], parts[2], parts[3]});
                }
            }

            Object[][] newData = new Object[filteredData.size()][4];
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

    private void showCreateOrderDialog() {
        JDialog dialog = new JDialog();
        dialog.setTitle("Create Order");
        dialog.setSize(400, 300);
        dialog.setModal(true);
        dialog.setLocationRelativeTo(parentFrame);

        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JTextField orderIdField = new JTextField(UUID.randomUUID().toString());
        orderIdField.setEditable(false);
        JTextField custIdField = new JTextField();
        JTextField mealIdField = new JTextField();
        JTextField quantityField = new JTextField();

        panel.add(new JLabel("Order ID:"));
        panel.add(orderIdField);
        panel.add(new JLabel("Customer ID:"));
        panel.add(custIdField);
        panel.add(new JLabel("Meal ID:"));
        panel.add(mealIdField);
        panel.add(new JLabel("Quantity:"));
        panel.add(quantityField);

        JButton createButton = new JButton("Create");
        JButton cancelButton = new JButton("Cancel");

        createButton.addActionListener(e -> {
            try {
                int quantity = Integer.parseInt(quantityField.getText());
                if (quantity <= 0) {
                    JOptionPane.showMessageDialog(dialog, "Quantity must be greater than zero!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                Order order = new Order(orderIdField.getText(), custIdField.getText(), 
                                      mealIdField.getText(), quantity);
                employee.createOrder(order);
                JOptionPane.showMessageDialog(dialog, "Order created successfully!");
                dialog.dispose();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "Invalid quantity format!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        cancelButton.addActionListener(e -> dialog.dispose());

        panel.add(createButton);
        panel.add(cancelButton);

        dialog.add(panel);
        dialog.setVisible(true);
    }

    private void showCancelOrderDialog() {
        JDialog dialog = new JDialog();
        dialog.setTitle("Cancel Order");
        dialog.setSize(400, 150);
        dialog.setModal(true);
        dialog.setLocationRelativeTo(parentFrame);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel inputPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        inputPanel.add(new JLabel("Order ID:"));
        JTextField idField = new JTextField();
        inputPanel.add(idField);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton cancelButton = new JButton("Cancel Order");
        JButton closeButton = new JButton("Close");

        cancelButton.addActionListener(e -> {
            employee.cancelOrder(idField.getText());
            JOptionPane.showMessageDialog(dialog, "Order cancelled successfully!");
            dialog.dispose();
        });

        closeButton.addActionListener(e -> dialog.dispose());

        buttonPanel.add(cancelButton);
        buttonPanel.add(closeButton);

        panel.add(inputPanel, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        dialog.add(panel);
        dialog.setVisible(true);
    }

    private void showGenerateBillDialog() {
        JDialog dialog = new JDialog();
        dialog.setTitle("Generate Bill");
        dialog.setSize(400, 300);
        dialog.setModal(true);
        dialog.setLocationRelativeTo(parentFrame);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel inputPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        inputPanel.add(new JLabel("Order ID:"));
        JTextField idField = new JTextField();
        inputPanel.add(idField);

        JTextArea billArea = new JTextArea();
        billArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(billArea);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton generateButton = new JButton("Generate");
        JButton closeButton = new JButton("Close");

        generateButton.addActionListener(e -> {
            List<String> orders = FileHandler.readFromFile("data/orders.txt");
            List<String> meals = FileHandler.readFromFile("data/meals.txt");
            
            for (String orderData : orders) {
                String[] orderParts = orderData.split(",");
                if (orderParts.length >= 4 && orderParts[0].equals(idField.getText())) {
                    String mealId = orderParts[2];
                    int quantity = Integer.parseInt(orderParts[3]);
                    
                    for (String mealData : meals) {
                        String[] mealParts = mealData.split(",");
                        if (mealParts.length >= 3 && mealParts[0].equals(mealId)) {
                            double price = Double.parseDouble(mealParts[2]);
                            double total = price * quantity;
                            
                            StringBuilder bill = new StringBuilder();
                            bill.append("=== Bill ===\n");
                            bill.append("Order ID: ").append(idField.getText()).append("\n");
                            bill.append("Meal: ").append(mealParts[1]).append("\n");
                            bill.append("Price: ").append(price).append("\n");
                            bill.append("Quantity: ").append(quantity).append("\n");
                            bill.append("Total: ").append(total).append("\n");
                            
                            billArea.setText(bill.toString());
                            return;
                        }
                    }
                }
            }
            JOptionPane.showMessageDialog(dialog, "Order not found!", "Error", JOptionPane.ERROR_MESSAGE);
        });

        closeButton.addActionListener(e -> dialog.dispose());

        buttonPanel.add(generateButton);
        buttonPanel.add(closeButton);

        panel.add(inputPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        dialog.add(panel);
        dialog.setVisible(true);
    }

    private void showSendOfferDialog() {
        JDialog dialog = new JDialog();
        dialog.setTitle("Send Offer Notification");
        dialog.setSize(500, 300);
        dialog.setModal(true);
        dialog.setLocationRelativeTo(parentFrame);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel messageLabel = new JLabel("Offer Message:");
        JTextArea messageArea = new JTextArea(5, 20);
        JScrollPane scrollPane = new JScrollPane(messageArea);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton sendButton = new JButton("Send");
        JButton cancelButton = new JButton("Cancel");

        sendButton.addActionListener(e -> {
            if (messageArea.getText().isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Message cannot be empty!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            employee.sendOfferNotification(messageArea.getText());
            JOptionPane.showMessageDialog(dialog, "Offer notifications sent to all customers!");
            dialog.dispose();
        });

        cancelButton.addActionListener(e -> dialog.dispose());

        panel.add(messageLabel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        buttonPanel.add(sendButton);
        buttonPanel.add(cancelButton);

        dialog.add(panel);
        dialog.setVisible(true);
    }

    private void showEmployeeInfo() {
        JDialog dialog = new JDialog();
        dialog.setTitle("Employee Information");
        dialog.setSize(300, 200);
        dialog.setLocationRelativeTo(parentFrame);

        JPanel panel = new JPanel(new GridLayout(4, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(new JLabel("ID: " + employee.getId()));
        panel.add(new JLabel("Name: " + employee.getName()));
        panel.add(new JLabel("Job: " + employee.getJob()));

        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(e -> dialog.dispose());
        panel.add(closeButton);

        dialog.add(panel);
        dialog.setVisible(true);
    }
}