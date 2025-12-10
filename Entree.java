import java.util.ArrayList;

/**
 * The Entree class represents a customizable entree menu item.
 * It extends MenuItemWithIngredients and provides static methods
 * to create different types of entrees with default ingredients
 * and prices.
 *
 * @author Elizabeth Hayes
 * @version 1.0
 * CS 131 Final Project: The Code Cafe Fall 2025
 */
public class Entree extends MenuItemWithIngredients {

    /**
     * Constructs an Entree with the given name, price, and ingredients.
     * This constructor is private because entrees are created through
     * the static factory methods.
     *
     * @param n   the name of the entree
     * @param p   the price of the entree
     * @param ing the default ingredients for the entree
     */
    private Entree(String n, double p, ArrayList<String> ing) {
        super(n, p, ing);
    }//end constructor

    /**
     * Creates and returns a Grilled Chicken Sandwich entree
     * with default ingredients.
     *
     * @return an Entree object representing a Grilled Chicken Sandwich
     */
    public static Entree setGrilledChicken() {
        ArrayList<String> ing = new ArrayList<String>();
        ing.add("Grilled Chicken Breast");
        ing.add("Lettuce");
        ing.add("Mayonnaise");
        ing.add("Monterey Jack Cheese");
        ing.add("Onion");
        ing.add("Bacon");
        ing.add("Tomato");
        ing.add("Brioche Bun");
        return new Entree("Grilled Chicken Sandwich", 15.0, ing);
    }//end setGrilledChicken

    /**
     * Creates and returns a Philly Cheesesteak entree
     * with default ingredients.
     *
     * @return an Entree object representing a Philly Cheesesteak
     */
    public static Entree setPhilly() {
        ArrayList<String> ing = new ArrayList<String>();
        ing.add("Shaved Steak");
        ing.add("Swiss Cheese");
        ing.add("Grilled Onions");
        ing.add("Peppers");
        ing.add("Au Jus");
        ing.add("Toasted Baguette");
        ing.add("Mayonnaise");
        return new Entree("Philly Cheesesteak", 16.0, ing);
    }//end setPhilly

    /**
     * Creates and returns a Brie Grilled Cheese entree
     * with default ingredients.
     *
     * @return an Entree object representing a Brie Grilled Cheese
     */
    public static Entree setBrieGrilledCheese() {
        ArrayList<String> ing = new ArrayList<String>();
        ing.add("Brie Cheese");
        ing.add("Fig Preserves");
        ing.add("Spinach");
        ing.add("Bacon");
        ing.add("Sourdough Bread");
        return new Entree("Brie Grilled Cheese", 13.0, ing);
    }//end setBrieGrilledCheese

    /**
     * Creates and returns a Shrimp Taco entree with default ingredients.
     *
     * @return an Entree object representing a Shrimp Taco
     */
    public static Entree setShrimpTaco() {
        ArrayList<String> ing = new ArrayList<String>();
        ing.add("Seasoned Grilled Shrimp");
        ing.add("Tomato");
        ing.add("Lettuce");
        ing.add("Sour Cream");
        ing.add("Lime");
        ing.add("Tortilla");
        return new Entree("Shrimp Taco", 14.0, ing);
    }//end setShrimpTaco

}//end class


