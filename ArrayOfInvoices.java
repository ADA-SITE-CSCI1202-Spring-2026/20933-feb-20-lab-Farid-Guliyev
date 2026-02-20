
import java.util.Scanner;

public class ArrayOfInvoices {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("How many invoices do you want to enter? ");
        int n = scanner.nextInt();
        scanner.nextLine(); // consume newline

        Invoice[] invoices = new Invoice[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nInvoice " + (i + 1) + ":");

            System.out.print("Enter part number: ");
            String partNumber = scanner.nextLine();

            System.out.print("Enter part description: ");
            String partDescription = scanner.nextLine();

            System.out.print("Enter quantity: ");
            int quantity = scanner.nextInt();

            System.out.print("Enter price per item: ");
            double pricePerItem = scanner.nextDouble();
            scanner.nextLine(); // consume newline

            invoices[i] = new Invoice(partNumber, partDescription, quantity, pricePerItem);
        }

        System.out.println("\nAll Invoice Details:");
        for (Invoice inv : invoices) {
            System.out.println("Part Number: " + inv.getPartNumber() +
                               ", Description: " + inv.getPartDescription() +
                               ", Quantity: " + inv.getQuantity() +
                               ", Price per Item: " + inv.getPricePerItem() +
                               ", Invoice Amount: " + inv.getInvoiceAmount());
        }

        scanner.close();
    }
}