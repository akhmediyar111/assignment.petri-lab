
public class PetriTests {

    private static int passed = 0;
    private static int failed = 0;

    // Test helper
    private static void check(String name, boolean condition) {

        if (condition) {
            passed++;
            System.out.println("PASS " + name);
        } else {
            failed++;
            System.out.println("FAIL " + name);
        }
    }

    public static void main(String[] args) {

        // NORMAL TESTS

        Microbe normal = new Microbe("Bob", "E.coli", 70, 1.0);

        check("valid energy",
                normal.getEnergy() == 70);

        check("valid size",
                normal.getSize() == 1.0);

        check("eat food",
                normal.eat(10) && normal.getEnergy() == 80);

        check("metabolism",
                new Microbe("A", "B", 50, 1.5).metabolism() == 5);

        check("divide",
                normal.divide() != null);


        // BOUNDARY TESTS

        Microbe zeroEnergy = new Microbe("Zero", "E.coli", 0, 0.5);

        check("zero energy",
                zeroEnergy.getEnergy() == 0);

        check("minimum size",
                zeroEnergy.getSize() == 0.5);

        Microbe maxEnergy = new Microbe("Max", "E.coli", 100, 10.0);

        check("maximum energy",
                maxEnergy.getEnergy() == 100);

        check("maximum size metabolism",
                maxEnergy.metabolism() == 30);

        check("energy limit",
                maxEnergy.eat(10) && maxEnergy.getEnergy() == 100);


        // INVALID TESTS

        Microbe invalid = new Microbe(" ", null, 101, 0.1);

        check("invalid name",
                invalid.getName().equals("microbe"));

        check("invalid species",
                invalid.getSpecies().equals("unknown"));

        check("invalid energy",
                invalid.getEnergy() == 50);

        check("invalid size",
                invalid.getSize() == 1.0);

        check("blank name rejected",
                !invalid.setName(" "));

        check("NaN size rejected",
                !invalid.setSize(Double.NaN));

        check("zero food rejected",
                !invalid.eat(0));


        // PETRI DISH TESTS

        PetriDish dish = new PetriDish("Test dish", 2);

        check("dish starts empty",
                dish.getCount() == 0);

        check("add microbe",
                dish.add(new Microbe("One", "A")));

        check("reject null",
                !dish.add(null));

        check("add second microbe",
                dish.add(new Microbe("Two", "B")));

        check("dish is full",
                !dish.add(new Microbe("Three", "A")));

        check("invalid index",
                dish.get(2) == null);

        check("tick number",
                dish.tick() >= 0 && dish.getTickNumber() == 1);


        // FINAL RESULTS

        System.out.println();

        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
    }
}
