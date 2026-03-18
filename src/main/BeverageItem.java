package main;

public class BeverageItem extends MenuItem {

    private boolean isIced;

    public BeverageItem(String name, double price, boolean isIced) {
        super(name, price);
        this.isIced = isIced;
    }

    public void drink() {
        System.out.println("Slurrrrrp...");
    }

    @Override
    public void prepare() {
        super.prepare();
        if (isIced) {
            System.out.println("So chill!");
        } else {
            System.out.println("Piping hot!");
        }
    }

}
