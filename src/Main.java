public class Main {
    public static void main(String[] args) {
        System.out.println("=== 1. Empty team ===");
        Team team = new Team("Astana Stars", 4);
        System.out.println(team);
        System.out.println("Team name: " + team.getName());
        System.out.println("Is empty: " + team.isEmpty());
        team.printAll();
        System.out.println("Average value: " + team.averageMarketValue());
        System.out.println("Top scorer: " + team.getTopScorer());

        System.out.println("\n=== 2. Create and add players ===");
        FootballPlayer arman = new FootballPlayer("Arman", "Forward", 9, 10.0);
        FootballPlayer daniyar = new FootballPlayer("Daniyar", "Goalkeeper", 1, 4.0);
        FootballPlayer timur = new FootballPlayer("Timur", "Defender", 5, 6.0);
        FootballPlayer ruslan = new FootballPlayer("Ruslan", 8); // short constructor
        System.out.println("Add Arman: " + team.add(arman));
        System.out.println("Add Arman again: " + team.add(arman));
        System.out.println("Add Daniyar: " + team.add(daniyar));
        System.out.println("Add Timur: " + team.add(timur));
        System.out.println("Add Ruslan: " + team.add(ruslan));
        team.printAll();

        System.out.println("\n=== 3. Full team ===");
        FootballPlayer extra = new FootballPlayer("Extra", 20);
        System.out.println("Is full: " + team.isFull());
        System.out.println("Add one more player: " + team.add(extra));

        System.out.println("\n=== 4. Getters and setters ===");
        ruslan.setName("Ruslan B.");
        ruslan.setPosition("Forward");
        ruslan.setShirtNumber(10);
        ruslan.setMarketValue(2.0);
        System.out.println("ID: " + ruslan.getId());
        System.out.println("Name: " + ruslan.getName());
        System.out.println("Position: " + ruslan.getPosition());
        System.out.println("Shirt number: " + ruslan.getShirtNumber());
        System.out.println("Market value: " + ruslan.getMarketValue());

        System.out.println("\n=== 5. Player behaviour ===");
        System.out.println("Arman scores 3: " + arman.scoreGoals(3));
        System.out.println("Timur scores 1: " + timur.scoreGoals(1));
        System.out.println("Arman goals: " + arman.getGoals());
        arman.increaseValue(50);
        System.out.println("Arman value after +50%: " + arman.getMarketValue());
        System.out.println("Timur gets injured: " + timur.injure());
        System.out.println("Timur is available: " + timur.isAvailable());
        System.out.println("Injured Timur scores: " + timur.scoreGoals(1));

        System.out.println("\n=== 6. Search ===");
        System.out.println("Find by ID 2: " + team.findById(2));
        System.out.println("Find by name 'Arman': " + team.findByName("Arman"));
        System.out.println("Find by ID 999: " + team.findById(999));

        System.out.println("\n=== 7. Statistics and filter ===");
        System.out.println("Average value: " + team.averageMarketValue());
        System.out.println("Top scorer: " + team.getTopScorer());
        System.out.println("Available players:");
        for (FootballPlayer player : team.getAvailablePlayers()) {
            System.out.println("  " + player);
        }
        System.out.println("Timur recovers: " + timur.recover());
        System.out.println("Available now: " + team.getAvailablePlayers().length);

        System.out.println("\n=== 8. Remove by ID ===");
        System.out.println("Remove ID 2: " + team.removeById(2));
        System.out.println("Remove ID 999: " + team.removeById(999));
        System.out.println("Players left: " + team.getCount());
        team.printAll();

        System.out.println("\n=== 9. Validation ===");
        try {
            new FootballPlayer("Wrong", "Forward", 100, 5.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
        try {
            arman.setMarketValue(-1);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
        try {
            new Team("No places", 0);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
        System.out.println("The program continues to work");
    }
}
