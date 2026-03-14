package quiz;

import java.util.ArrayList;

/**
 * Represents a single quiz question with multiple choice options.
 * Encapsulates question text, answer options, correct answer, and difficulty.
 */
public class Question {

    // ── Fields ────────────────────────────────────────────────────────────────

    private String questionText;          // The question being asked
    private ArrayList<String> options;    // The 4 answer choices (A–D)
    private int correctAnswer;            // Index of the correct option (0-based)
    private String difficulty;            // "Easy", "Medium", or "Hard"
    private String topic;                 // Topic this question belongs to

    // ── Constructor ───────────────────────────────────────────────────────────

    /**
     * Constructs a Question with all required fields.
     *
     * @param questionText  The question text
     * @param options       ArrayList of 4 answer options
     * @param correctAnswer Index (0–3) of the correct option
     * @param difficulty    Difficulty level string
     * @param topic         Topic category
     */
    public Question(String questionText, ArrayList<String> options,
                    int correctAnswer, String difficulty, String topic) {
        this.questionText = questionText;
        this.options      = new ArrayList<>(options);  // defensive copy
        this.correctAnswer = correctAnswer;
        this.difficulty    = difficulty;
        this.topic         = topic;
    }

    // ── Getters ───────────────────────────────────────────────────────────────

    public String getQuestionText() { return questionText; }
    public ArrayList<String> getOptions() { return options; }
    public int getCorrectAnswer()    { return correctAnswer; }
    public String getDifficulty()    { return difficulty; }
    public String getTopic()         { return topic; }

    /**
     * Returns the text of the correct answer option.
     */
    public String getCorrectAnswerText() {
        return options.get(correctAnswer);
    }

    /**
     * Checks whether a given answer index is correct.
     *
     * @param answerIndex The 0-based index the user chose
     * @return true if the answer is correct
     */
    public boolean isCorrect(int answerIndex) {
        return answerIndex == correctAnswer;
    }

    /**
     * Displays the question and its options in formatted console output.
     *
     * @param questionNumber The 1-based display number for this question
     */
    public void display(int questionNumber) {
        System.out.println();
        System.out.println("  ┌─────────────────────────────────────────────┐");
        System.out.printf ("  │  Q%d [%s] %s%n", questionNumber, difficulty,
                           wrapText(questionText, 38));
        System.out.println("  └─────────────────────────────────────────────┘");

        char[] labels = {'A', 'B', 'C', 'D'};
        for (int i = 0; i < options.size(); i++) {
            System.out.printf("    %c) %s%n", labels[i], options.get(i));
        }
    }

    /**
     * Simple helper to indicate long text (console display).
     */
    private String wrapText(String text, int maxLen) {
        if (text.length() <= maxLen) return text;
        return text.substring(0, maxLen - 3) + "...";
    }
}