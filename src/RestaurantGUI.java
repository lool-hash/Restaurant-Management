// RestaurantGUI.java
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class RestaurantGUI {
    private static Admin admin = new Admin("A001", "sara", "sara123", "Sara Admin");
    private static Employee currentEmployee = null;

    public static void main(String[] args) {
        FileHandler.initializeFiles();
        SwingUtilities.invokeLater(() -> createAndShowGUI());
    }

    private static void createAndShowGUI() {
        JFrame frame = new JFrame("Restaurant Management System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);
        frame.setLocationRelativeTo(null);

        showLoginPanel(frame);
        frame.setVisible(true);
    }

    private static void showLoginPanel(JFrame frame) {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titleLabel = new JLabel("Restaurant Management System", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(titleLabel, gbc);

        JButton adminBtn = new JButton("Admin Login");
        adminBtn.setPreferredSize(new Dimension(200, 50));
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        panel.add(adminBtn, gbc);

        JButton employeeBtn = new JButton("Employee Login");
        employeeBtn.setPreferredSize(new Dimension(200, 50));
        gbc.gridx = 1;
        panel.add(employeeBtn, gbc);

        JButton customerBtn = new JButton("Customer Menu");
        customerBtn.setPreferredSize(new Dimension(200, 50));
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        panel.add(customerBtn, gbc);

        adminBtn.addActionListener(e -> showAdminLogin(frame));
        employeeBtn.addActionListener(e -> showEmployeeLogin(frame));
        customerBtn.addActionListener(e -> showCustomerMenu(frame));

        frame.getContentPane().removeAll();
        frame.add(panel, BorderLayout.CENTER);
        frame.revalidate();
        frame.repaint();
    }

    private static void showAdminLogin(JFrame frame) {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titleLabel = new JLabel("Admin Login", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(titleLabel, gbc);

        JLabel userLabel = new JLabel("Username:");
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        panel.add(userLabel, gbc);

        JTextField userField = new JTextField(15);
        gbc.gridx = 1;
        panel.add(userField, gbc);

        JLabel passLabel = new JLabel("Password:");
        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(passLabel, gbc);

        JPasswordField passField = new JPasswordField(15);
        gbc.gridx = 1;
        panel.add(passField, gbc);

        JButton loginBtn = new JButton("Login");
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        panel.add(loginBtn, gbc);

        JButton backBtn = new JButton("Back");
        gbc.gridy = 4;
        panel.add(backBtn, gbc);

        loginBtn.addActionListener(e -> {
            if (admin.getUsername().equals(userField.getText()) &&
                admin.getPassword().equals(new String(passField.getPassword()))) {
                new AdminGUI(frame, admin);
            } else {
                JOptionPane.showMessageDialog(frame, "Invalid credentials!");
            }
        });

        backBtn.addActionListener(e -> showLoginPanel(frame));

        frame.getContentPane().removeAll();
        frame.add(panel, BorderLayout.CENTER);
        frame.revalidate();
        frame.repaint();
    }

    private static void showEmployeeLogin(JFrame frame) {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titleLabel = new JLabel("Employee Login", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(titleLabel, gbc);

        JLabel idLabel = new JLabel("Employee ID:");
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        panel.add(idLabel, gbc);

        JTextField idField = new JTextField(15);
        gbc.gridx = 1;
        panel.add(idField, gbc);

        JButton loginBtn = new JButton("Login");
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        panel.add(loginBtn, gbc);

        JButton backBtn = new JButton("Back");
        gbc.gridy = 3;
        panel.add(backBtn, gbc);

        loginBtn.addActionListener(e -> {
            List<String> employees = FileHandler.readFromFile("data/employees.txt");
            for (String empData : employees) {
                String[] parts = empData.split(",");
                if (parts.length >= 4 && parts[0].equals(idField.getText())) {
                    currentEmployee = new Employee(parts[0], parts[1], parts[2], parts[3]);
                    new EmployeeGUI(frame, currentEmployee);
                    return;
                }
            }
            JOptionPane.showMessageDialog(frame, "Employee not found!");
        });

        backBtn.addActionListener(e -> showLoginPanel(frame));

        frame.getContentPane().removeAll();
        frame.add(panel, BorderLayout.CENTER);
        frame.revalidate();
        frame.repaint();
    }

    private static void showCustomerMenu(JFrame frame) {
        new CustomerGUI(frame);
    }
}