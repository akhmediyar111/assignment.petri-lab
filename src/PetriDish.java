
public class PetriDish {

    // Fields
    private final String label;
    private final Microbe[] slots;
    private int count;
    private int tickNumber;

    // Constructor
    public PetriDish(String label, int capacity) {

        if (label == null || label.isBlank()) {
            this.label = "dish";
        } else {
            this.label = label;
        }

        if (capacity < 1 || capacity > 100) {
            capacity = 10;
        }

        this.slots = new Microbe[capacity];
        this.count = 0;
        this.tickNumber = 0;
    }

    // Getters
    public String getLabel() {
        return label;
    }

    public int getCount() {
        return count;
    }

    public int getTickNumber() {
        return tickNumber;
    }

    public int getCapacity() {
        return slots.length;
    }

    // Add microbe
    public boolean add(Microbe m) {

        if (m == null || count >= slots.length) {
            return false;
        }

        slots[count] = m;
        count++;

        return true;
    }

    // Get microbe by index
    public Microbe get(int index) {

        if (index < 0 || index >= count) {
            return null;
        }

        return slots[index];
    }

    // Feed all microbes
    public void feedAll(int portion) {

        for (int i = 0; i < count; i++) {
            slots[i].eat(portion);
        }
    }

    // Move simulation one tick
    public int tick() {

        tickNumber++;

        int before = count;

        // Step 1: all old microbes live
        for (int i = 0; i < before; i++) {
            slots[i].live();
        }

        // Step 2: microbes divide
        int daughtersAdded = 0;

        for (int i = 0; i < before; i++) {

            Microbe daughter = slots[i].divide();

            if (daughter != null && add(daughter)) {
                daughtersAdded++;
            }
        }

        return daughtersAdded;
    }

    // Count living microbes
    public int countAlive() {

        int aliveCount = 0;

        for (int i = 0; i < count; i++) {

            if (slots[i].isAlive()) {
                aliveCount++;
            }
        }

        return aliveCount;
    }

    // Find strongest microbe
    public Microbe strongest() {

        Microbe strongest = null;

        for (int i = 0; i < count; i++) {

            Microbe current = slots[i];

            if (current.isAlive()) {

                if (strongest == null ||
                        current.getEnergy() > strongest.getEnergy()) {

                    strongest = current;
                }
            }
        }

        return strongest;
    }

    // Calculate average energy
    public double averageEnergy() {

        int totalEnergy = 0;
        int aliveCount = 0;

        for (int i = 0; i < count; i++) {

            if (slots[i].isAlive()) {

                totalEnergy += slots[i].getEnergy();
                aliveCount++;
            }
        }

        if (aliveCount == 0) {
            return 0.0;
        }

        return (double) totalEnergy / aliveCount;
    }

    // Remove dead microbes
    public int removeDead() {

        int oldCount = count;
        int newCount = 0;

        for (int i = 0; i < oldCount; i++) {

            if (slots[i].isAlive()) {

                slots[newCount] = slots[i];
                newCount++;
            }
        }

        // Clear empty cells
        for (int i = newCount; i < oldCount; i++) {
            slots[i] = null;
        }

        int removed = oldCount - newCount;

        count = newCount;

        return removed;
    }

    // Print report
    public void printReport() {

        System.out.println("--- " + label
                + " | tick " + tickNumber
                + " | " + countAlive()
                + " alive / " + count
                + " in dish (capacity " + slots.length + ") ---");

        for (int i = 0; i < count; i++) {
            System.out.println("  " + slots[i]);
        }
    }

    // Convert dish to String
    @Override
    public String toString() {

        return String.format(
                "%s: %d/%d microbes, %d alive, avg energy %.1f",
                label,
                count,
                slots.length,
                countAlive(),
                averageEnergy()
        );
    }
}
