// CustomerGUI.java
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.UUID;
import javax.swing.*;

public class CustomerGUI {
    private JFrame parentFrame;

    public CustomerGUI(JFrame parentFrame) {
        this.parentFrame = parentFrame;
        createCustomerPanel();
    }

    private void createCustomerPanel() {
        JFrame frame = new JFrame("Customer Menu");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(800, 600);
        frame.setLocationRelativeTo(parentFrame);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel titleLabel = new JLabel("Customer Menu", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        panel.add(titleLabel, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new GridLayout(0, 1, 15, 15));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        String[] buttonLabels = {
            "View Menu", "Place Order", "View Loyalty Points", "Exit"
        };

        for (String label : buttonLabels) {
            JButton button = new JButton(label);
            button.addActionListener(new CustomerButtonListener(label));
            buttonPanel.add(button);
        }

        panel.add(new JScrollPane(buttonPanel), BorderLayout.CENTER);
        frame.add(panel);
        frame.setVisible(true);
    }

    private class CustomerButtonListener implements ActionListener {
        private String action;

        public CustomerButtonListener(String action) {
            this.action = action;
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            switch (action) {
                case "View Menu":
                    showMenu();
                    break;
                case "Place Order":
                    showPlaceOrderDialog();
                    break;
                case "View Loyalty Points":
                    showLoyaltyPointsDialog();
                    break;
                case "Exit":
                    parentFrame.setVisible(true);
                    ((JFrame) SwingUtilities.getWindowAncestor((JButton) e.getSource())).dispose();
                    break;
            }
        }
    }

    private void showMenu() {
        JDialog dialog = new JDialog();
        dialog.setTitle("Restaurant Menu");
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

    private void showPlaceOrderDialog() {
        JDialog dialog = new JDialog();
        dialog.setTitle("Place Order");
        dialog.setSize(400, 300);
        dialog.setModal(true);
        dialog.setLocationRelativeTo(parentFrame);

        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JTextField custIdField = new JTextField();
        JTextField mealIdField = new JTextField();
        JTextField quantityField = new JTextField();

        panel.add(new JLabel("Customer ID:"));
        panel.add(custIdField);
        panel.add(new JLabel("Meal ID:"));
        panel.add(mealIdField);
        panel.add(new JLabel("Quantity:"));
        panel.add(quantityField);

        JButton placeButton = new JButton("Place Order");
        JButton cancelButton = new JButton("Cancel");

        placeButton.addActionListener(e -> {
            try {
                int quantity = Integer.parseInt(quantityField.getText());
                if (quantity <= 0) {
                    JOptionPane.showMessageDialog(dialog, "Quantity must be greater than zero!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                String orderId = UUID.randomUUID().toString();
                Order order = new Order(orderId, custIdField.getText(), mealIdField.getText(), quantity);
                FileHandler.writeToFile("data/orders.txt", order.toString());
                JOptionPane.showMessageDialog(dialog, "Order placed successfully! Order ID: " + orderId);
                dialog.dispose();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "Invalid quantity format!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        cancelButton.addActionListener(e -> dialog.dispose());

        panel.add(placeButton);
        panel.add(cancelButton);

        dialog.add(panel);
        dialog.setVisible(true);
    }

    private void showLoyaltyPointsDialog() {
        JDialog dialog = new JDialog();
        dialog.setTitle("Loyalty Points");
        dialog.setSize(400, 200);
        dialog.setModal(true);
        dialog.setLocationRelativeTo(parentFrame);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel inputPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        inputPanel.add(new JLabel("Customer ID:"));
        JTextField idField = new JTextField();
        inputPanel.add(idField);

        JTextArea infoArea = new JTextArea();
        infoArea.setEditable(false);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton viewButton = new JButton("View Points");
        JButton closeButton = new JButton("Close");

        viewButton.addActionListener(e -> {
            List<String> customers = FileHandler.readFromFile("data/customers.txt");
            for (String custData : customers) {
                String[] parts = custData.split(",");
                if (parts.length >= 4 && parts[0].equals(idField.getText())) {
                    StringBuilder info = new StringBuilder();
                    info.append("Customer Information:\n");
                    info.append("Name: ").append(parts[1]).append("\n");
                    info.append("Phone: ").append(parts[2]).append("\n");
                    info.append("Loyalty Points: ").append(parts[3]).append("\n");
                    
                    try {
                        int points = Integer.parseInt(parts[3]);
                        info.append("Equivalent Discount: ").append(points / 10).append("%");
                    } catch (NumberFormatException ex) {
                        info.append("Invalid points data");
                    }
                    
                    infoArea.setText(info.toString());
                    return;
                }
            }
            JOptionPane.showMessageDialog(dialog, "Customer not found!", "Error", JOptionPane.ERROR_MESSAGE);
        });

        closeButton.addActionListener(e -> dialog.dispose());

        buttonPanel.add(viewButton);
        buttonPanel.add(closeButton);

        panel.add(inputPanel, BorderLayout.NORTH);
        panel.add(new JScrollPane(infoArea), BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        dialog.add(panel);
        dialog.setVisible(true);
    }
}