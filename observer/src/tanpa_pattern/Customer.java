package tanpa_pattern;

public class Customer {

    private String name;

    public Customer(String name) {
        this.name = name;
    }

    public void sendNotification(String productName, int newStock) {
        if (newStock == 0) {
            System.out.println(name + " : Produk " + productName + " habis!");
        } else {
            System.out.println(name + " : Stok " + productName + " kini " + newStock + " unit.");
        }
    }
}
