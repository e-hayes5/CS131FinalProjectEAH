/**
 * The Pastry class represents a premade pastry menu item with
 * no ingredient modifications. It extends MenuItem and provides
 * static methods to create different pastries at fixed prices.
 *
 * @author Elizabeth Hayes
 * @version 1.0
 * CS 131 Final Project: The Code Cafe Fall 2025
 */
public class Pastry extends MenuItem {

    /**
     * Constructs a Pastry with the specified name and price.
     *
     * @param n the name of the pastry
     * @param p the price of the pastry
     */
    private Pastry(String n, double p) {
        super(n, p);
    }//end constructor

    /**
     * Creates and returns a Butter Croissant pastry.
     *
     * @return a Pastry object representing a Butter Croissant
     */
    public static Pastry setButterCroissant() {
        return new Pastry("Butter Croissant", 4.0);
    }//end setButterCroissant

    /**
     * Creates and returns a Chocolate Croissant pastry.
     *
     * @return a Pastry object representing a Chocolate Croissant
     */
    public static Pastry setChocolateCroissant() {
        return new Pastry("Chocolate Croissant", 5.0);
    }//end setChocolateCroissant

    /**
     * Creates and returns an Almond Croissant pastry.
     *
     * @return a Pastry object representing an Almond Croissant
     */
    public static Pastry setAlmondCroissant() {
        return new Pastry("Almond Croissant", 5.0);
    }//end setAlmondCroissant

    /**
     * Creates and returns a Raspberry Tart pastry.
     *
     * @return a Pastry object representing a Raspberry Tart
     */
    public static Pastry setRaspberryTart() {
        return new Pastry("Raspberry Tart", 6.0);
    }//end setRaspberryTart

    /**
     * Creates and returns a Chocolate Chip Cookie pastry.
     *
     * @return a Pastry object representing a Chocolate Chip Cookie
     */
    public static Pastry setCookie() {
        return new Pastry("Chocolate Chip Cookie", 3.0);
    }//end setCookie

    /**
     * Creates and returns a Brownie pastry.
     *
     * @return a Pastry object representing a Brownie
     */
    public static Pastry setBrownie() {
        return new Pastry("Brownie", 4.0);
    }//end setBrownie

}//end class


