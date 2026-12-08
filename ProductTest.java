import java.util.Scanner;

public class ProductTest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("How many products? ");
        int count = input.nextInt();
        input.nextLine();

        Product[] products = new Product[count];

        for (int i = 0; i < products.length; i++) {
            System.out.print("Product " + (i + 1) + " Name: ");
            String name = input.nextLine();

            System.out.print("Product " + (i + 1) + " Price: ");
            double price = input.nextDouble();

            System.out.print("Product " + (i + 1) + " Quantity: ");
            int quantity = input.nextInt();
            input.nextLine();

            products[i] = new Product(name, price, quantity);
        }

        System.out.println("\n--- Product Details ---");
        for (Product product : products) {
            product.displayDetails();
        }

        double totalInventoryValue = 0;
        for (Product product : products) {
            totalInventoryValue += product.getTotalValue();
        }

        System.out.println("Total Inventory Value: " + totalInventoryValue);

        Product highestValueProduct = products[0];
        for (int i = 1; i < products.length; i++) {
            if (products[i].getTotalValue() > highestValueProduct.getTotalValue()) {
                highestValueProduct = products[i];
            }
        }

        System.out.println("Product with Highest Total Value: "
                + highestValueProduct.getName()
                + " (" + highestValueProduct.getTotalValue() + ")");

        int outOfStockCount = 0;
        for (Product product : products) {
            if (product.getStockStatus().equals("Out of Stock")) {
                outOfStockCount++;
            }
        }

        System.out.println("Number of Out of Stock Products: " + outOfStockCount);

        input.close();
    }
}