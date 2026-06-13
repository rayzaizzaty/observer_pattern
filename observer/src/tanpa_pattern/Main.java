package tanpa_pattern;

public class Main {
    public static void main(String[] args) {
        ProductStock smartphone = new ProductStock("Smartphone XYZ", 100);

        Customer budi = new Customer("Budi");
        Customer siti = new Customer("Siti");

        smartphone.addCustomer(budi);
        smartphone.addCustomer(siti);

        System.out.println(">>> SKENARIO 1: Stok berkurang");
        smartphone.setStock(5);

        System.out.println("\n>>> SKENARIO 2: Stok habis");
        smartphone.setStock(0);

        System.out.println("\n>>> SKENARIO 3: Stok diisi ulang");
        smartphone.setStock(50);
    }

}
