public class Team {
    private final String name;
    private final FootballPlayer[] players;
    private int count;

    public Team(String name, int capacity) {
        if (name == null || name.equals("")) {
            throw new IllegalArgumentException("Team name must not be empty");
        }
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        this.name = name;
        this.players = new FootballPlayer[capacity];
        this.count = 0;
    }

    public String getName() {
        return name;
    }

    public int getCount() {
        return count;
    }

    public boolean isFull() {
        return count == players.length;
    }

    public boolean isEmpty() {
        return count == 0;
    }


    public boolean add(FootballPlayer player) {
        if (player == null) {
            throw new IllegalArgumentException("Player must not be null");
        }
        if (isFull() || findById(player.getId()) != null) {
            return false;
        }
        players[count] = player;
        count++;
        return true;
    }


    public boolean removeById(int id) {
        for (int i = 0; i < count; i++) {
            if (players[i].getId() == id) {

                for (int j = i; j < count - 1; j++) {
                    players[j] = players[j + 1];
                }
                players[count - 1] = null;
                count--;
                return true;
            }
        }
        return false;
    }


    public FootballPlayer findById(int id) {
        for (int i = 0; i < count; i++) {
            if (players[i].getId() == id) {
                return players[i];
            }
        }
        return null;
    }


    public FootballPlayer findByName(String playerName) {
        for (int i = 0; i < count; i++) {
            if (players[i].getName().equals(playerName)) {
                return players[i];
            }
        }
        return null;
    }


    public double averageMarketValue() {
        if (isEmpty()) {
            return 0;
        }
        double sum = 0;
        for (int i = 0; i < count; i++) {
            sum += players[i].getMarketValue();
        }
        return sum / count;
    }
    public FootballPlayer getTopScorer() {
        if (isEmpty()) {
            return null;
        }
        FootballPlayer best = players[0];
        for (int i = 1; i < count; i++) {
            if (players[i].getGoals() > best.getGoals()) {
                best = players[i];
            }
        }
        return best;
    }


    public FootballPlayer[] getAvailablePlayers() {
        int size = 0;
        for (int i = 0; i < count; i++) {
            if (players[i].isAvailable()) {
                size++;
            }
        }
        FootballPlayer[] result = new FootballPlayer[size];
        int index = 0;
        for (int i = 0; i < count; i++) {
            if (players[i].isAvailable()) {
                result[index] = players[i];
                index++;
            }
        }
        return result;
    }

    public void printAll() {
        if (isEmpty()) {
            System.out.println("The team is empty");
            return;
        }
        for (int i = 0; i < count; i++) {
            System.out.println(players[i]);
        }
    }

    @Override
    public String toString() {
        return "Team " + name + ": " + count + " of " + players.length + " players";
    }
}
