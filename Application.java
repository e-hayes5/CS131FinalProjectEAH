import java.util.Scanner;

/**
 * The Application class runs the Code Cafe program.
 * It interacts with the guest through the console, guides them
 * through each course (salads, entrees, pastries, and drinks),
 * and uses an Order object to track items and the running total.
 *
 * @author Elizabeth Hayes
 * @version 1.0
 * CS 131 Final Project: The Code Cafe Fall 2025
 */
public class Application {

    /**
     * The main method starts the Code Cafe application, prompts the
     * guest about dining or just drinks, and then walks through
     * each course step by step.
     */
    public static void main(String[] args) {

        Scanner scnr = new Scanner(System.in);
        Order order = new Order();

        System.out.println("Cody: Welcome to the Code Cafe, where you code your own order!");

       String userResponse = null;
        boolean validDiningInput = false;

        // ---------- Try/catch around the dining / drinks prompt ----------
        while (!validDiningInput) {
            System.out.println("Cody: Will you be dining today? Type 'Yes' or 'Just Drinks'.");

            try {
                userResponse = scnr.nextLine();

                // If the input is not exactly one of the valid options, treat it like an error
                if (!userResponse.equals("Yes") && !userResponse.equals("Just Drinks")) {
                    throw new IllegalArgumentException("Invalid response for dining choice.");
                }

                validDiningInput = true;

            } catch (IllegalArgumentException e) {
                System.out.println("Cody: Uh oh! That felt like a syntax error in code.");
                System.out.println("Cody: In programming, tiny details matter—uppercase letters, spaces,");
                System.out.println("      and exact spelling all have to be just right.");
                System.out.println("Cody: Please try again and type exactly 'Yes' or 'Just Drinks'.");
            }
        }

        boolean isDining = userResponse.equals("Yes");

        // ---------- Salad Course ----------
        if (isDining) {
            handleSaladCourse(scnr, order);
        } else {
            System.out.println("Cody: Got it, we'll skip food and go straight to drinks later.");
        }

        // ---------- Entree Course ----------
        if (isDining) {
            handleEntreeCourse(scnr, order);
        }

        // ---------- Pastry Course ----------
        if (isDining) {
            handlePastryCourse(scnr, order);
        }

        // ---------- Drink Course ----------
        handleDrinkCourse(scnr, order);

        // ---------- Order Summary ----------
        order.printSummary();
        System.out.println("Cody: Please head to the counter to pay and pick up your order!");
        System.out.println("Cody: Thanks for coding with me! Come back soon!");

        scnr.close();
    }//end main

    /**
     * Handles the salad course for the table. The method allows the
     * guest(s) to order multiple salads, customize ingredients,
     * and optionally add protein for an extra charge.
     *
     * @param scnr  the Scanner used to read user input
     * @param order the Order object to which salads and add-ons are added
     */
    private static void handleSaladCourse(Scanner scnr, Order order) {
        System.out.println("Cody: Would anyone like a salad to start? (Yes/No)");

        String saladChoice = null;
        boolean validSaladInput = false;

        while (!validSaladInput) {
            try {
                saladChoice = scnr.nextLine();

                if (!saladChoice.equals("Yes") && !saladChoice.equals("No")) {
                    throw new IllegalArgumentException();
                }

                validSaladInput = true;

            } catch (IllegalArgumentException e) {
                System.out.println("Cody: Tiny syntax slip! Please type exactly 'Yes' or 'No'.");
                System.out.println("Cody: Coding—and ordering—works best when we're precise!");
                System.out.println("Cody: Try again:");
            }
        }

        if (saladChoice.equals("No")) {
            System.out.println("Cody: No salads for the table? No problem!");
            return;
        }

        boolean moreSalads = true;

        while (moreSalads) {
            System.out.println("Cody: Here are your salad options:");
            System.out.println("1) Caesar Salad ($10.00)");
            System.out.println("   Ingredients: Romaine Lettuce, Croutons, Parmesan Cheese, Caesar Dressing");
            System.out.println("2) Spring Salad ($12.00)");
            System.out.println("   Ingredients: Spinach, Strawberries, Apples, Pecans, Goat Cheese, Vinaigrette");
            System.out.println("3) House Salad ($11.00)");
            System.out.println("   Ingredients: Mixed Greens, Cheddar Cheese, Bacon, Cucumber, Tomato, Carrot, Croutons, Ranch");
            System.out.println("Type 1, 2, or 3:");

            String saladNum = scnr.nextLine();
            while (!saladNum.equals("1") && !saladNum.equals("2") && !saladNum.equals("3")) {
                System.out.println("Cody: Please type 1, 2, or 3.");
                saladNum = scnr.nextLine();
            }

            Salad salad = null;
            if (saladNum.equals("1")) {
                salad = Salad.setCaesar();
            } else if (saladNum.equals("2")) {
                salad = Salad.setSpring();
            } else {
                salad = Salad.setHouse();
            }

            // Show ingredients and let them modify
            System.out.println("Cody: Here are the ingredients for this salad:");
            salad.printIngredients();

            // ----- Remove ingredient? -----
            System.out.println("Cody: Would you like to remove any ingredient? (Yes/No)");
            String removeAns = null;
            boolean validRemoveInput = false;

            while (!validRemoveInput) {
                try {
                    removeAns = scnr.nextLine();
                    if (!removeAns.equals("Yes") && !removeAns.equals("No")) {
                        throw new IllegalArgumentException();
                    }
                    validRemoveInput = true;

                } catch (IllegalArgumentException e) {
                    System.out.println("Cody: Oops! Remember, 'Yes' or 'No' only.");
                    System.out.println("Cody: Programming rule #47: syntax matters!");
                    System.out.println("Cody: Try again:");
                }
            }

            if (removeAns.equals("Yes")) {
                System.out.println("Cody: Type the ingredient exactly as shown to remove it:");
                String toRemove = scnr.nextLine();
                salad.removeIngredient(toRemove);
                System.out.println("Cody: Got it, I'll leave off " + toRemove + ".");
            }

            // ----- Add extra ingredient? -----
            System.out.println("Cody: Would you like to add an extra ingredient? (Yes/No)");
            String addAns = null;
            boolean validAddInput = false;

            while (!validAddInput) {
                try {
                    addAns = scnr.nextLine();
                    if (!addAns.equals("Yes") && !addAns.equals("No")) {
                        throw new IllegalArgumentException();
                    }
                    validAddInput = true;

                } catch (IllegalArgumentException e) {
                    System.out.println("Cody: Syntax reminder! Please answer 'Yes' or 'No'.");
                    System.out.println("Cody: Even Cody cares about capitalization and spelling!");
                    System.out.println("Cody: Try again:");
                }
            }

            if (addAns.equals("Yes")) {
                System.out.println("Cody: Type the extra ingredient you'd like to add:");
                String extra = scnr.nextLine();
                salad.addIngredient(extra);
                System.out.println("Cody: Yummy! I've added " + extra + " to this salad.");
            }

            // ----- Protein add-ons -----
            System.out.println("Cody: Would you like to add a protein to this salad? (Yes/No)");
            String proteinAns = null;
            boolean validProteinInput = false;

            while (!validProteinInput) {
                try {
                    proteinAns = scnr.nextLine();
                    if (!proteinAns.equals("Yes") && !proteinAns.equals("No")) {
                        throw new IllegalArgumentException();
                    }
                    validProteinInput = true;

                } catch (IllegalArgumentException e) {
                    System.out.println("Cody: Precision please! Type exactly 'Yes' or 'No'.");
                    System.out.println("Cody: Just like in Java, the computer only understands exact commands!");
                    System.out.println("Cody: Try again:");
                }
            }

            if (proteinAns.equals("Yes")) {
                System.out.println("Cody: Awesome! Here are the protein options:");
                System.out.println("1) Chicken (+$5.00)");
                System.out.println("2) Shrimp (+$6.00)");
                System.out.println("3) Steak (+$8.00)");
                System.out.println("Type 1, 2, or 3:");

                String proteinNum = scnr.nextLine();
                while (!proteinNum.equals("1") && !proteinNum.equals("2") && !proteinNum.equals("3")) {
                    System.out.println("Cody: Please type 1, 2, or 3.");
                    proteinNum = scnr.nextLine();
                }

                if (proteinNum.equals("1")) {
                    salad.addIngredient("Chicken");
                    order.addItem(new MenuItem("Add Chicken Protein", 5.0));
                    System.out.println("Cody: I've added chicken to this salad!");
                } else if (proteinNum.equals("2")) {
                    salad.addIngredient("Shrimp");
                    order.addItem(new MenuItem("Add Shrimp Protein", 6.0));
                    System.out.println("Cody: I've added shrimp to this salad!");
                } else {
                    salad.addIngredient("Steak");
                    order.addItem(new MenuItem("Add Steak Protein", 8.0));
                    System.out.println("Cody: I've added steak to this salad!");
                }
            }

            order.addItem(salad);
            System.out.printf("Cody: Salad added! Your total is now $%.2f\n", order.getTotal());

            // ----- Another salad? -----
            System.out.println("Cody: Would you like to order another salad for your table? (Yes/No)");
            String more = null;
            boolean validMoreSaladInput = false;

            while (!validMoreSaladInput) {
                try {
                    more = scnr.nextLine();
                    if (!more.equals("Yes") && !more.equals("No")) {
                        throw new IllegalArgumentException();
                    }
                    validMoreSaladInput = true;

                } catch (IllegalArgumentException e) {
                    System.out.println("Cody: That input didn't quite compile.");
                    System.out.println("Cody: Please respond with exactly 'Yes' or 'No'.");
                    System.out.println("Cody: Try again:");
                }
            }

            if (more.equals("No")) {
                moreSalads = false;
            }
        }
    }//end handleSaladCourse

    /**
     * Handles the entree course for the table. This method allows the
     * guest(s) to order multiple entrees, customize ingredients by
     * removing or adding items, and adds each entree to the Order.
     *
     * @param scnr  the Scanner used to read user input
     * @param order the Order object to which entrees are added
     */
    private static void handleEntreeCourse(Scanner scnr, Order order) {
        System.out.println("\nCody: Would anyone like an entree? (Yes/No)");

        String entreeChoice = null;
        boolean validEntreeInput = false;

        while (!validEntreeInput) {
            try {
                entreeChoice = scnr.nextLine();
                if (!entreeChoice.equals("Yes") && !entreeChoice.equals("No")) {
                    throw new IllegalArgumentException();
                }
                validEntreeInput = true;

            } catch (IllegalArgumentException e) {
                System.out.println("Cody: Syntax check! Please type exactly 'Yes' or 'No'.");
                System.out.println("Cody: Java is picky, and so is Cody!");
                System.out.println("Cody: Try again:");
            }
        }

        if (entreeChoice.equals("No")) {
            System.out.println("Cody: No entrees this time, okay!");
            return;
        }

        boolean moreEntrees = true;

        while (moreEntrees) {
            System.out.println("Cody: Entree options:");
            System.out.println("1) Grilled Chicken Sandwich ($15.00)");
            System.out.println("   Ingredients: Grilled Chicken Breast, Lettuce, Mayonnaise,");
            System.out.println("                Monterey Jack Cheese, Onion, Bacon, Tomato, Brioche Bun");
            System.out.println("2) Philly Cheesesteak ($16.00)");
            System.out.println("   Ingredients: Shaved Steak, Swiss Cheese, Grilled Onions, Peppers, Au Jus,");
            System.out.println("                Toasted Baguette, Mayonnaise");
            System.out.println("3) Brie Grilled Cheese ($13.00)");
            System.out.println("   Ingredients: Brie Cheese, Fig Preserves, Spinach, Bacon, Sourdough Bread");
            System.out.println("4) Shrimp Taco ($14.00)");
            System.out.println("   Ingredients: Seasoned Grilled Shrimp, Tomato, Lettuce, Sour Cream, Lime, Tortilla");
            System.out.println("Type 1, 2, 3, or 4:");

            String eNum = scnr.nextLine();
            while (!eNum.equals("1") && !eNum.equals("2") && !eNum.equals("3") && !eNum.equals("4")) {
                System.out.println("Cody: Please type 1, 2, 3, or 4.");
                eNum = scnr.nextLine();
            }

            Entree entree = null;
            if (eNum.equals("1")) {
                entree = Entree.setGrilledChicken();
            } else if (eNum.equals("2")) {
                entree = Entree.setPhilly();
            } else if (eNum.equals("3")) {
                entree = Entree.setBrieGrilledCheese();
            } else {
                entree = Entree.setShrimpTaco();
            }

            System.out.println("Cody: Here are the ingredients for this entree:");
            entree.printIngredients();

            // ----- Remove ingredient? -----
            System.out.println("Cody: Would you like to remove any ingredient? (Yes/No)");
            String removeAns = null;
            boolean validRemoveInput = false;

            while (!validRemoveInput) {
                try {
                    removeAns = scnr.nextLine();
                    if (!removeAns.equals("Yes") && !removeAns.equals("No")) {
                        throw new IllegalArgumentException();
                    }
                    validRemoveInput = true;

                } catch (IllegalArgumentException e) {
                    System.out.println("Cody: Oops! That input didn't follow the 'Yes' or 'No' rule.");
                    System.out.println("Cody: Just like in Java, Cody only understands exact commands.");
                    System.out.println("Cody: Try again:");
                }
            }

            if (removeAns.equals("Yes")) {
                System.out.println("Cody: Type the ingredient exactly as shown to remove it:");
                String toRemove = scnr.nextLine();
                entree.removeIngredient(toRemove);
                System.out.println("Cody: You got it, I'll hold the " + toRemove + ".");
            }

            // ----- Add extra ingredient? -----
            System.out.println("Cody: Would you like to add an extra ingredient? (Yes/No)");
            String addAns = null;
            boolean validAddInput = false;

            while (!validAddInput) {
                try {
                    addAns = scnr.nextLine();
                    if (!addAns.equals("Yes") && !addAns.equals("No")) {
                        throw new IllegalArgumentException();
                    }
                    validAddInput = true;

                } catch (IllegalArgumentException e) {
                    System.out.println("Cody: Syntax reminder! Please answer 'Yes' or 'No'.");
                    System.out.println("Cody: Capital letters and spelling count here too!");
                    System.out.println("Cody: Try again:");
                }
            }

            if (addAns.equals("Yes")) {
                System.out.println("Cody: Type the extra ingredient you'd like to add:");
                String extra = scnr.nextLine();
                entree.addIngredient(extra);
                System.out.println("Cody: I've added " + extra + " to this entree.");
            }

            order.addItem(entree);
            System.out.printf("Cody: Entree added! Current total: $%.2f\n", order.getTotal());

            // ----- Another entree? -----
            System.out.println("Cody: Would you like to order another entree for your table? (Yes/No)");
            String more = null;
            boolean validMoreEntreeInput = false;

            while (!validMoreEntreeInput) {
                try {
                    more = scnr.nextLine();
                    if (!more.equals("Yes") && !more.equals("No")) {
                        throw new IllegalArgumentException();
                    }
                    validMoreEntreeInput = true;

                } catch (IllegalArgumentException e) {
                    System.out.println("Cody: That response didn’t quite pass the compiler.");
                    System.out.println("Cody: Please type exactly 'Yes' or 'No'.");
                    System.out.println("Cody: Try again:");
                }
            }

            if (more.equals("No")) {
                moreEntrees = false;
            }
        }
    }//end handleEntreeCourse

    /**
     * Handles the pastry course for the table. This method allows the
     * guest(s) to order multiple pastries and adds each selected pastry
     * to the Order without ingredient modifications.
     *
     * @param scnr  the Scanner used to read user input
     * @param order the Order object to which pastries are added
     */
    private static void handlePastryCourse(Scanner scnr, Order order) {
        System.out.println("\nCody: Would anyone like a pastry? (Yes/No)");

        String pastryChoice = null;
        boolean validPastryInput = false;

        while (!validPastryInput) {
            try {
                pastryChoice = scnr.nextLine();
                if (!pastryChoice.equals("Yes") && !pastryChoice.equals("No")) {
                    throw new IllegalArgumentException();
                }
                validPastryInput = true;

            } catch (IllegalArgumentException e) {
                System.out.println("Cody: That didn’t quite match my 'Yes' or 'No' expectations.");
                System.out.println("Cody: Think of this like code: exact text matters!");
                System.out.println("Cody: Try again:");
            }
        }

        if (pastryChoice.equals("No")) {
            System.out.println("Cody: No dessert? More for me ;)");
            return;
        }

        boolean morePastries = true;

        while (morePastries) {
            System.out.println("Cody: Pastry options:");
            System.out.println("1) Butter Croissant ($4.00)");
            System.out.println("2) Chocolate Croissant ($5.00)");
            System.out.println("3) Almond Croissant ($5.00)");
            System.out.println("4) Raspberry Tart ($6.00)");
            System.out.println("5) Chocolate Chip Cookie ($3.00)");
            System.out.println("6) Brownie ($4.00)");
            System.out.println("Type 1-6:");

            String pNum = scnr.nextLine();
            while (!pNum.equals("1") && !pNum.equals("2") && !pNum.equals("3")
                    && !pNum.equals("4") && !pNum.equals("5") && !pNum.equals("6")) {

                System.out.println("Cody: Please type a number 1-6.");
                pNum = scnr.nextLine();
            }

            Pastry pastry = null;
            if (pNum.equals("1")) {
                pastry = Pastry.setButterCroissant();
            } else if (pNum.equals("2")) {
                pastry = Pastry.setChocolateCroissant();
            } else if (pNum.equals("3")) {
                pastry = Pastry.setAlmondCroissant();
            } else if (pNum.equals("4")) {
                pastry = Pastry.setRaspberryTart();
            } else if (pNum.equals("5")) {
                pastry = Pastry.setCookie();
            } else {
                pastry = Pastry.setBrownie();
            }

            order.addItem(pastry);
            System.out.printf("Cody: Pastry added! Current total: $%.2f\n", order.getTotal());

            // ----- Another pastry? -----
            System.out.println("Cody: Would you like to order another pastry for your table? (Yes/No)");
            String more = null;
            boolean validMorePastryInput = false;

            while (!validMorePastryInput) {
                try {
                    more = scnr.nextLine();
                    if (!more.equals("Yes") && !more.equals("No")) {
                        throw new IllegalArgumentException();
                    }
                    validMorePastryInput = true;

                } catch (IllegalArgumentException e) {
                    System.out.println("Cody: That answer didn’t compile.");
                    System.out.println("Cody: Please respond with exactly 'Yes' or 'No'.");
                    System.out.println("Cody: Try again:");
                }
            }

            if (more.equals("No")) {
                morePastries = false;
            }
        }
    }//end handlePastryCourse

    /**
     * Handles the drink course for the table. This method allows the
     * guest(s) to order multiple drinks, non-alcoholic or alcoholic,
     * and adds each drink to the Order.
     *
     * @param scnr  the Scanner used to read user input
     * @param order the Order object to which drinks are added
     */
    private static void handleDrinkCourse(Scanner scnr, Order order) {
        System.out.println("\nCody: Would anyone like a drink? (Yes/No)");

        String drinkChoice = null;
        boolean validDrinkInput = false;

        while (!validDrinkInput) {
            try {
                drinkChoice = scnr.nextLine();
                if (!drinkChoice.equals("Yes") && !drinkChoice.equals("No")) {
                    throw new IllegalArgumentException();
                }
                validDrinkInput = true;

            } catch (IllegalArgumentException e) {
                System.out.println("Cody: That input didn’t compile!");
                System.out.println("Cody: Please answer with 'Yes' or 'No' exactly.");
                System.out.println("Cody: Try again:");
            }
        }

        if (drinkChoice.equals("No")) {
            System.out.println("Cody: No drinks this time? That's okay!");
            return;
        }

        boolean moreDrinks = true;

        while (moreDrinks) {
            System.out.println("Cody: Here are our drink options:");
            System.out.println("1) Coffee ($3.00) - Non-alcoholic");
            System.out.println("2) Iced Tea ($3.00) - Non-alcoholic");
            System.out.println("3) Lemonade ($4.00) - Non-alcoholic");
            System.out.println("4) Hot Chocolate ($4.00) - Non-alcoholic");
            System.out.println("5) Mimosa ($7.00) - Alcoholic");
            System.out.println("6) Bloody Mary ($8.00) - Alcoholic");
            System.out.println("7) House Red Wine ($9.00) - Alcoholic");
            System.out.println("8) House White Wine ($9.00) - Alcoholic");
            System.out.println("Type 1-8:");

            String dNum = scnr.nextLine();
            while (!dNum.equals("1") && !dNum.equals("2") && !dNum.equals("3") && !dNum.equals("4")
                    && !dNum.equals("5") && !dNum.equals("6") && !dNum.equals("7") && !dNum.equals("8")) {

                System.out.println("Cody: Please type a number 1-8.");
                dNum = scnr.nextLine();
            }

            Drink drink = null;
            if (dNum.equals("1")) {
                drink = Drink.setCoffee();
            } else if (dNum.equals("2")) {
                drink = Drink.setIcedTea();
            } else if (dNum.equals("3")) {
                drink = Drink.setLemonade();
            } else if (dNum.equals("4")) {
                drink = Drink.setHotChocolate();
            } else if (dNum.equals("5")) {
                drink = Drink.setMimosa();
            } else if (dNum.equals("6")) {
                drink = Drink.setBloodyMary();
            } else if (dNum.equals("7")) {
                drink = Drink.setHouseRedWine();
            } else {
                drink = Drink.setHouseWhiteWine();
            }

            order.addItem(drink);
            System.out.printf("Cody: Drink added! Current total: $%.2f\n", order.getTotal());

            // ----- Another drink? -----
            System.out.println("Cody: Would you like to order another drink for your table? (Yes/No)");
            String more = null;
            boolean validMoreDrinkInput = false;

            while (!validMoreDrinkInput) {
                try {
                    more = scnr.nextLine();
                    if (!more.equals("Yes") && !more.equals("No")) {
                        throw new IllegalArgumentException();
                    }
                    validMoreDrinkInput = true;

                } catch (IllegalArgumentException e) {
                    System.out.println("Cody: Looks like a small syntax bug!");
                    System.out.println("Cody: Please answer with exactly 'Yes' or 'No'.");
                    System.out.println("Cody: Try again:");
                }
            }

            if (more.equals("No")) {
                moreDrinks = false;
            }
        }
    }//end handleDrinkCourse

}//end class
