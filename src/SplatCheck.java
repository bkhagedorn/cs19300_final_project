import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
/**
 * SplatCheck.java
 * 
 * A searchable database for information on Splatoon 3 teams, players, and matches.
 * 
 * @author Brayden Hagedorn
 * @version 11/28/2026
*/
public class SplatCheck {
    public static ArrayList<Player> players = new ArrayList<>();
    public static ArrayList<Team> teams = new ArrayList<>();
    public static ArrayList<Match> matches = new ArrayList<>();

    public static void main(String[] args) {
        loadData(); // getting data from the files....

        int input;

        OUTER:
        while (true) {
            IO.println("1) Display data");
            IO.println("2) Add data");
            IO.println("3) Edit data");
            IO.println("4) Remove data");
            IO.println("5) Save & Exit");

            try {
                input = Integer.parseInt(IO.readln("Enter your choice: "));

                switch (input) {
                    case 1 -> displayData();
                    case 2 -> addData();
                    case 3 -> editData();
                    case 4 -> removeData();
                    case 5 -> {
                        saveData();
                        IO.println("Data saved. Exiting...");
                        break OUTER;
                    }
                }
            } catch (NumberFormatException e) {
                IO.println("Invalid input. Please enter a number.");
            }

            IO.println();
        }
    }

    ///
    /// Functions for loading and saving data to files
    /// 
    
    @SuppressWarnings("unchecked")
    private static void loadData() {
        try {
            FileInputStream in = new FileInputStream("players.data");
            ObjectInputStream out = new ObjectInputStream(in);
            players = (ArrayList<Player>) out.readObject();
            out.close();
            in.close();

            in = new FileInputStream("teams.data");
            out = new ObjectInputStream(in);
            teams = (ArrayList<Team>) out.readObject();
            out.close();
            in.close();

            in = new FileInputStream("matches.data");
            out = new ObjectInputStream(in);
            matches = (ArrayList<Match>) out.readObject();
            out.close();
            in.close();
        } catch (IOException | ClassNotFoundException e) {
            saveData(); // create new files if they dont exist
        }
    }

    private static void saveData() {
        try {
            FileOutputStream in = new FileOutputStream("players.data");
            ObjectOutputStream out = new ObjectOutputStream(in);   
            out.writeObject(players);
            out.close();
            in.close();

            in = new FileOutputStream("teams.data");
            out = new ObjectOutputStream(in);
            out.writeObject(teams);
            out.close();
            in.close();

            in = new FileOutputStream("matches.data");
            out = new ObjectOutputStream(in);
            out.writeObject(matches);
            out.close();
            in.close();
        } catch (IOException e) {
            IO.println("Error saving data: " + e.getMessage());
        }
    }

    ///
    /// Functions for displaying, adding, and editing data
    /// 

    private static void displayData() {
        int input = 0;

        IO.println("1) Player");
        IO.println("2) Team");
        IO.println("3) Match");
                    
        try {
            input = Integer.parseInt(IO.readln("Enter your choice: "));
        } catch (NumberFormatException e) {
            IO.println("Invalid input. Please enter a number.");
        }

        switch (input) {
            case 1 -> { // display player data
                IO.println("1) View All");
                IO.println("2) Search by name");
                IO.println("3) Search by splashtag");

                try {
                    input = Integer.parseInt(IO.readln("Enter your choice: "));

                    switch (input) {
                        case 1 -> { // view all
                            for (Player player : players) {
                                IO.println();
                                IO.println("Splashtag: " + player.getSplashtag());
                            }   
                            break;
                        }
                        case 2 -> { // search by name
                            String name = IO.readln("Enter the player's name: ");

                            for (Player player : players) {
                                if (player.getSplashtag().startsWith(name)) {
                                    IO.println("Splashtag: " + player.getSplashtag());
                                    break;
                                }
                            }   
                            break;
                        }
                        case 3 -> { // search by splashtag
                            String splashtag = IO.readln("Enter the player's splashtag: ");

                            for (Player player : players) {
                                if (player.getSplashtag().equals(splashtag)) {
                                    IO.println("Splashtag: " + player.getSplashtag());
                                    break;
                                }
                            }   
                            break;
                        }
                        default -> {
                            break;
                        }
                    }
                } catch (NumberFormatException e) {
                    IO.println("Invalid input. Please enter a number.");
                }
                break;
            }
            case 2 -> { // display team data
                IO.println("1) View All");
                IO.println("2) Search by name");

                try {
                    input = Integer.parseInt(IO.readln("Enter your choice: "));

                    switch (input) {
                        case 1 -> { // view all
                            for (Team team : teams) {
                                IO.println();
                                IO.println("Team: " + team.getName());
                            }   
                            break;
                        }
                        case 2 -> { // search by name
                            String name = IO.readln("Enter the team's name: ");

                            for (Team team : teams) {
                                if (team.getName().equals(name)) {
                                    IO.println("Team found: " + team.getName());
                                    break;
                                }
                            }
                        }
                        default -> {
                            break;
                        }
                    }
                } catch (NumberFormatException e) {
                    IO.println("Invalid input. Please enter a number.");
                }
                break;
            }
            case 3 -> { // display match data
                IO.println("1) View All");
                IO.println("2) Search by team");

                try {
                    input = Integer.parseInt(IO.readln("Enter your choice: "));

                    IO.println("FORMAT: WINNER VS LOSER, MAP, MODE");

                    switch (input) {
                        case 1 -> { // view all
                            for (Match match : matches) {
                                IO.println();
                                IO.println("Match: " + match.getWinner().getName() + " vs " + match.getLoser().getName() + ", Map: " + match.getMap() + ", Mode: " + match.getMode());
                            }   
                            break;
                        }
                        case 2 -> { // search by team
                            String name = IO.readln("Enter the team's name: ");

                            for (Match match : matches) {
                                if (match.getWinner().getName().equals(name) || match.getLoser().getName().equals(name)) {
                                    IO.println();
                                    IO.println("Match: " + match.getWinner().getName() + " vs " + match.getLoser().getName() + ", Map: " + match.getMap() + ", Mode: " + match.getMode());
                                }
                            }
                        }
                        default -> {
                            break;
                        }
                    }
                } catch (NumberFormatException e) {
                    IO.println("Invalid input. Please enter a number.");
                }
                break;
            }
            default -> {
                break;
            }
        }
    }

    private static void addData() {
        int input;

        IO.println("1) Player");
        IO.println("2) Team");
        IO.println("3) Match");
                    
        try {
            input = Integer.parseInt(IO.readln("Enter your choice: "));

            switch (input) {
                case 1 -> { // add player
                    String splashtag = IO.readln("Enter the player's splashtag: ");
                    players.add(new Player(splashtag));
                    break;
                }
                case 2 -> { // add team
                    String name = IO.readln("Enter the team's name: ");
                    teams.add(new Team(name));
                    break;
                }
                case 3 -> { // add match
                    try {
                        String winnerName = IO.readln("Enter the winning team: ");
                        Team winner = null;

                        for (Team team : teams) {
                            if (team.getName().equals(winnerName)) {
                                winner = team;
                                break;
                            }
                        }

                        if (winner == null) {
                            throw new Exception("Team not found.");
                        }
                        
                        String loserName = IO.readln("Enter the losing team: ");
                        Team loser = null;

                        for (Team team : teams) {
                            if (team.getName().equals(loserName)) {
                                loser = team;
                                break;
                            }
                        }

                        if (loser == null) {
                            throw new Exception("Team not found.");
                        }
                        
                        String map = IO.readln("Enter the map: ");
                        String mode = IO.readln("Enter the mode: ");
                        matches.add(new Match(winner, loser, map, mode));
                    } catch (Exception e) {
                        IO.println("Invalid input: " + e.getMessage());
                    }   
                    break;
                }
                default -> {
                    break;
                }
            }
        } catch (NumberFormatException e) {
            IO.println("Invalid input. Please enter a number.");
        }
    }

    private static void removeData() {
        int input;

        IO.println("1) Player");
        IO.println("2) Team");
        IO.println("3) Match");
                    
        try {
            input = Integer.parseInt(IO.readln("Enter your choice: "));

            switch (input) {
                case 1 -> { // remove player
                    String splashtag = IO.readln("Enter the player's splashtag: ");

                    players.removeIf(player -> player.getSplashtag().equals(splashtag));
                    break;
                }
                case 2 -> { // remove team
                    String name = IO.readln("Enter the team's name: ");

                    teams.removeIf(team -> team.getName().equals(name));
                    break;
                }
                case 3 -> { // remove match
                    String winnerName = IO.readln("Enter the winning team: ");
                    String loserName = IO.readln("Enter the losing team: ");

                    matches.removeIf(match -> match.getWinner().getName().equals(winnerName) && match.getLoser().getName().equals(loserName));
                    break;
                }
                default -> {
                    break;
                }
            }
        } catch (NumberFormatException e) {
            IO.println("Invalid input. Please enter a number.");
        }
    }

    private static void editData() {
        int input;

        IO.println("1) Player");
        IO.println("2) Team");
        IO.println("3) Match");
                    
        try {
            input = Integer.parseInt(IO.readln("Enter your choice: "));

            switch (input) {
                case 1 -> { // edit player
                    String splashtag = IO.readln("Enter the player's splashtag: ");

                    for (Player player : players) {
                        if (player.getSplashtag().equals(splashtag)) {
                            String newSplashtag = IO.readln("Enter the new splashtag: ");
                            player.updateSplashtag(newSplashtag);
                            break;
                        }
                    }
                    break;
                }
                case 2 -> { // edit team
                    String name = IO.readln("Enter the team's name: ");

                    for (Team team : teams) {
                        if (team.getName().equals(name)) {
                            String newName = IO.readln("Enter the new name: ");
                            team.updateName(newName);
                            break;
                        }
                    }

                    break;
                }
                case 3 -> { // edit match
                    String winnerName = IO.readln("Enter the winning team: ");
                    String loserName = IO.readln("Enter the losing team: ");

                    for (Match match : matches) {
                        if (match.getWinner().getName().equals(winnerName) && match.getLoser().getName().equals(loserName)) {
                            String newMap = IO.readln("Enter the new map: ");
                            String newMode = IO.readln("Enter the new mode: ");
                            matches.remove(match);
                            matches.add(new Match(match.getWinner(), match.getLoser(), newMap, newMode));
                            break;
                        }
                    }
                    break;
                }
                default -> {
                    break;
                }
            }
        } catch (NumberFormatException e) {
            IO.println("Invalid input. Please enter a number.");
        }
    }
}

///
/// Classes for each type of data entry
/// I put all of these in one file just so it's easier for the user to tell which file needs to be ran
/// 

/**
 * Player.java
 * 
 * Represents an entry for a specific player
 * 
 * @author Brayden Hagedorn
 * @version 11/28/2026
*/
class Player implements java.io.Serializable {
    private String splashtag;

    public Player(String splashtag) {
        this.splashtag = splashtag;
    }

    public String getSplashtag() {
        return splashtag;
    }

    public void updateSplashtag(String splashtag) {
        this.splashtag = splashtag;
    }
}

/**
 * Match.java
 * 
 * Represents an entry for a match
 * 
 * @author Brayden Hagedorn
 * @version 11/28/2026
*/
class Match implements java.io.Serializable {
    private final Team winner; // winning team
    private final Team loser; // losing team
    private final  String map;
    private final String mode;

    public Match(Team winner, Team loser, String map, String mode) {
        this.winner = winner;
        this.loser = loser;
        this.map = map;
        this.mode = mode;
    }

    public Team getWinner() {
        return winner;
    }

    public Team getLoser() {
        return loser;
    }

    public String getMap() {
        return map;
    }

    public String getMode() {
        return mode;
    }
}

/**
 * Team.java
 * 
 * Represents an entry for a team
 * 
 * @author Brayden Hagedorn
 * @version 11/28/2026
*/
class Team implements java.io.Serializable {
    private String name;

    public Team(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void updateName(String name) {
        this.name = name;
    }
}