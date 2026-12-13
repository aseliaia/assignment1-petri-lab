public class Main {
    public static void main(String[] args) {
        Microbe invalid = new Microbe("", "E.coli", 500, -3);
        System.out.println("Invalid input -> " + invalid);
        System.out.println();

        PetriDish dish = new PetriDish("Dish A", 12);

        dish.add(new Microbe("Assel", "E.coli", 70, 1.0));
        dish.add(new Microbe("Alpha", "E.coli", 65, 1.2));
        dish.add(new Microbe("Titan", "Bacillus", 40, 4.0));
        dish.add(new Microbe("Mini", "Bacillus", 55, 0.6));
        dish.add(new Microbe("Beta", "Streptococcus", 60, 2.0));
        dish.add(invalid);

        dish.printReport();
        System.out.println();

        for (int t = 1; t <= 8; t++) {
            if (t <= 2) {
                dish.feedAll(15);
            }
            dish.tick();
            dish.printReport();
            int removed = dish.removeDead();
            if (removed > 0) {
                System.out.println("Removed dead microbes: " + removed);
            }
            System.out.println();
        }

        System.out.println("Summary:");
        System.out.println(dish);
        System.out.println("Strongest: " + dish.strongest());
        System.out.printf("Average energy: %.1f%n", dish.averageEnergy());
    }
}
