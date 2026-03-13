import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class InvoiceFrame extends JFrame {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {InvoiceFrame frame = new InvoiceFrame();});
    }

    JPanel mainPanel;
    JPanel invoicePanel;
    JPanel buttonPanel;
    JPanel textInputPanel;

    JLabel titleLabel;

    JButton submitButton;
    JButton exitButton;
    JButton clearButton;

    JLabel invoiceNameLabel;
    JTextField invoiceNameField;

    JLabel addressLabel;
    JTextField addressTextField;

    JLabel itemNameLabel;
    JLabel itemCountLabel;
    JLabel itemPriceLabel;
    JTextField itemName;
    JTextField itemPrice;
    JTextField itemCount;
    JButton addItemButton;

    JTextArea invoiceText;
    JScrollPane invoiceScroller;

    Font titleFont = new Font("Sans-Serif", Font.BOLD, 40);
    Font invoiceFont = new Font(Font.MONOSPACED, Font.PLAIN, 14);

    Invoice invoice = new Invoice();

    public InvoiceFrame() {
        setupMainPanel();
        setupInvoicePanel();
        setupButtonPanel();
        setFrameOptions();
    }

    private void setFrameOptions() {
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        int width = (int) (screen.width * .6);
        int height = (int) (screen.height * .5);
        this.setSize(width, height);
        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }

    private void setupMainPanel() {
        mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBorder(new EmptyBorder(10, 10, 20, 10));
        titleLabel = new JLabel("Invoice GUI", SwingConstants.CENTER);
        titleLabel.setFont(titleFont);
        mainPanel.add(titleLabel, BorderLayout.NORTH);
        this.add(mainPanel);
    }

    private void setupInvoicePanel() {
        invoicePanel = new JPanel(new GridBagLayout());
        textInputPanel = new JPanel();
        textInputPanel.setLayout(new BoxLayout(textInputPanel, BoxLayout.Y_AXIS));

        JPanel invoiceWrapper = new JPanel();
        invoiceNameLabel = new JLabel("Invoice Name:");
        invoiceNameField = new JTextField(20);
        invoiceWrapper.add(invoiceNameLabel);
        invoiceWrapper.add(invoiceNameField);
        textInputPanel.add(invoiceWrapper);

        JPanel addressWrapper = new JPanel();
        addressLabel = new JLabel("Address:");
        addressTextField = new JTextField(20);
        addressWrapper.add(addressLabel);
        addressWrapper.add(addressTextField);
        textInputPanel.add(addressWrapper);

        JPanel itemAddPanel = new JPanel();
        itemNameLabel = new JLabel("Item Name:");
        itemAddPanel.add(itemNameLabel);
        itemName = new JTextField(10);
        itemAddPanel.add(itemName);
        itemCountLabel = new JLabel("Item Count:");
        itemAddPanel.add(itemCountLabel);
        itemCount = new JTextField(3);
        itemAddPanel.add(itemCount);
        itemPriceLabel = new JLabel("Item Price:");
        itemAddPanel.add(itemPriceLabel);
        itemPrice = new JTextField(5);
        itemAddPanel.add(itemPrice);
        addItemButton = new JButton("Add");
        itemAddPanel.add(addItemButton);

        invoiceText = new JTextArea(12, 30);
        invoiceText.setEditable(false);
        invoiceText.setMargin(new Insets(0, 10, 0, 0));
        invoiceText.setFont(invoiceFont);
        invoiceScroller = new JScrollPane(invoiceText);

        addItemButton.addActionListener((ActionEvent ae) -> {addItem();});

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.weightx = 0;
        gbc.weighty = 0;
        gbc.anchor = GridBagConstraints.NORTH;

        textInputPanel.add(itemAddPanel);
        invoicePanel.add(textInputPanel, gbc);
        invoicePanel.add(invoiceScroller, gbc);
        mainPanel.add(invoicePanel, BorderLayout.CENTER);
    }

    private void setupButtonPanel() {
        buttonPanel = new JPanel(new GridBagLayout());
        submitButton = new JButton("Submit");
        clearButton = new JButton("Clear");
        exitButton = new JButton("Exit");

        submitButton.addActionListener((ActionEvent ae) -> {submitInvoice();} );
        clearButton.addActionListener((ActionEvent ae) -> {clearInvoice();});
        exitButton.addActionListener((ActionEvent ae) -> {System.exit(0);});

        buttonPanel.add(submitButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(exitButton);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
    }

    private void addItem() {
        if (itemName.getText().isEmpty() || itemCount.getText().isEmpty() || itemPrice.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Invalid item. Try again.");
            return;
        }
        Product product = new Product(itemName.getText(), Double.parseDouble(itemPrice.getText()));
        invoice.addItem(product, Integer.parseInt(itemCount.getText()));
        itemName.setText("");
        itemPrice.setText("");
        itemCount.setText("");
    }

    private void submitInvoice() {
        String invoiceName = invoiceNameField.getText();
        String address = addressTextField.getText();

        if (invoiceName.isEmpty() || address.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Must enter a name and address.");
            return;
        }

        invoice.setInvoiceName(invoiceName);
        invoice.setCustomer(address);

        invoiceText.setText(invoice.getDisplay());
    }

    private void clearInvoice() {
        invoiceText.setText("");
        addressTextField.setText("");
        invoiceNameField.setText("");
        itemName.setText("");
        itemPrice.setText("");
        itemCount.setText("");

        invoice = new Invoice();
    }
}
