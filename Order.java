import java.util.ArrayList;

/**
 * The Order class represents a guest's complete order at Code Cafe.
 * It stores a list of MenuItem objects, tracks the running total,
 * and prints a summary of the order and total amount due.
 *
 * @author Elizabeth Hayes
 * @version 1.0
 * CS 131 Final Project: The Code Cafe Fall 2025
 */
public class Order {

    /** A list of all menu items in the order. */
    private ArrayList<MenuItem> items;

    /** The total price of all items in the order. */
    private double total;

    /**
     * The empty-argument constructor initializes the item list
     * and sets the total to 0.0.
     */
    public Order() {
        items = new ArrayList<MenuItem>();
        total = 0.0;
    }//end constructor

    /**
     * Adds a MenuItem to the order and updates the running total.
     *
     * @param item the MenuItem to be added to the order
     */
    public void addItem(MenuItem item) {
        items.add(item);
        total = total + item.getPrice();
    }//end addItem

    /**
     * Returns the current total price of the order.
     *
     * @return the total price of all items in the order
     */
    public double getTotal() {
        return total;
    }//end getTotal

    /**
     * Prints a summary of all items in the order and the final total.
     * Each item is listed with its name and price, and the total is formatted to two decimal places.
     */
    public void printSummary() {
        System.out.println("----- Order Summary -----");

        if (items.size() == 0) {
            System.out.println("No items in your order.");
        } else {
            int i = 0;
            while (i < items.size()) {
                MenuItem item = items.get(i);
                System.out.printf("- %s ($%.2f)\n", item.getName(), item.getPrice());
                i = i + 1;
            }
        }

        System.out.printf("\nTotal: $%.2f\n", total);
        System.out.println("-------------------------");
    }//end printSummary

    /**
     * Returns a String of the Order object, including the number of items and the total.
     *
     * @return a String with basic order information
     */
    @Override
    public String toString() {
        return "Order [items=" + items.size() + ", total=" + total + "]";
    }//end toString

}//end class




