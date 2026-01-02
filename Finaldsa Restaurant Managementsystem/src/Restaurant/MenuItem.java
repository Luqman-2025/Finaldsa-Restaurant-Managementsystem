package Restaurant;
abstract class MenuItem {
    private String name;
    private double price;

    public MenuItem(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    // added required for manager updating price
    public void setPrice(double price) {
        this.price = price;
    }

    public abstract String prepare();

    @Override
    public String toString() {
        return name + " - $" + String.format("%.2f", price);
    }
}


