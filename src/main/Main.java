package main;

public class Main {

    public static void main(String[] args) {

        // Standard creation of a Pastry
        // You should understand how initializaton of all the instance variables
        // will happen, thanks to the super() calls involved.
        Pastry pastry = new Pastry("cream puff", 7.50, false, false);

        // ⚠️ Not-Overriden Methods
        // Let's work with some of the not-overriden methods: eat() and drink().
        BeverageItem flatWhite = new BeverageItem("flat white", 5.25, false);

        // Can we do this? Why or why not?
        // flatWhite.drink();

        EspressoDrink doubleEspresso = new EspressoDrink("double shot", 6.20, false, 2);
        // Can we do this? There isn't a drink() method in EspressoDrink, right?...
        // doubleEspresso.drink();

        // How about this? There isn't a eat() method in EspressoDrink, right?
        // But there *is* an eat() in the hierarchy, so maybe it's ok?....
        // doubleEspresso.eat();

        // ⚠️ Overriden Methods
        // We've brought in a prepare() at the MenuItem level, and then
        // overridden it in both FoodItem and BeverageItem.
        MenuItem item = new MenuItem("thingie", 2.50);

        // What will happen when we call these? Try and predict!
        // item.prepare();
        // pastry.prepare();
        // doubleEspresso.prepare();

        // ⚠️ Upcasting
        // Notice how the compiler is totally ok with this, because the thing
        // on the right-hand side (a BeverageItem object) IS-A MenuItem: the
        // compiler is happy to store a reference to any subclass object (like a
        // BeverageItem or Pastry) in a superclass (like MenuItem) reference variable.
        //
        // This process of putting a reference to an object lower in a hierarchy
        // into a "higher up the hierarchy" variable is called upcasting.
        MenuItem menuItemThatsaBev = new BeverageItem("plain old drip coffee", 2.20, false);

        // Can we do this?
        // menuItemThatsaBev.getName();

        // How about this? If so, WHICH prepare will run?
        // menuItemThatsaBev.prepare();

        // How about this? Why or why not?
        // menuItemThatsaBev.drink();

    }

}
