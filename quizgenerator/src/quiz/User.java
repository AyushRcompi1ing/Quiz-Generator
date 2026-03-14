package quiz;

/**
 * Represents a quiz participant.
 * Stores the username and tracks the score during a quiz session.
 */
public class User implements Comparable<User> {

    // ── Fields ────────────────────────────────────────────────────────────────

    private String username;    // Player's display name
    private int score;          // Total correct answers
    private int totalQuestions; // Total questions attempted
    private String topic;       // Topic chosen for this session
    private String difficulty;  // Difficulty chosen for this session

    // ── Constructor ───────────────────────────────────────────────────────────

    /**
     * Creates a new User with zero score.
     *
     * @param username The player's chosen name
     */
    public User(String username) {
        this.username       = username;
        this.score          = 0;
        this.totalQuestions = 0;
    }

    // ── Score Management ──────────────────────────────────────────────────────

    /** Increments the player's score by one. */
    public void incrementScore() { score++; }

    /** Records one additional question attempted. */
    public void incrementTotal() { totalQuestions++; }

    /** Returns the score as a percentage (0–100). */
    public double getPercentage() {
        if (totalQuestions == 0) return 0;
        return (score * 100.0) / totalQuestions;
    }

    // ── Getters / Setters ─────────────────────────────────────────────────────

    public String getUsername()      { return username; }
    public int    getScore()         { return score; }
    public int    getTotalQuestions(){ return totalQuestions; }
    public String getTopic()         { return topic; }
    public String getDifficulty()    { return difficulty; }

    public void setTopic(String topic)           { this.topic = topic; }
    public void setDifficulty(String difficulty) { this.difficulty = difficulty; }

    /**
     * Enables sorting Users in descending order of score for the leaderboard.
     */
    @Override
    public int compareTo(User other) {
        return Double.compare(other.getPercentage(), this.getPercentage());
    }

    /**
     * Returns a one-line leaderboard string for this user.
     */
    public String toLeaderboardString() {
        return String.format("%-15s | %-10s | %-8s | %d/%d (%.0f%%)",
                username, topic, difficulty, score, totalQuestions, getPercentage());
    }
}