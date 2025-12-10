/**
 * The MenuItem class represents a basic item on the Code Cafe menu.
 * It stores a name and a price, and is used as a superclass for
 * more specific item types such as drinks, pastries, salads, and entrees.
 *
 * @author Elizabeth Hayes
 * @version 1.0
 * CS 131 Final Project: The Code Cafe Fall 2025
 */
public class MenuItem {

    /** The name of the menu item. */
    protected String name;

    /** The price of the menu item. */
    protected double price;

    /**
     * Constructs a MenuItem with the specified name and price.
     *
     * @param n the name of the menu item
     * @param p the price of the menu item
     */
    public MenuItem(String n, double p) {
        name = n;
        price = p;
    }//end constructor

    /**
     * Returns the name of the menu item.
     *
     * @return the current name of the item
     */
    public String getName() {
        return name;
    }//end getName

    /**
     * Returns the price of the menu item.
     *
     * @return the current price of the item
     */
    public double getPrice() {
        return price;
    }//end getPrice

    /**
     * Returns a String representation of the MenuItem.
     *
     * @return a String including the name and price
     */
    @Override
    public String toString() {
        return "MenuItem [name=" + name + ", price=" + price + "]";
    }//end toString

}//end class


