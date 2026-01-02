package Restaurant;

import java.util.ArrayList;
import java.util.List;

class Order {
    private Customer customer;
    private List<MenuItem> items = new ArrayList<>();
    public Order(Customer customer) { this.customer = customer; }
    public void addItem(MenuItem item) { items.add(item); }
    public double calculateTotal() {
        double total = 0;
        for (MenuItem item : items) total += item.getPrice();
        return total;
    }
    public List<MenuItem> getItems() { return items; }
    public Customer getCustomer() { return customer; }
}


