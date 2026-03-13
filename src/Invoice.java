import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;

public class Invoice {
    String customer;
    String invoiceName;
    HashMap<Product, Integer> items;
    double subTotal;
    double taxes;
    double total;
    final double taxRate = 0.07;

    public Invoice() {
        this.customer = "";
        this.invoiceName = "";
        this.items = new HashMap<>();
        this.subTotal = 0;
        this.taxes = 0;
        this.total = 0;
    }

    public void addItem(Product product, int count) {
        this.items.put(product, count);
    }

    public String getDisplay() {
        getSubTotal();
        getTaxes();
        getTotal();

        DecimalFormat df = new DecimalFormat("0.00");
        StringBuilder sb = new StringBuilder();
        String doubleLine = "=============================\n";

        sb.append(String.format("%20s \n\n", "Invoice: " + invoiceName));
        sb.append(String.format("%-10s \n", customer));
        sb.append(doubleLine);

        sb.append(String.format("%-10s %3s %7s %6s \n\n", "Item", "Qty", "Price", "Total"));
        for (Map.Entry<Product, Integer> entry : this.items.entrySet()) {
            String name = entry.getKey().description;
            double price = entry.getKey().price;
            int count = entry.getValue();
            double entryTotal = price * count;

            sb.append(String.format("%-10s %3s %7s %6s \n", name, count, df.format(price), df.format(entryTotal)));
        }

        sb.append(doubleLine);
        sb.append(String.format("%-10s \n", "Amount Due: " + df.format(total)));

        return sb.toString();
    }

    private void getSubTotal() {
        for(Map.Entry<Product, Integer> entry : this.items.entrySet()) {
            this.subTotal += entry.getKey().price * entry.getValue();
        }
    }

    private void getTaxes() {
        this.taxes = this.subTotal * taxRate;
    }

    private void getTotal() {
        this.total = subTotal + taxes;
    }

    public void setInvoiceName(String newName) {
        this.invoiceName = newName;
    }
    public void setCustomer(String newCustomer) {
        this.customer = newCustomer;
    }
}
