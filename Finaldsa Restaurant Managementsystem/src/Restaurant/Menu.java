package Restaurant;

import java.util.ArrayList;

public class Menu {

    private ArrayList<MenuItem> items = new ArrayList<>();

    public void addItem(MenuItem item) {
        items.add(item);
        SortUtil.sortByName(items);
    }

    public boolean removeItem(String name) {
        SortUtil.sortByName(items);
        int index = SearchUtil.binarySearch(items, name);

        if (index != -1) {
            items.remove(index);
            return true;
        }
        return false;
    }

    public boolean updatePrice(String name, double newPrice) {
        SortUtil.sortByName(items);
        int index = SearchUtil.binarySearch(items, name);

        if (index != -1) {
            items.get(index).setPrice(newPrice);
            return true;
        }
        return false;
    }

    public void displayMenu() {
        System.out.println("\n------ MENU ------");
        for (MenuItem item : items) {
            System.out.println(item);
        }
    }

    public ArrayList<MenuItem> getItems() {
        return items;
    }
}


