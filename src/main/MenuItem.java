package main;

public class MenuItem {

    private String name;
    private double price;

    public MenuItem(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void prepare() {
        System.out.printf("Preparing a %s - only $%.2f!%n", name, price);
    }
}
