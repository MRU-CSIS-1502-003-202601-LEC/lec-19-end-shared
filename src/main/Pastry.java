package main;

public class Pastry extends FoodItem {

    private boolean requiresWarming;

    public Pastry(String name, double price, boolean isVegan, boolean requiresWarming) {
        super(name, price, isVegan);
        this.requiresWarming = requiresWarming;
    }
}
