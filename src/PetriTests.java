public class PetriTests {
    private static int passed = 0, failed = 0;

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
        // Normal cases
        Microbe m1 = new Microbe("Bob", "E.coli", 60, 2.0);
        check("normal constructor sets fields", m1.getName().equals("Bob") && m1.getEnergy() == 60 && m1.getSize() == 2.0);
        check("metabolism rounds up correctly", new Microbe("A", "B", 50, 1.5).metabolism() == 5);
        m1.eat(20);
        check("eat increases energy", m1.getEnergy() == 80);

        Microbe daughter = m1.divide();
        check("divide splits energy and increments gen",
                daughter != null && m1.getEnergy() == 40 && daughter.getEnergy() == 40
                        && daughter.getGeneration() == 2 && daughter.getName().equals("Bob-g2"));

        // Boundary cases
        Microbe mZero = new Microbe("Zero", "E.coli", 0, 0.5);
        check("energy 0 stays alive until live()", mZero.isAlive() && mZero.getEnergy() == 0);
        mZero.live();
        check("live() kills microbe at 0 energy", !mZero.isAlive() && mZero.getEnergy() == 0);

        Microbe mMax = new Microbe("Max", "E.coli", 90, 10.0);
        mMax.eat(50);
        check("energy is capped at 100", mMax.getEnergy() == 100);

        Microbe mOdd = new Microbe("Odd", "E.coli", 81, 1.0);
        Microbe dOdd = mOdd.divide();
        check("odd energy 81 divides to 40 and 40", mOdd.getEnergy() == 40 && dOdd.getEnergy() == 40);

        // Invalid cases
        Microbe invalid = new Microbe("   ", null, -10, Double.NaN);
        check("invalid constructor args fall back to defaults",
                invalid.getName().equals("microbe") && invalid.getSpecies().equals("unknown")
                        && invalid.getEnergy() == 50 && invalid.getSize() == 1.0);

        check("setName rejects blank string", !invalid.setName("  ") && invalid.getName().equals("microbe"));
        check("setSize rejects out of range", !invalid.setSize(10.5) && invalid.getSize() == 1.0);

        PetriDish dish = new PetriDish("", 0);
        check("invalid dish defaults to 'dish' and capacity 10",
                dish.getLabel().equals("dish") && dish.getCapacity() == 10 && !dish.add(null));

        System.out.println("\nPassed: " + passed + ", Failed: " + failed);
    }
}
