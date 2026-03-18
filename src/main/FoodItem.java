package main;

public class FoodItem extends MenuItem {

    private boolean isVegan;

    public FoodItem(String name, double price, boolean isVegan) {
        super(name, price);
        this.isVegan = isVegan;
    }

    public void eat() {
        System.out.println("Nom nom nom....");
    }

    @Override
    public void prepare() {
        System.out.printf("Preparing a delicious %s.%n", getName());
    }

}
