public class FootballPlayer {
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 99;

    private static int nextId = 1;

    private final int id;
    private String name;
    private String position;
    private int shirtNumber;
    private double marketValue;
    private int goals;
    private boolean injured;

    public FootballPlayer(String name, String position, int shirtNumber, double marketValue) {
        setName(name);
        setPosition(position);
        setShirtNumber(shirtNumber);
        setMarketValue(marketValue);
        this.goals = 0;
        this.injured = false;

        this.id = nextId++;
    }

    public FootballPlayer(String name, int shirtNumber) {
        this(name, "Midfielder", shirtNumber, 1.0);
    }



    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPosition() {
        return position;
    }

    public int getShirtNumber() {
        return shirtNumber;
    }

    public double getMarketValue() {
        return marketValue;
    }

    public int getGoals() {
        return goals;
    }


    public void setName(String name) {
        if (name == null || name.equals("")) {
            throw new IllegalArgumentException("Name must not be empty");
        }
        this.name = name;
    }

    public void setPosition(String position) {
        if (!"Goalkeeper".equals(position) && !"Defender".equals(position)
                && !"Midfielder".equals(position) && !"Forward".equals(position)) {
            throw new IllegalArgumentException("Unknown position: " + position);
        }
        this.position = position;
    }

    public void setShirtNumber(int shirtNumber) {
        if (shirtNumber < MIN_NUMBER || shirtNumber > MAX_NUMBER) {
            throw new IllegalArgumentException("Shirt number must be from 1 to 99");
        }
        this.shirtNumber = shirtNumber;
    }

    public void setMarketValue(double marketValue) {
        if (marketValue < 0) {
            throw new IllegalArgumentException("Market value must not be negative");
        }
        this.marketValue = marketValue;
    }


    public boolean isAvailable() {
        return !injured;
    }

    public boolean scoreGoals(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Goals must be positive");
        }
        if (injured) {
            return false;
        }
        goals += amount;
        return true;
    }


    public boolean injure() {
        if (injured) {
            return false;
        }
        injured = true;
        return true;
    }


    public boolean recover() {
        if (!injured) {
            return false;
        }
        injured = false;
        return true;
    }

    public void increaseValue(double percent) {
        if (percent <= 0) {
            throw new IllegalArgumentException("Percent must be positive");
        }
        marketValue += marketValue * percent / 100;
    }

    @Override
    public String toString() {
        return "#" + id + " " + name + " (" + position + ", No. " + shirtNumber
                + "), value: " + marketValue + "M, goals: " + goals
                + ", " + (injured ? "injured" : "available");
    }
}
