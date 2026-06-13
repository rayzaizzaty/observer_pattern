package tanpa_pattern;


import java.util.ArrayList;
import java.util.List;
public class ProductStock {

    private String productName;
    private int stock;
    private List<Customer> customers = new ArrayList<>();

    public ProductStock(String productName, int stock) {
        this.productName = productName;
        this.stock = stock;
    }

    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    public void setStock(int newStock) {
        this.stock = newStock;
        System.out.println("\nStok '" + productName + "' diperbarui menjadi " + newStock);

        for (Customer c : customers) {
            c.sendNotification(productName, newStock);
        }
    }
}

