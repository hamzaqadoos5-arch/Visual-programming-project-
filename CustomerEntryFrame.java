import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;

public class CustomerEntryFrame extends JFrame {

    private JLabel logoLabel, nameLabel, phoneLabel;
    private JTextField nameField, phoneField;
    private JButton startBtn;
    private JPanel formPanel;

    public CustomerEntryFrame() {
        super("Smart Cafe - Welcome");
        setLayout(new FlowLayout(FlowLayout.CENTER, 20, 20));

        Color cafeBeige = new Color(245, 235, 224);
        Color espressoBrown = new Color(75, 46, 30);
        getContentPane().setBackground(cafeBeige);

        Icon logoIcon = new ImageIcon("logo.png");
        logoLabel = new JLabel("Welcome to Cafe", logoIcon, SwingConstants.CENTER);
        logoLabel.setHorizontalTextPosition(SwingConstants.CENTER);
        logoLabel.setVerticalTextPosition(SwingConstants.BOTTOM);
        logoLabel.setFont(new Font("Arial", Font.BOLD, 18));
        logoLabel.setForeground(espressoBrown);
        logoLabel.setToolTipText("Cafe Official Logo");
        add(logoLabel);

        formPanel = new JPanel(new GridLayout(2, 2, 10, 15));
        formPanel.setBackground(cafeBeige);

        nameLabel = new JLabel("Customer Name:");
        nameLabel.setFont(new Font("Arial", Font.BOLD, 14));
        nameLabel.setForeground(espressoBrown);
        nameField = new JTextField(15);

        phoneLabel = new JLabel("Phone Number:");
        phoneLabel.setFont(new Font("Arial", Font.BOLD, 14));
        phoneLabel.setForeground(espressoBrown);
        phoneField = new JTextField(15);

        formPanel.add(nameLabel);
        formPanel.add(nameField);
        formPanel.add(phoneLabel);
        formPanel.add(phoneField);

        add(formPanel);

        startBtn = new JButton("Start Order ->");
        startBtn.setFont(new Font("Arial", Font.BOLD, 14));
        startBtn.setBackground(espressoBrown);
        startBtn.setForeground(Color.WHITE);
        add(startBtn);

        startBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String customerName = nameField.getText();
                String customerPhone = phoneField.getText();

                if (customerName.isEmpty() || customerPhone.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please enter both Name and Phone Number!");
                } else {
                    saveCustomerToDB(customerName, customerPhone);
                   
                    new MenuFrame(customerName, customerPhone);
                    dispose();
                }
            }
        });

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(380, 380);
        setLocationRelativeTo(null);
        setVisible(true);
    }


// DataBase 
    private void saveCustomerToDB(String name, String phone) {
        String url = "jdbc:mysql://localhost:3306/smart_cafe";
        String user = "root";
        String password = "";

        String query = "INSERT INTO customers (name, phone) VALUES (?, ?) ON DUPLICATE KEY UPDATE name = VALUES(name)";

        try {
            Connection conn = DriverManager.getConnection(url, user, password);
            PreparedStatement pst = conn.prepareStatement(query);
            pst.setString(1, name);
            pst.setString(2, phone);
            pst.executeUpdate();
            conn.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Database Error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new CustomerEntryFrame();
    }
}