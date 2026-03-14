package quiz;

import java.util.ArrayList;
import java.util.Collections;

/**
 * In-memory leaderboard that stores and displays the top player scores.
 * Uses an ArrayList of User objects sorted by percentage score (descending).
 */
public class Leaderboard {

    // ── Constants ─────────────────────────────────────────────────────────────

    private static final int MAX_ENTRIES = 10;   // Maximum entries to display

    // ── Fields ────────────────────────────────────────────────────────────────

    private ArrayList<User> entries;   // All recorded scores this session

    // ── Constructor ───────────────────────────────────────────────────────────

    public Leaderboard() {
        entries = new ArrayList<>();
    }

    // ── Public Methods ────────────────────────────────────────────────────────

    /**
     * Adds a user's result to the leaderboard and re-sorts it.
     *
     * @param user The User whose session just ended
     */
    public void addEntry(User user) {
        entries.add(user);
        Collections.sort(entries);  // Sorts descending by percentage (via Comparable)
    }

    /**
     * Prints the leaderboard to the console in a formatted table.
     */
    public void display() {
        System.out.println();
        System.out.println("  ╔══════════════════════════════════════════════════════════╗");
        System.out.println("  ║                    🏆  LEADERBOARD  🏆                   ║");
        System.out.println("  ╠══════╦═════════════════╦════════════╦══════════╦═════════╣");
        System.out.println("  ║ Rank ║ Player          ║ Topic      ║ Difficulty║ Score  ║");
        System.out.println("  ╠══════╬═════════════════╬════════════╬══════════╬═════════╣");

        int limit = Math.min(entries.size(), MAX_ENTRIES);

        for (int i = 0; i < limit; i++) {
            User u = entries.get(i);
            String medal = getMedal(i);
            System.out.printf("  ║  %s%-2d ║ %-15s ║ %-10s ║ %-9s║%3d/%d(%2.0f%%)║%n",
                    medal,
                    (i + 1),
                    truncate(u.getUsername(), 15),
                    truncate(u.getTopic(), 10),
                    truncate(u.getDifficulty(), 9),
                    u.getScore(),
                    u.getTotalQuestions(),
                    u.getPercentage());
        }

        if (entries.isEmpty()) {
            System.out.println("  ║              No scores recorded yet.                      ║");
        }

        System.out.println("  ╚══════╩═════════════════╩════════════╩══════════╩═════════╝");
    }

    /**
     * Returns the position of a specific user (1-indexed), or -1 if not found.
     */
    public int getRank(User user) {
        for (int i = 0; i < entries.size(); i++) {
            if (entries.get(i) == user) return i + 1;
        }
        return -1;
    }

    public boolean isEmpty() { return entries.isEmpty(); }

    // ── Private Helpers ───────────────────────────────────────────────────────

    private String getMedal(int index) {
        switch (index) {
            case 0: return "🥇";
            case 1: return "🥈";
            case 2: return "🥉";
            default: return "  ";
        }
    }

    private String truncate(String s, int maxLen) {
        if (s == null) return "";
        return s.length() <= maxLen ? s : s.substring(0, maxLen - 1) + "…";
    }
}