/**
 * The Drink class represents a beverage menu item. It extends
 * MenuItem and adds an indicator whether the drink is
 * alcoholic or non-alcoholic. It also provides static methods
 * to create each specific drink with a fixed price.
 *
 * @author Elizabeth Hayes
 * @version 1.0
 * CS 131 Final Project: The Code Cafe Fall 2025
 */
public class Drink extends MenuItem {

    /** Indicates whether the drink contains alcohol. */
    private boolean alcoholic;

    /**
     * Constructs a Drink with the given name, price, and alcoholic flag.
     *
     * @param n            the name of the drink
     * @param p            the price of the drink
     * @param isAlcoholic  true if the drink is alcoholic, false otherwise
     */
    private Drink(String n, double p, boolean isAlcoholic) {
        super(n, p);
        alcoholic = isAlcoholic;
    }//end constructor

    /**
     * Returns whether this drink is alcoholic.
     *
     * @return true if the drink is alcoholic; false otherwise
     */
    public boolean isAlcoholic() {
        return alcoholic;
    }//end isAlcoholic

    /**
     * Creates and returns a Coffee drink (non-alcoholic).
     *
     * @return a Drink object representing Coffee
     */
    public static Drink setCoffee() {
        return new Drink("Coffee", 3.0, false);
    }//end setCoffee

    /**
     * Creates and returns an Iced Tea drink (non-alcoholic).
     *
     * @return a Drink object representing Iced Tea
     */
    public static Drink setIcedTea() {
        return new Drink("Iced Tea", 3.0, false);
    }//end setIcedTea

    /**
     * Creates and returns a Lemonade drink (non-alcoholic).
     *
     * @return a Drink object representing Lemonade
     */
    public static Drink setLemonade() {
        return new Drink("Lemonade", 4.0, false);
    }//end setLemonade

    /**
     * Creates and returns a Hot Chocolate drink (non-alcoholic).
     *
     * @return a Drink object representing Hot Chocolate
     */
    public static Drink setHotChocolate() {
        return new Drink("Hot Chocolate", 4.0, false);
    }//end setHotChocolate

    /**
     * Creates and returns a Mimosa drink (alcoholic).
     *
     * @return a Drink object representing a Mimosa
     */
    public static Drink setMimosa() {
        return new Drink("Mimosa", 7.0, true);
    }//end setMimosa

    /**
     * Creates and returns a Bloody Mary drink (alcoholic).
     *
     * @return a Drink object representing a Bloody Mary
     */
    public static Drink setBloodyMary() {
        return new Drink("Bloody Mary", 8.0, true);
    }//end setBloodyMary

    /**
     * Creates and returns a House Red Wine drink (alcoholic).
     *
     * @return a Drink object representing House Red Wine
     */
    public static Drink setHouseRedWine() {
        return new Drink("House Red Wine", 9.0, true);
    }//end setHouseRedWine

    /**
     * Creates and returns a House White Wine drink (alcoholic).
     *
     * @return a Drink object representing House White Wine
     */
    public static Drink setHouseWhiteWine() {
        return new Drink("House White Wine", 9.0, true);
    }//end setHouseWhiteWine

    /**
     * Returns a String representation of the Drink.
     *
     * @return a String including the name, price, and alcoholic flag
     */
    @Override
    public String toString() {
        return "Drink [name=" + name + ", price=" + price 
                + ", alcoholic=" + alcoholic + "]";
    }//end toString

}//end class

