import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;
import java.io.*;
public class CartFrame extends JFrame {

    private String customerName, customerPhone, orderItems;
    private double totalAmount;

    private JLabel titleLabel;
    private JTextArea receiptArea;
    private JScrollPane scrollPane;
    private JButton confirmBtn, backBtn;
    private JPanel buttonPanel;

    private Color cafeBeige = new Color(245, 235, 224);
    private Color espressoBrown = new Color(75, 46, 30);

    public CartFrame(String name, String phone, String items, double total) {
        super("Smart Cafe - Order Cart");
        this.customerName = name;
        this.customerPhone = phone;
        this.orderItems = items;
        this.totalAmount = total;

        setLayout(new BorderLayout(15, 15));
        getContentPane().setBackground(cafeBeige);

       
        titleLabel = new JLabel("Your Order Summary (Cart)", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(espressoBrown);
        add(titleLabel, BorderLayout.NORTH);

        
        receiptArea = new JTextArea(12, 30);
        receiptArea.setEditable(false);
        receiptArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        receiptArea.setBackground(Color.WHITE);
        receiptArea.setForeground(espressoBrown);

        String receiptText = "==============================\n"
                           + "       SMART CAFE CART        \n"
                           + "==============================\n"
                           + "Customer: " + customerName + "\n"
                           + "Phone:    " + customerPhone + "\n"
                           + "------------------------------\n"
                           + "Selected Items:\n"
                           + orderItems
                           + "------------------------------\n"
                           + "TOTAL PRICE: $" + totalAmount + "\n"
                           + "==============================";

        receiptArea.setText(receiptText);

        scrollPane = new JScrollPane(receiptArea);
        add(scrollPane, BorderLayout.CENTER);

   
        buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        buttonPanel.setBackground(cafeBeige);

        backBtn = new JButton("<- Back to Menu");
        backBtn.setFont(new Font("Arial", Font.BOLD, 13));
        backBtn.setBackground(Color.GRAY);
        backBtn.setForeground(Color.WHITE);

        confirmBtn = new JButton("Confirm Order");
        confirmBtn.setFont(new Font("Arial", Font.BOLD, 14));
        confirmBtn.setBackground(new Color(46, 125, 50));
        confirmBtn.setForeground(Color.WHITE);

        buttonPanel.add(backBtn);
        buttonPanel.add(confirmBtn);
        add(buttonPanel, BorderLayout.SOUTH);

       
        backBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new MenuFrame(customerName, customerPhone);
                dispose();
            }
        });

       
        confirmBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveOrderToDB();
                saveReceiptToFile(receiptText);

                
                JOptionPane.showMessageDialog(
                    null,
                    "Order Confirmed Successfully!\nThank you, " + customerName + ".\nYour receipt has been saved.",
                    "Order Confirmed",
                    JOptionPane.INFORMATION_MESSAGE
                );

                
                System.exit(0);
            }
        });

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(420, 430);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    
    private void saveOrderToDB() {
        String url = "jdbc:mysql://localhost:3306/smart_cafe";
        String user = "root";
        String password = "";

        String query = "INSERT INTO orders (customer_phone, items, total_price) VALUES (?, ?, ?)";

        try {
            Connection conn = DriverManager.getConnection(url, user, password);
            PreparedStatement pst = conn.prepareStatement(query);
            pst.setString(1, customerPhone);
            pst.setString(2, orderItems);
            pst.setDouble(3, totalAmount);
            pst.executeUpdate();
            conn.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Database Error: " + ex.getMessage());
        }
    }


    private void saveReceiptToFile(String content) {
        try {
            FileWriter fw = new FileWriter("receipt.txt", true);
            PrintWriter pw = new PrintWriter(fw);
            pw.println(content);
            pw.println("\n");
            pw.close();
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null, "File Error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new CartFrame("Hamzeh", "0790000000", "- Espresso x2 ($4.0)\n- Chocolate Cake x1 ($4.0)\n", 8.0);
    }
}