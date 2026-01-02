package Restaurant;

import java.io.*;

class Bill {
    private Order order;
    public Bill(Order order) { this.order = order; }

    public void printBill() {
        double subtotal = order.calculateTotal();
        double tax = subtotal * 0.1;
        double total = subtotal + tax;
        System.out.println("Customer: " + order.getCustomer().getName());
        for (MenuItem item : order.getItems())
            System.out.println("- " + item.getName() + ": $" + String.format("%.2f", item.getPrice()));
        System.out.println("Subtotal: $" + String.format("%.2f", subtotal));
        System.out.println("Tax (10%): $" + String.format("%.2f", tax));
        System.out.println("Total: $" + String.format("%.2f", total));
    }


    public void saveBillToFile() {
        try (FileWriter fw = new FileWriter("bills.txt", true);
             PrintWriter pw = new PrintWriter(fw)) {

            double subtotal = order.calculateTotal();
            double tax = subtotal * 0.1;
            double total = subtotal + tax;

            pw.println("Customer: " + order.getCustomer().getName());
            for (MenuItem item : order.getItems())
                pw.println("- " + item.getName() + ": $" + String.format("%.2f", item.getPrice()));
            pw.println("Subtotal: $" + String.format("%.2f", subtotal));
            pw.println("Tax (10%): $" + String.format("%.2f", tax));
            pw.println("Total: $" + String.format("%.2f", total));
            pw.println("----------------------");

            System.out.println("✅ Bill saved to file.");

        } catch (IOException e) {
            System.out.println("Error saving bill: " + e.getMessage());
        }
    }


    public static void readBillsFromFile() {
        try (BufferedReader br = new BufferedReader(new FileReader("bills.txt"))) {
            String line;
            System.out.println("\nSaved Bills:");
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("No previous bills found.");
        }
    }
}