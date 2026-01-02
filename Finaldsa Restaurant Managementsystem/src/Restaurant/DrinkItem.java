package Restaurant;

class DrinkItem extends MenuItem {
    public DrinkItem(String name, double price) { super(name, price); }
    @Override
    public String prepare() { return "Drink Served: " + getName(); }
}

