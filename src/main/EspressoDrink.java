package main;

public class EspressoDrink extends BeverageItem {

    private int numOfShots;

    public EspressoDrink(String name, double price, boolean isIced, int numOfShots) {
        super(name, price, isIced);
        this.numOfShots = numOfShots;
    }
}
