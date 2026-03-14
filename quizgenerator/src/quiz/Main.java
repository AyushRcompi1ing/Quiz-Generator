package quiz;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * ╔══════════════════════════════════════════════════════════╗
 * ║          Java Quiz Generator  –  Main Entry Point        ║
 * ║    A console-based quiz platform inspired by Wooflash    ║
 * ╚══════════════════════════════════════════════════════════╝
 *
 * Program Flow:
 *   1. Welcome screen
 *   2. Enter username
 *   3. Select topic
 *   4. Select difficulty level
 *   5. Answer quiz questions one at a time
 *   6. View detailed results
 *   7. View leaderboard
 *   8. Option to play again or exit
 */
public class Main {

    // ── Shared Resources ──────────────────────────────────────────────────────

    private static final Scanner      scanner     = new Scanner(System.in);
    private static final QuestionBank questionBank = new QuestionBank();
    private static final Leaderboard  leaderboard  = new Leaderboard();

    // Number of questions per quiz session
    private static final int QUESTIONS_PER_QUIZ = 7;

    // ── Entry Point ───────────────────────────────────────────────────────────

    public static void main(String[] args) {
        printWelcomeBanner();

        boolean keepPlaying = true;

        while (keepPlaying) {
            // ── Step 1: Get username ──────────────────────────────────────────
            String username = promptUsername();
            User user = new User(username);

            // ── Step 2: Select topic ──────────────────────────────────────────
            String topic = promptTopic();
            user.setTopic(topic);

            // ── Step 3: Select difficulty ─────────────────────────────────────
            String difficulty = promptDifficulty();
            user.setDifficulty(difficulty);

            // ── Step 4: Generate questions ────────────────────────────────────
            ArrayList<Question> questions =
                questionBank.getQuestions(topic, difficulty, QUESTIONS_PER_QUIZ);

            if (questions.isEmpty()) {
                System.out.println("\n  ⚠️  No questions found for that combination. Please try again.\n");
                continue;
            }

            System.out.printf("%n  📚 Generating %d questions on \"%s\" [%s]...%n%n",
                    questions.size(), topic, difficulty);
            pause(800);

            // ── Step 5–6: Run the quiz ────────────────────────────────────────
            Quiz quiz = new Quiz(user, questions, topic, difficulty);
            runQuiz(quiz);

            // ── Step 7: Show results ──────────────────────────────────────────
            quiz.evaluateAndDisplay();

            // ── Step 8: Update and show leaderboard ───────────────────────────
            leaderboard.addEntry(user);
            System.out.printf("  🏅 %s, your leaderboard rank: #%d%n%n",
                    username, leaderboard.getRank(user));
            leaderboard.display();

            // ── Ask to play again ─────────────────────────────────────────────
            keepPlaying = promptPlayAgain();
        }

        System.out.println();
        System.out.println("  Thanks for playing! Goodbye! 👋");
        System.out.println();
        scanner.close();
    }

    // ── Quiz Runner ───────────────────────────────────────────────────────────

    /**
     * Iterates through each question in the quiz, displaying it and
     * collecting a valid answer from the user.
     *
     * @param quiz The active Quiz session
     */
    private static void runQuiz(Quiz quiz) {
        int total = quiz.getQuestionCount();

        for (int i = 0; i < total; i++) {
            // Show progress header
            System.out.printf("  ─── Question %d of %d ───────────────────────────────────%n", i + 1, total);

            // Display the question and options
            quiz.displayQuestion(i);

            // Prompt for answer (A/B/C/D) with validation
            int answer = promptAnswer();

            // Immediate feedback after each answer
            Question q = quiz.getQuestions().get(i);
            if (q.isCorrect(answer)) {
                System.out.println("  ✅ Correct!\n");
            } else {
                System.out.printf("  ❌ Wrong. The correct answer was: %c) %s%n%n",
                        (char)('A' + q.getCorrectAnswer()), q.getCorrectAnswerText());
            }

            // Record the answer (also updates user score)
            quiz.recordAnswer(answer);

            pause(400);
        }
    }

    // ── Input Prompts ─────────────────────────────────────────────────────────

    /**
     * Prompts for a non-empty username.
     */
    private static String promptUsername() {
        String name = "";
        while (name.isBlank()) {
            System.out.print("  👤 Enter your name: ");
            name = scanner.nextLine().trim();
            if (name.isBlank()) {
                System.out.println("  ⚠️  Name cannot be empty. Please try again.");
            }
        }
        System.out.printf("%n  Welcome, %s! 🎉%n%n", name);
        return name;
    }

    /**
     * Displays available topics and prompts the user to pick one.
     */
    private static String promptTopic() {
        ArrayList<String> topics = questionBank.getAvailableTopics();

        System.out.println("  📘 Available Topics:");
        for (int i = 0; i < topics.size(); i++) {
            System.out.printf("     %d. %s%n", i + 1, topics.get(i));
        }
        System.out.println();

        int choice = promptIntInRange("  Select a topic (enter number): ", 1, topics.size());
        String selected = topics.get(choice - 1);
        System.out.printf("  ✔  Topic selected: %s%n%n", selected);
        return selected;
    }

    /**
     * Prompts the user to select Easy, Medium, or Hard.
     */
    private static String promptDifficulty() {
        String[] levels = {"Easy", "Medium", "Hard"};

        System.out.println("  ⚙️  Choose Difficulty:");
        System.out.println("     1. 🟢 Easy   – Fundamental concepts");
        System.out.println("     2. 🟡 Medium – Intermediate level");
        System.out.println("     3. 🔴 Hard   – Advanced & tricky");
        System.out.println();

        int choice = promptIntInRange("  Select difficulty (1-3): ", 1, 3);
        String selected = levels[choice - 1];
        System.out.printf("  ✔  Difficulty: %s%n%n", selected);
        return selected;
    }

    /**
     * Prompts for an answer label A–D and converts it to a 0-based index.
     */
    private static int promptAnswer() {
        while (true) {
            System.out.print("  Your answer (A/B/C/D): ");
            String input = scanner.nextLine().trim().toUpperCase();

            if (input.length() == 1 && input.charAt(0) >= 'A' && input.charAt(0) <= 'D') {
                return input.charAt(0) - 'A';   // 'A'→0, 'B'→1, 'C'→2, 'D'→3
            }
            System.out.println("  ⚠️  Invalid input. Please enter A, B, C, or D.");
        }
    }

    /**
     * Asks whether the user wants to play again.
     */
    private static boolean promptPlayAgain() {
        while (true) {
            System.out.print("  🔄 Play again? (Y/N): ");
            String input = scanner.nextLine().trim().toUpperCase();
            if (input.equals("Y")) return true;
            if (input.equals("N")) return false;
            System.out.println("  ⚠️  Please enter Y or N.");
        }
    }

    // ── Utility Helpers ───────────────────────────────────────────────────────

    /**
     * Prompts for an integer within [min, max], re-prompting on invalid input.
     */
    private static int promptIntInRange(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value >= min && value <= max) return value;
                System.out.printf("  ⚠️  Please enter a number between %d and %d.%n", min, max);
            } catch (NumberFormatException e) {
                System.out.println("  ⚠️  Invalid input. Please enter a number.");
            }
        }
    }

    /**
     * Prints the welcome banner shown at startup.
     */
    private static void printWelcomeBanner() {
        System.out.println();
        System.out.println("  ╔═══════════════════════════════════════════════════════════╗");
        System.out.println("  ║                                                           ║");
        System.out.println("  ║        🧠  J A V A   Q U I Z   G E N E R A T O R  🧠     ║");
        System.out.println("  ║                                                           ║");
        System.out.println("  ║   Test your knowledge across multiple topics!             ║");
        System.out.println("  ║   Topics: Java · Math · Science · History · Geography     ║");
        System.out.println("  ║   Difficulties: Easy · Medium · Hard                     ║");
        System.out.println("  ║                                                           ║");
        System.out.println("  ╚═══════════════════════════════════════════════════════════╝");
        System.out.println();
    }

    /**
     * Pauses execution for the given number of milliseconds.
     * Used to improve pacing and readability during quiz flow.
     */
    private static void pause(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}