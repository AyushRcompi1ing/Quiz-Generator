package quiz;

import java.util.ArrayList;
import java.util.Arrays;

/**
 * Central repository of all quiz questions.
 * Questions are organized by topic and difficulty level.
 * Provides factory methods to build option lists cleanly.
 */
public class QuestionBank {

    // ── Question Storage ──────────────────────────────────────────────────────

    private ArrayList<Question> allQuestions;

    // ── Constructor ───────────────────────────────────────────────────────────

    public QuestionBank() {
        allQuestions = new ArrayList<>();
        loadAllQuestions();
    }

    // ── Public API ────────────────────────────────────────────────────────────

    /**
     * Returns questions matching the given topic and difficulty.
     *
     * @param topic      Topic name (case-insensitive match on stored topic)
     * @param difficulty "Easy", "Medium", or "Hard"
     * @param count      Maximum number of questions to return
     * @return Filtered ArrayList of matching questions
     */
    public ArrayList<Question> getQuestions(String topic, String difficulty, int count) {
        ArrayList<Question> result = new ArrayList<>();

        for (Question q : allQuestions) {
            if (q.getTopic().equalsIgnoreCase(topic) &&
                q.getDifficulty().equalsIgnoreCase(difficulty)) {
                result.add(q);
                if (result.size() == count) break;
            }
        }
        return result;
    }

    /**
     * Returns all available topic names (deduplicated).
     */
    public ArrayList<String> getAvailableTopics() {
        ArrayList<String> topics = new ArrayList<>();
        for (Question q : allQuestions) {
            if (!topics.contains(q.getTopic())) {
                topics.add(q.getTopic());
            }
        }
        return topics;
    }

    // ── Question Loader ───────────────────────────────────────────────────────

    /** Loads all hard-coded questions into the bank. */
    private void loadAllQuestions() {
        loadJavaQuestions();
        loadMathQuestions();
        loadScienceQuestions();
        loadHistoryQuestions();
        loadGeographyQuestions();
    }

    // ── Helper: build options list ────────────────────────────────────────────

    private ArrayList<String> opts(String a, String b, String c, String d) {
        return new ArrayList<>(Arrays.asList(a, b, c, d));
    }

    // ════════════════════════════════════════════════════════════════════════
    // JAVA QUESTIONS
    // ════════════════════════════════════════════════════════════════════════

    private void loadJavaQuestions() {

        // ── Easy ──────────────────────────────────────────────────────────────
        allQuestions.add(new Question(
            "Which keyword is used to define a class in Java?",
            opts("class", "define", "object", "struct"), 0, "Easy", "Java"));

        allQuestions.add(new Question(
            "What is the correct way to print text to the console in Java?",
            opts("Console.print()", "System.out.println()", "print()", "cout <<"), 1, "Easy", "Java"));

        allQuestions.add(new Question(
            "Which data type stores whole numbers in Java?",
            opts("float", "String", "int", "bool"), 2, "Easy", "Java"));

        allQuestions.add(new Question(
            "What symbol is used to end a statement in Java?",
            opts(".", ":", ";", ","), 2, "Easy", "Java"));

        allQuestions.add(new Question(
            "Which of the following is a valid Java comment?",
            opts("<!-- comment -->", "# comment", "// comment", "** comment"), 2, "Easy", "Java"));

        // ── Medium ────────────────────────────────────────────────────────────
        allQuestions.add(new Question(
            "Which concept allows a class to inherit from another class?",
            opts("Encapsulation", "Polymorphism", "Inheritance", "Abstraction"), 2, "Medium", "Java"));

        allQuestions.add(new Question(
            "What does the 'static' keyword mean in Java?",
            opts("The variable cannot change", "The method belongs to the class, not an instance",
                 "The class cannot be extended", "The method runs faster"), 1, "Medium", "Java"));

        allQuestions.add(new Question(
            "Which collection class allows duplicate elements and maintains insertion order?",
            opts("HashSet", "TreeSet", "ArrayList", "HashMap"), 2, "Medium", "Java"));

        allQuestions.add(new Question(
            "What is the output of: System.out.println(5 / 2); in Java?",
            opts("2.5", "2", "3", "2.0"), 1, "Medium", "Java"));

        allQuestions.add(new Question(
            "Which keyword is used to prevent method overriding in Java?",
            opts("static", "abstract", "final", "private"), 2, "Medium", "Java"));

        // ── Hard ──────────────────────────────────────────────────────────────
        allQuestions.add(new Question(
            "What is the time complexity of ArrayList.get(index)?",
            opts("O(n)", "O(log n)", "O(1)", "O(n²)"), 2, "Hard", "Java"));

        allQuestions.add(new Question(
            "Which design pattern is implemented by Java's Iterator interface?",
            opts("Singleton", "Observer", "Iterator", "Factory"), 2, "Hard", "Java"));

        allQuestions.add(new Question(
            "What is a checked exception in Java?",
            opts("An exception caught at compile time requiring try-catch or throws",
                 "An exception thrown by the JVM only",
                 "An exception that cannot be caught",
                 "An exception from the java.lang package"), 0, "Hard", "Java"));

        allQuestions.add(new Question(
            "What does the 'volatile' keyword guarantee in Java multithreading?",
            opts("Mutual exclusion", "Atomic operations",
                 "Visibility of changes across threads", "Thread priority"), 2, "Hard", "Java"));

        allQuestions.add(new Question(
            "Which Java garbage collection algorithm uses generational collection?",
            opts("Serial GC", "G1 GC", "Both G1 and Parallel GC use generational collection",
                 "ZGC only"), 2, "Hard", "Java"));
    }

    // ════════════════════════════════════════════════════════════════════════
    // MATH QUESTIONS
    // ════════════════════════════════════════════════════════════════════════

    private void loadMathQuestions() {

        // ── Easy ──────────────────────────────────────────────────────────────
        allQuestions.add(new Question(
            "What is 12 × 8?",
            opts("88", "96", "104", "84"), 1, "Easy", "Math"));

        allQuestions.add(new Question(
            "What is the square root of 144?",
            opts("11", "14", "12", "13"), 2, "Easy", "Math"));

        allQuestions.add(new Question(
            "What is 25% of 200?",
            opts("40", "50", "55", "45"), 1, "Easy", "Math"));

        allQuestions.add(new Question(
            "What is the value of π (pi) approximately?",
            opts("3.14", "2.71", "1.61", "3.41"), 0, "Easy", "Math"));

        allQuestions.add(new Question(
            "How many sides does a hexagon have?",
            opts("5", "7", "8", "6"), 3, "Easy", "Math"));

        // ── Medium ────────────────────────────────────────────────────────────
        allQuestions.add(new Question(
            "What is the derivative of x² with respect to x?",
            opts("x", "2x", "x²/2", "2"), 1, "Medium", "Math"));

        allQuestions.add(new Question(
            "Solve: 3x + 7 = 22. What is x?",
            opts("4", "6", "5", "3"), 2, "Medium", "Math"));

        allQuestions.add(new Question(
            "What is the sum of interior angles of a triangle?",
            opts("90°", "360°", "180°", "270°"), 2, "Medium", "Math"));

        allQuestions.add(new Question(
            "What is log₁₀(1000)?",
            opts("2", "4", "10", "3"), 3, "Medium", "Math"));

        allQuestions.add(new Question(
            "What is the formula for the area of a circle?",
            opts("2πr", "πr²", "πd", "4πr²"), 1, "Medium", "Math"));

        // ── Hard ──────────────────────────────────────────────────────────────
        allQuestions.add(new Question(
            "What is the integral of sin(x) dx?",
            opts("cos(x) + C", "-cos(x) + C", "sin(x) + C", "-sin(x) + C"), 1, "Hard", "Math"));

        allQuestions.add(new Question(
            "What is the determinant of the matrix [[2,3],[1,4]]?",
            opts("8", "11", "5", "6"), 2, "Hard", "Math"));

        allQuestions.add(new Question(
            "Which of the following is a prime number?",
            opts("91", "87", "97", "93"), 2, "Hard", "Math"));

        allQuestions.add(new Question(
            "What is the value of e (Euler's number) approximately?",
            opts("2.71828", "3.14159", "1.41421", "1.61803"), 0, "Hard", "Math"));

        allQuestions.add(new Question(
            "How many solutions does x² + 1 = 0 have in the real number system?",
            opts("One", "Two", "Infinitely many", "None"), 3, "Hard", "Math"));
    }

    // ════════════════════════════════════════════════════════════════════════
    // SCIENCE QUESTIONS
    // ════════════════════════════════════════════════════════════════════════

    private void loadScienceQuestions() {

        // ── Easy ──────────────────────────────────────────────────────────────
        allQuestions.add(new Question(
            "What is the chemical symbol for water?",
            opts("WA", "H2O", "HO2", "W"), 1, "Easy", "Science"));

        allQuestions.add(new Question(
            "What planet is closest to the Sun?",
            opts("Venus", "Earth", "Mars", "Mercury"), 3, "Easy", "Science"));

        allQuestions.add(new Question(
            "What gas do plants absorb during photosynthesis?",
            opts("Oxygen", "Nitrogen", "Carbon Dioxide", "Hydrogen"), 2, "Easy", "Science"));

        allQuestions.add(new Question(
            "What is the powerhouse of the cell?",
            opts("Nucleus", "Ribosome", "Mitochondria", "Cell Wall"), 2, "Easy", "Science"));

        allQuestions.add(new Question(
            "How many bones are in the adult human body?",
            opts("212", "206", "198", "220"), 1, "Easy", "Science"));

        // ── Medium ────────────────────────────────────────────────────────────
        allQuestions.add(new Question(
            "What is Newton's Second Law of Motion?",
            opts("F = ma", "E = mc²", "P = mv", "v = u + at"), 0, "Medium", "Science"));

        allQuestions.add(new Question(
            "What is the atomic number of carbon?",
            opts("8", "14", "6", "12"), 2, "Medium", "Science"));

        allQuestions.add(new Question(
            "What type of bond is formed when electrons are shared?",
            opts("Ionic bond", "Metallic bond", "Hydrogen bond", "Covalent bond"), 3, "Medium", "Science"));

        allQuestions.add(new Question(
            "What is the speed of light in a vacuum?",
            opts("3 × 10⁸ m/s", "3 × 10⁶ m/s", "3 × 10¹⁰ m/s", "3 × 10⁵ km/s"), 0, "Medium", "Science"));

        allQuestions.add(new Question(
            "What is the pH of a neutral solution?",
            opts("0", "14", "7", "5"), 2, "Medium", "Science"));

        // ── Hard ──────────────────────────────────────────────────────────────
        allQuestions.add(new Question(
            "What phenomenon describes the bending of light around massive objects?",
            opts("Reflection", "Refraction", "Gravitational Lensing", "Diffraction"), 2, "Hard", "Science"));

        allQuestions.add(new Question(
            "What is the Heisenberg Uncertainty Principle?",
            opts("Energy is conserved in closed systems",
                 "Mass and energy are interchangeable",
                 "You cannot know both position and momentum precisely",
                 "Entropy always increases"), 2, "Hard", "Science"));

        allQuestions.add(new Question(
            "What is CRISPR-Cas9 used for?",
            opts("Protein synthesis", "Gene editing", "Cell division", "DNA replication"), 1, "Hard", "Science"));

        allQuestions.add(new Question(
            "What is the half-life of Carbon-14?",
            opts("1,000 years", "5,730 years", "10,000 years", "50,000 years"), 1, "Hard", "Science"));

        allQuestions.add(new Question(
            "Which particle has no electric charge and very little mass?",
            opts("Proton", "Electron", "Neutron", "Neutrino"), 3, "Hard", "Science"));
    }

    // ════════════════════════════════════════════════════════════════════════
    // HISTORY QUESTIONS
    // ════════════════════════════════════════════════════════════════════════

    private void loadHistoryQuestions() {

        // ── Easy ──────────────────────────────────────────────────────────────
        allQuestions.add(new Question(
            "In which year did World War II end?",
            opts("1943", "1944", "1946", "1945"), 3, "Easy", "History"));

        allQuestions.add(new Question(
            "Who was the first President of the United States?",
            opts("Abraham Lincoln", "Thomas Jefferson", "George Washington", "John Adams"), 2, "Easy", "History"));

        allQuestions.add(new Question(
            "Which ancient wonder was located in Alexandria, Egypt?",
            opts("The Colosseum", "The Lighthouse of Alexandria", "The Great Wall", "The Parthenon"), 1, "Easy", "History"));

        allQuestions.add(new Question(
            "The French Revolution began in which year?",
            opts("1776", "1804", "1789", "1815"), 2, "Easy", "History"));

        allQuestions.add(new Question(
            "Who painted the Mona Lisa?",
            opts("Michelangelo", "Raphael", "Leonardo da Vinci", "Rembrandt"), 2, "Easy", "History"));

        // ── Medium ────────────────────────────────────────────────────────────
        allQuestions.add(new Question(
            "The Treaty of Versailles (1919) officially ended which war?",
            opts("World War II", "The Crimean War", "World War I", "The Franco-Prussian War"), 2, "Medium", "History"));

        allQuestions.add(new Question(
            "Which empire was ruled by Genghis Khan?",
            opts("Roman Empire", "Ottoman Empire", "Mongol Empire", "Byzantine Empire"), 2, "Medium", "History"));

        allQuestions.add(new Question(
            "When did the Berlin Wall fall?",
            opts("1991", "1985", "1989", "1993"), 2, "Medium", "History"));

        allQuestions.add(new Question(
            "Who was the first person to walk on the Moon?",
            opts("Buzz Aldrin", "Yuri Gagarin", "John Glenn", "Neil Armstrong"), 3, "Medium", "History"));

        allQuestions.add(new Question(
            "Which civilization built the Machu Picchu complex?",
            opts("Aztec", "Maya", "Inca", "Olmec"), 2, "Medium", "History"));

        // ── Hard ──────────────────────────────────────────────────────────────
        allQuestions.add(new Question(
            "The Battle of Thermopylae (480 BC) was fought between which two forces?",
            opts("Romans vs Carthaginians", "Spartans vs Persians", "Greeks vs Macedonians", "Athenians vs Spartans"), 1, "Hard", "History"));

        allQuestions.add(new Question(
            "Which document, signed in 1215, limited the power of the English king?",
            opts("The Bill of Rights", "The Magna Carta", "The Habeas Corpus Act", "The Petition of Right"), 1, "Hard", "History"));

        allQuestions.add(new Question(
            "Who was the last pharaoh of Ancient Egypt?",
            opts("Nefertiti", "Cleopatra VII", "Hatshepsut", "Tutankhamun"), 1, "Hard", "History"));

        allQuestions.add(new Question(
            "The Thirty Years' War (1618–1648) was primarily fought in which region?",
            opts("The Italian Peninsula", "The Iberian Peninsula", "The Holy Roman Empire", "The British Isles"), 2, "Hard", "History"));

        allQuestions.add(new Question(
            "What was the primary cause of the Opium Wars between Britain and China?",
            opts("Control of the Silk Road", "British trade imbalance and opium imports into China",
                 "Chinese expansion into India", "Dispute over Hong Kong sovereignty"), 1, "Hard", "History"));
    }

    // ════════════════════════════════════════════════════════════════════════
    // GEOGRAPHY QUESTIONS
    // ════════════════════════════════════════════════════════════════════════

    private void loadGeographyQuestions() {

        // ── Easy ──────────────────────────────────────────────────────────────
        allQuestions.add(new Question(
            "What is the capital of France?",
            opts("Berlin", "Madrid", "Rome", "Paris"), 3, "Easy", "Geography"));

        allQuestions.add(new Question(
            "Which is the largest ocean on Earth?",
            opts("Atlantic Ocean", "Indian Ocean", "Arctic Ocean", "Pacific Ocean"), 3, "Easy", "Geography"));

        allQuestions.add(new Question(
            "On which continent is the Sahara Desert located?",
            opts("Asia", "Australia", "Africa", "South America"), 2, "Easy", "Geography"));

        allQuestions.add(new Question(
            "What is the longest river in the world?",
            opts("Amazon", "Yangtze", "Mississippi", "Nile"), 3, "Easy", "Geography"));

        allQuestions.add(new Question(
            "How many continents are there on Earth?",
            opts("5", "6", "7", "8"), 2, "Easy", "Geography"));

        // ── Medium ────────────────────────────────────────────────────────────
        allQuestions.add(new Question(
            "Which country has the most natural lakes?",
            opts("Russia", "USA", "Canada", "Brazil"), 2, "Medium", "Geography"));

        allQuestions.add(new Question(
            "What is the capital of Australia?",
            opts("Sydney", "Melbourne", "Brisbane", "Canberra"), 3, "Medium", "Geography"));

        allQuestions.add(new Question(
            "The Amazon River flows primarily through which country?",
            opts("Colombia", "Peru", "Venezuela", "Brazil"), 3, "Medium", "Geography"));

        allQuestions.add(new Question(
            "Which mountain range separates Europe from Asia?",
            opts("Alps", "Himalayas", "Andes", "Ural Mountains"), 3, "Medium", "Geography"));

        allQuestions.add(new Question(
            "What is the smallest country in the world by area?",
            opts("Monaco", "San Marino", "Liechtenstein", "Vatican City"), 3, "Medium", "Geography"));

        // ── Hard ──────────────────────────────────────────────────────────────
        allQuestions.add(new Question(
            "Which country has the most time zones?",
            opts("Russia", "USA", "China", "France"), 3, "Hard", "Geography"));

        allQuestions.add(new Question(
            "The Strait of Malacca separates which two landmasses?",
            opts("Africa and Europe", "Japan and Korea",
                 "Malay Peninsula and Sumatra", "India and Sri Lanka"), 2, "Hard", "Geography"));

        allQuestions.add(new Question(
            "What is the deepest lake in the world?",
            opts("Lake Superior", "Caspian Sea", "Lake Tanganyika", "Lake Baikal"), 3, "Hard", "Geography"));

        allQuestions.add(new Question(
            "The Atacama Desert is located in which continent?",
            opts("Africa", "Asia", "Australia", "South America"), 3, "Hard", "Geography"));

        allQuestions.add(new Question(
            "Which African country has the most pyramids (more than Egypt)?",
            opts("Ethiopia", "Sudan", "Libya", "Tunisia"), 1, "Hard", "Geography"));
    }
}