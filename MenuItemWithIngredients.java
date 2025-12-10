import java.util.ArrayList;

/**
 * The MenuItemWithIngredients class extends MenuItem and adds support
 * for a list of ingredients. It is used for items that can be customized
 * by adding or removing ingredients, such as salads and entrees.
 *
 * @author Elizabeth Hayes
 * @version 1.0
 * CS 131 Final Project: The Code Cafe Fall 2025
 */
public class MenuItemWithIngredients extends MenuItem {

    /** The list of ingredients included in this menu item. */
    protected ArrayList<String> ingredients;

    /**
     * Constructs a MenuItemWithIngredients with a given name, price,
     * and list of ingredients.
     *
     * @param n   the name of the menu item
     * @param p   the price of the menu item
     * @param ing the list of ingredients included in the item
     */
    public MenuItemWithIngredients(String n, double p, ArrayList<String> ing) {
        super(n, p);
        ingredients = ing;
    }//end constructor

    /**
     * Returns the full list of ingredients for this menu item.
     *
     * @return the ArrayList of ingredient names
     */
    public ArrayList<String> getIngredients() {
        return ingredients;
    }//end getIngredients

    /**
     * Adds a new ingredient to the ingredients list.
     *
     * @param ingredient the ingredient to add
     */
    public void addIngredient(String ingredient) {
        ingredients.add(ingredient);
    }//end addIngredient

    /**
     * Removes an ingredient from the ingredients list if it exists.
     *
     * @param ingredient the ingredient to remove
     */
    public void removeIngredient(String ingredient) {
        ingredients.remove(ingredient);
    }//end removeIngredient

    /**
     * Prints all ingredients currently in this menu item, one per line.
     */
    public void printIngredients() {
        System.out.println("Ingredients for " + name + ":");
        int i = 0;
        while (i < ingredients.size()) {
            System.out.println("- " + ingredients.get(i));
            i = i + 1;
        }
    }//end printIngredients

    /**
     * Returns a String representation of the item including its name,
     * price, and ingredient list size.
     *
     * @return a String with basic ingredient item information
     */
    @Override
    public String toString() {
        return "MenuItemWithIngredients [name=" + name + ", price=" + price
                + ", ingredientsCount=" + ingredients.size() + "]";
    }//end toString

}//end class

