import java.util.*;

public class RealTimeLeaderboard {

    // Player model
    static class Player {
        String name;
        int score;

        Player(String name, int score) {
            this.name = name;
            this.score = score;
        }

        @Override
        public String toString() {
            return name + " -> " + score;
        }
    }

    // TreeSet with custom comparator (DESC score, ASC name)
    private static TreeSet<Player> leaderboard = new TreeSet<>(
        (p1, p2) -> {
            if (p1.score != p2.score) {
                return Integer.compare(p2.score, p1.score); // higher score first
            }
            return p1.name.compareTo(p2.name); // tie-breaker
        }
    );

    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            printMenu();
            int choice = getChoice();

            switch (choice) {
                case 1:
                    addOrUpdatePlayer();
                    break;
                case 2:
                    viewLeaderboard();
                    break;
                case 3:
                    viewTopN();
                    break;
                case 4:
                    removePlayer();
                    break;
                case 5:
                    System.out.println("Exiting Leaderboard.");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // ---------------- MENU ----------------

    private static void printMenu() {
        System.out.println("\n=== Real-Time Leaderboard ===");
        System.out.println("1. Add / Update Player Score");
        System.out.println("2. View Full Leaderboard");
        System.out.println("3. View Top N Players");
        System.out.println("4. Remove Player");
        System.out.println("5. Exit");
        System.out.print("Enter choice: ");
    }

    private static int getChoice() {
        while (!sc.hasNextInt()) {
            sc.next();
            System.out.print("Enter valid number: ");
        }
        int choice = sc.nextInt();
        sc.nextLine();
        return choice;
    }

    // ---------------- CORE LOGIC ----------------

    private static void addOrUpdatePlayer() {
        System.out.print("Enter player name: ");
        String name = sc.nextLine().trim();

        System.out.print("Enter score: ");
        int score = sc.nextInt();
        sc.nextLine();

        // Remove old record if exists
        leaderboard.removeIf(p -> p.name.equalsIgnoreCase(name));

        leaderboard.add(new Player(name, score));
        System.out.println("Score updated.");
    }

    private static void viewLeaderboard() {
        if (leaderboard.isEmpty()) {
            System.out.println("Leaderboard is empty.");
            return;
        }

        System.out.println("\n--- Leaderboard ---");
        int rank = 1;
        for (Player p : leaderboard) {
            System.out.println(rank++ + ". " + p);
        }
    }

    private static void viewTopN() {
        System.out.print("Enter N: ");
        int n = sc.nextInt();
        sc.nextLine();

        if (leaderboard.isEmpty()) {
            System.out.println("Leaderboard is empty.");
            return;
        }

        System.out.println("\n--- Top " + n + " Players ---");
        int count = 0;
        for (Player p : leaderboard) {
            if (count++ == n) break;
            System.out.println(count + ". " + p);
        }
    }

    private static void removePlayer() {
        System.out.print("Enter player name to remove: ");
        String name = sc.nextLine().trim();

        boolean removed = leaderboard.removeIf(p -> p.name.equalsIgnoreCase(name));

        if (removed) {
            System.out.println("Player removed.");
        } else {
            System.out.println("Player not found.");
        }
    }
}
