
public class Main {

    public static void main(String[] args) {

        // Create Petri dish
        PetriDish dish = new PetriDish("Dish A", 20);

        // Create invalid microbe
        Microbe invalid = new Microbe("", "E.coli", 500, -3);

        System.out.println("Invalid input -> " + invalid);

        // Create microbes
        dish.add(new Microbe("YourName", "E.coli", 95, 1.0));
        dish.add(new Microbe("Bob", "E.coli", 90, 1.0));
        dish.add(new Microbe("Bacillus", "B.subtilis", 86, 1.5));
        dish.add(new Microbe("Tiny", "E.coli", 75, 0.5));
        dish.add(new Microbe("Big", "B.subtilis", 20, 10.0));

        // Run 8 ticks
        for (int tick = 1; tick <= 8; tick++) {

            System.out.println("TICK " + tick);

            // Feed microbes during first 4 ticks
            if (tick >= 2 && tick <= 5) {
                dish.feedAll(25);
            }

            // Move time forward
            int daughters = dish.tick();

            System.out.println("Daughters added: " + daughters);

            // Print report
            dish.printReport();

            // Remove dead microbes
            dish.removeDead();

            System.out.println();
        }

        // Final results
        System.out.println("Final dish: " + dish);

        Microbe strongest = dish.strongest();

        if (strongest == null) {
            System.out.println("Strongest: none");
        } else {
            System.out.println("Strongest: " + strongest);
        }

        System.out.println("Average energy: " + dish.averageEnergy());
    }
}
