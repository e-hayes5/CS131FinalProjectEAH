import java.util.ArrayList;

/**
 * The Salad class represents a customizable salad menu item.
 * It extends MenuItemWithIngredients and provides factory-style
 * static methods to create different types of salads with
 * default ingredients and prices.
 *
 * @author Elizabeth Hayes
 * @version 1.0
 * CS 131 Final Project: The Code Cafe Fall 2025
 */
public class Salad extends MenuItemWithIngredients {

    /**
     * Constructs a Salad with the given name, price, and ingredients.
     * This constructor is private because salads are created through
     * the static factory methods.
     *
     * @param n   the name of the salad
     * @param p   the price of the salad
     * @param ing the default ingredients for the salad
     */
    private Salad(String n, double p, ArrayList<String> ing) {
        super(n, p, ing);
    }//end constructor

    /**
     * Creates and returns a Caesar Salad with default ingredients.
     *
     * @return a Salad object representing a Caesar Salad
     */
    public static Salad setCaesar() {
        ArrayList<String> ing = new ArrayList<String>();
        ing.add("Romaine Lettuce");
        ing.add("Croutons");
        ing.add("Parmesan Cheese");
        ing.add("Caesar Dressing");
        return new Salad("Caesar Salad", 10.0, ing);
    }//end setCaesar

    /**
     * Creates and returns a Spring Salad with default ingredients.
     *
     * @return a Salad object representing a Spring Salad
     */
    public static Salad setSpring() {
        ArrayList<String> ing = new ArrayList<String>();
        ing.add("Spinach");
        ing.add("Strawberries");
        ing.add("Apples");
        ing.add("Pecans");
        ing.add("Goat Cheese");
        ing.add("Vinaigrette");
        return new Salad("Spring Salad", 12.0, ing);
    }//end setSpring

    /**
     * Creates and returns a House Salad with default ingredients.
     *
     * @return a Salad object representing a House Salad
     */
    public static Salad setHouse() {
        ArrayList<String> ing = new ArrayList<String>();
        ing.add("Mixed Greens");
        ing.add("Cheddar Cheese");
        ing.add("Bacon");
        ing.add("Cucumber");
        ing.add("Tomato");
        ing.add("Carrot");
        ing.add("Croutons");
        ing.add("Ranch");
        return new Salad("House Salad", 11.0, ing);
    }//end setHouse

}//end class

