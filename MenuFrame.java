import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class MenuFrame extends JFrame implements MouseListener {

    private String customerName, customerPhone;
    private String selectedItems = "";
    private double totalPrice = 0.0;

    private JLabel welcomeLabel, cartStatusLabel, itemHeader, qtyHeader;
    private JCheckBox espressoBox, latteBox, cakeBox, burgerBox;
    private JTextField espressoQty, latteQty, cakeQty, burgerQty;
    private JButton addToCartBtn, viewCartBtn;
    private JPanel menuPanel, bottomPanel;

    private JMenuBar menuBar;
    private JMenu optionsMenu;
    private JMenuItem clearItem, exitItem;

    private Color cafeBeige = new Color(245, 235, 224);
    private Color espressoBrown = new Color(75, 46, 30);
    private Color hoverLatte = new Color(220, 198, 175);

    public MenuFrame(String name, String phone) {
        super("Smart Cafe - Menu");
        this.customerName = name;
        this.customerPhone = phone;

        setLayout(new BorderLayout(15, 15));
        getContentPane().setBackground(cafeBeige);

        
        menuBar = new JMenuBar();
        optionsMenu = new JMenu("Options");
        clearItem = new JMenuItem("Clear Selection");
        exitItem = new JMenuItem("Exit");

        optionsMenu.add(clearItem);
        optionsMenu.add(exitItem);
        menuBar.add(optionsMenu);
        setJMenuBar(menuBar);

        clearItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                resetSelection();
            }
        });

        exitItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

       
        welcomeLabel = new JLabel("Welcome, " + customerName + "! Select your order:", SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 16));
        welcomeLabel.setForeground(espressoBrown);
        add(welcomeLabel, BorderLayout.NORTH);

       
        menuPanel = new JPanel(new GridLayout(5, 2, 10, 15));
        menuPanel.setBackground(cafeBeige);

        itemHeader = new JLabel("  Menu Item");
        itemHeader.setFont(new Font("Arial", Font.BOLD, 14));
        itemHeader.setForeground(espressoBrown);

        qtyHeader = new JLabel("Quantity");
        qtyHeader.setFont(new Font("Arial", Font.BOLD, 14));
        qtyHeader.setForeground(espressoBrown);

        menuPanel.add(itemHeader);
        menuPanel.add(qtyHeader);

        espressoBox = new JCheckBox("Espresso - $2.0");
        styleCheckBox(espressoBox);
        espressoQty = new JTextField("1", 5);

        latteBox = new JCheckBox("Caramel Latte - $3.5");
        styleCheckBox(latteBox);
        latteQty = new JTextField("1", 5);

        cakeBox = new JCheckBox("Chocolate Cake - $4.0");
        styleCheckBox(cakeBox);
        cakeQty = new JTextField("1", 5);

        burgerBox = new JCheckBox("Cafe Burger - $5.5");
        styleCheckBox(burgerBox);
        burgerQty = new JTextField("1", 5);

        menuPanel.add(espressoBox);
        menuPanel.add(espressoQty);
        menuPanel.add(latteBox);
        menuPanel.add(latteQty);
        menuPanel.add(cakeBox);
        menuPanel.add(cakeQty);
        menuPanel.add(burgerBox);
        menuPanel.add(burgerQty);

        add(menuPanel, BorderLayout.CENTER);

       
        bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        bottomPanel.setBackground(cafeBeige);

        cartStatusLabel = new JLabel("Cart Total: $0.0");
        cartStatusLabel.setFont(new Font("Arial", Font.BOLD, 14));
        cartStatusLabel.setForeground(espressoBrown);

        addToCartBtn = new JButton("Add to Cart");
        addToCartBtn.setBackground(espressoBrown);
        addToCartBtn.setForeground(Color.WHITE);
        addToCartBtn.setFont(new Font("Arial", Font.BOLD, 13));

        viewCartBtn = new JButton("View Cart ->");
        viewCartBtn.setBackground(new Color(46, 125, 50));
        viewCartBtn.setForeground(Color.WHITE);
        viewCartBtn.setFont(new Font("Arial", Font.BOLD, 13));

        bottomPanel.add(cartStatusLabel);
        bottomPanel.add(addToCartBtn);
        bottomPanel.add(viewCartBtn);

        add(bottomPanel, BorderLayout.SOUTH);

     
        addToCartBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                calculateCart();
            }
        });

        viewCartBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (selectedItems.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please select items and click 'Add to Cart' first!");
                } else {
                    new CartFrame(customerName, customerPhone, selectedItems, totalPrice);
                    dispose();
                }
            }
        });

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 420);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void styleCheckBox(JCheckBox box) {
        box.setBackground(cafeBeige);
        box.setForeground(espressoBrown);
        box.setFont(new Font("Arial", Font.PLAIN, 14));
        box.addMouseListener(this); 
    }

    private void calculateCart() {
        selectedItems = "";
        totalPrice = 0.0;

        try {
            if (espressoBox.isSelected()) {
                int qty = Integer.parseInt(espressoQty.getText());
                totalPrice += 2.0 * qty;
                selectedItems += "- Espresso x" + qty + " ($" + (2.0 * qty) + ")\n";
            }
            if (latteBox.isSelected()) {
                int qty = Integer.parseInt(latteQty.getText());
                totalPrice += 3.5 * qty;
                selectedItems += "- Caramel Latte x" + qty + " ($" + (3.5 * qty) + ")\n";
            }
            if (cakeBox.isSelected()) {
                int qty = Integer.parseInt(cakeQty.getText());
                totalPrice += 4.0 * qty;
                selectedItems += "- Chocolate Cake x" + qty + " ($" + (4.0 * qty) + ")\n";
            }
            if (burgerBox.isSelected()) {
                int qty = Integer.parseInt(burgerQty.getText());
                totalPrice += 5.5 * qty;
                selectedItems += "- Cafe Burger x" + qty + " ($" + (5.5 * qty) + ")\n";
            }

            if (selectedItems.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please check at least one item!");
            } else {
                cartStatusLabel.setText("Cart Total: $" + totalPrice);
                JOptionPane.showMessageDialog(null, "Cart Updated Successfully!");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Please enter valid numbers for quantities!");
        }
    }

    private void resetSelection() {
        espressoBox.setSelected(false);
        latteBox.setSelected(false);
        cakeBox.setSelected(false);
        burgerBox.setSelected(false);
        espressoQty.setText("1");
        latteQty.setText("1");
        cakeQty.setText("1");
        burgerQty.setText("1");
        selectedItems = "";
        totalPrice = 0.0;
        cartStatusLabel.setText("Cart Total: $0.0");
    }


    @Override
    public void mouseEntered(MouseEvent e) {
        JCheckBox source = (JCheckBox) e.getSource();
        source.setBackground(hoverLatte);
    }

    @Override
    public void mouseExited(MouseEvent e) {
        JCheckBox source = (JCheckBox) e.getSource();
        source.setBackground(cafeBeige);
    }

    @Override
    public void mouseClicked(MouseEvent e) {}

    @Override
    public void mousePressed(MouseEvent e) {}

    @Override
    public void mouseReleased(MouseEvent e) {}

    public static void main(String[] args) {
        new MenuFrame("Hamzeh", "0790000000");
    }
}