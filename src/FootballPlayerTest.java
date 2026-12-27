public class FootballPlayerTest {
    public static void main(String[] args) {
        System.out.println("--- Normal cases ---");
        FootballPlayer a = new FootballPlayer("Arman", "Forward", 9, 10.0);
        FootballPlayer b = new FootballPlayer("Ruslan", 8);
        check("name is saved", a.getName().equals("Arman"));
        check("short constructor sets default position", b.getPosition().equals("Midfielder"));
        check("next player gets next ID", b.getId() == a.getId() + 1);
        a.scoreGoals(2);
        check("goals are added", a.getGoals() == 2);
        a.increaseValue(50);
        check("value grows by 50%", a.getMarketValue() == 15.0);

        Team team = new Team("Test", 2);
        team.add(a);
        team.add(b);
        check("average value is correct", team.averageMarketValue() == 8.0);
        check("top scorer is found", team.getTopScorer() == a);
        b.injure();
        check("injured player is filtered out", team.getAvailablePlayers().length == 1);
        check("injured player cannot score", !b.scoreGoals(1));

        System.out.println("--- Boundary cases ---");
        check("shirt number 1 is accepted", new FootballPlayer("Min", 1).getShirtNumber() == 1);
        check("shirt number 99 is accepted", new FootballPlayer("Max", 99).getShirtNumber() == 99);
        check("full team does not accept a player", !team.add(new FootballPlayer("Extra", 7)));
        check("player is removed by ID", team.removeById(a.getId()) && team.findById(a.getId()) == null);
        Team empty = new Team("Empty", 1);
        check("average of empty team is 0", empty.averageMarketValue() == 0);
        check("remove from empty team returns false", !empty.removeById(1));

        System.out.println("--- Invalid cases ---");
        try {
            new FootballPlayer("Wrong", 0);
            check("shirt number 0 is rejected", false);
        } catch (IllegalArgumentException e) {
            check("shirt number 0 is rejected", true);
        }
        try {
            new FootballPlayer("Wrong", 100);
            check("shirt number 100 is rejected", false);
        } catch (IllegalArgumentException e) {
            check("shirt number 100 is rejected", true);
        }
        try {
            new FootballPlayer("", 10);
            check("empty name is rejected", false);
        } catch (IllegalArgumentException e) {
            check("empty name is rejected", true);
        }
        try {
            a.setMarketValue(-1);
            check("negative value is rejected", false);
        } catch (IllegalArgumentException e) {
            check("negative value is rejected", true);
        }
        try {
            team.add(null);
            check("null player is rejected", false);
        } catch (IllegalArgumentException e) {
            check("null player is rejected", true);
        }
    }

    static void check(String name, boolean ok) {
        System.out.println((ok ? "PASS: " : "FAIL: ") + name);
    }
}
