package Restaurant;

import java.util.Scanner;

public class Manager {

    private final String user_id = "admin";
    private final String password = "1234";

    private Menu menu;
    private Scanner sc = new Scanner(System.in);

    public Manager(Menu menu) {
        this.menu = menu;
    }

    public void loginAndManage() {

        System.out.print("Enter Manager ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Password: ");
        String pass = sc.nextLine();

        if (!id.equals(user_id) || !pass.equals(password)) {
            System.out.println("Invalid login credentials!");
            return;
        }

        int choice;

        do {
            System.out.println("\n===== MANAGER PANEL =====");
            System.out.println("1. Add item");
            System.out.println("2. Remove item");
            System.out.println("3. Update item price");
            System.out.println("4. View menu");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addItem();
                    break;
                case 2:
                    removeItem();
                    break;
                case 3:
                    updatePrice();
                    break;
                case 4:
                    menu.displayMenu();
                    break;
                case 5:
                    System.out.println("Exiting Manager Panel...");
                    break;
                default:
                    System.out.println("Invalid option!");
            }
        } while (choice != 5);
    }

    private void addItem() {
        System.out.print("Enter item name: ");
        String name = sc.nextLine();

        System.out.print("Enter price: ");
        double price = sc.nextDouble();
        sc.nextLine();

        System.out.print("Type (1-Food, 2-Drink): ");
        int type = sc.nextInt();
        sc.nextLine();

        MenuItem item = (type == 1)
                ? new FoodItem(name, price)
                : new DrinkItem(name, price);

        menu.addItem(item);
        System.out.println("Item added successfully.");
    }

    private void removeItem() {
        System.out.print("Enter item name to remove: ");
        String name = sc.nextLine();

        if (menu.removeItem(name))
            System.out.println("Item removed successfully.");
        else
            System.out.println("Item not found.");
    }

    private void updatePrice() {
        System.out.print("Enter item name: ");
        String name = sc.nextLine();

        System.out.print("Enter new price: ");
        double price = sc.nextDouble();
        sc.nextLine();

        if (menu.updatePrice(name, price))
            System.out.println("Price updated successfully.");
        else
            System.out.println("Item not found.");
    }
}


