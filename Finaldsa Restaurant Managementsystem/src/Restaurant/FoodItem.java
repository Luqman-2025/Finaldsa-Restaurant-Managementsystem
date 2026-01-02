package Restaurant;

class FoodItem extends MenuItem {
    public FoodItem(String name, double price) { super(name, price); }
    @Override
    public String prepare() { return "Cooking food: " + getName(); }
}





