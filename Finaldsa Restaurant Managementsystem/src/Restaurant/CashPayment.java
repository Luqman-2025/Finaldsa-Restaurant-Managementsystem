package Restaurant;

class CashPayment implements Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Paid $" + String.format("%.2f", amount) + " in cash.");
    }
}
