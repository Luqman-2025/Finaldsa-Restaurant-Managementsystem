package Restaurant;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Menu menu = new Menu();
        Manager manager = new Manager(menu);

        // Initial menu items
        menu.addItem(new FoodItem("Burger", 250));
        menu.addItem(new FoodItem("Pizza", 500));
        menu.addItem(new DrinkItem("Cola", 100));
        menu.addItem(new DrinkItem("Water", 60));

        while (true) {
            System.out.println("\n===== RESTAURANT SYSTEM =====");
            System.out.println("1. Customer");
            System.out.println("2. Manager");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    handleCustomer(sc, menu);
                    break;

                case 2:
                    manager.loginAndManage();
                    break;

                case 3:
                    System.out.println("System terminated.");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // customer flow here
    private static void handleCustomer(Scanner sc, Menu menu) {

        System.out.print("Enter customer name: ");
        String name = sc.nextLine();

        Customer customer = new Customer(name);
        Order order = new Order(customer);

        while (true) {
            menu.displayMenu();
            System.out.print("Enter item name to order (or 'done'): ");
            String itemName = sc.nextLine();

            if (itemName.equalsIgnoreCase("done"))
                break;

            int index = SearchUtil.binarySearch(menu.getItems(), itemName);
            if (index != -1) {
                MenuItem item = menu.getItems().get(index);
                order.addItem(item);
                System.out.println(item.prepare());
            } else {
                System.out.println("Item not found.");
            }
        }

        Bill bill = new Bill(order);
        bill.printBill();
        bill.saveBillToFile();

        System.out.println("\nPayment Method:");
        System.out.println("1. Cash");
        System.out.println("2. Card");
        int payChoice = sc.nextInt();
        sc.nextLine();

        Payment payment = (payChoice == 1)
                ? new CashPayment()
                : new CardPayment();

        payment.pay(order.calculateTotal());
    }
}





