import java.util.Scanner;
import java.util.Random;

public class HangmanGame {

    // Medium difficulty word list with hints
    private static final String[] WORDS = {
        "database",
        "astronomy",
        "ecosystem",
        "blueprint",
        "volcano",
        "satellite",
        "language",
        "reptiles",
        "chemical",
        "pyramid",
        "calendar",
        "galaxy",
        "oxygen",
        "electric",
        "hardware"
    };

    private static final String[] HINTS = {
        "A structured collection of data stored and accessed electronically.",
        "The scientific study of stars, planets, and space.",
        "A community of living things interacting with their environment.",
        "A detailed plan or design, often used in architecture.",
        "A mountain that erupts with lava and ash.",
        "An object placed in orbit to collect or transmit information.",
        "A system of communication using words, spoken or written.",
        "A group of cold-blooded vertebrates that includes snakes and lizards.",
        "A substance made up of elements or compounds used in reactions.",
        "A large structure built in ancient Egypt with a square base and triangular sides.",
        "A chart that shows days, weeks, and months in a year.",
        "A huge system of stars, dust, and gas bound together by gravity.",
        "A gas essential for life, found in air.",
        "Something that operates using or produces electricity.",
        "The physical parts of a computer system."
    };

    // Hangman ASCII art stages
    private static final String[] HANGMAN_STAGES = {
        """
           _______
          |/      |
          |
          |
          |
          |
          |
        __|___
        """,
        """
           _______
          |/      |
          |      (_)
          |
          |
          |
          |
        __|___
        """,
        """
           _______
          |/      |
          |      (_)
          |       |
          |       |
          |
          |
        __|___
        """,
        """
           _______
          |/      |
          |      (_)
          |      \\|
          |       |
          |
          |
        __|___
        """,
        """
           _______
          |/      |
          |      (_)
          |      \\|/
          |       |
          |
          |
        __|___
        """,
        """
           _______
          |/      |
          |      (_)
          |      \\|/
          |       |
          |      /
          |
        __|___
        """,
        """
           _______
          |/      |
          |      (_)
          |      \\|/
          |       |
          |      / \\
          |
        __|___
        """
    };

    private static final int MAX_ATTEMPTS = 6; // number of incorrect guesses allowed

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int randomIndex = random.nextInt(WORDS.length);
        String wordToGuess = WORDS[randomIndex];
        String hint = HINTS[randomIndex];

        char[] guessedWord = new char[wordToGuess.length()];
        for (int i = 0; i < guessedWord.length; i++) {
            guessedWord[i] = '_';
        }

        int attemptsLeft = MAX_ATTEMPTS;
        boolean wordGuessed = false;
        StringBuilder guessedLetters = new StringBuilder();

        System.out.println("🎯 Welcome to Hangman: MEDIUM MODE 🎯");
        System.out.println("Hint: " + hint);

        // Game loop
        while (attemptsLeft > 0 && !wordGuessed) {
            System.out.println(HANGMAN_STAGES[MAX_ATTEMPTS - attemptsLeft]);
            System.out.println("Word: " + String.valueOf(guessedWord));
            System.out.println("Attempts left: " + attemptsLeft);
            System.out.println("Guessed letters: " + guessedLetters);
            System.out.print("Enter a letter or type '!' to guess the full word: ");

            String input = scanner.next().toLowerCase();

            // If user wants to guess the full word
            if (input.equals("!")) {
                System.out.print("Enter your full word guess: ");
                scanner.nextLine(); // consume leftover newline
                String fullGuess = scanner.nextLine().toLowerCase();

                if (fullGuess.equals(wordToGuess)) {
                    wordGuessed = true;
                    break;
                } else {
                    System.out.println("❌ Wrong full-word guess!");
                    attemptsLeft--; // penalize wrong full guess
                }
                continue;
            }

            char guess = input.charAt(0);

            // Prevent duplicate guesses
            if (guessedLetters.toString().indexOf(guess) != -1) {
                System.out.println("⚠️ You already guessed that letter!");
                continue;
            }

            guessedLetters.append(guess).append(' ');
            boolean correctGuess = false;

            // Reveal guessed letters
            for (int i = 0; i < wordToGuess.length(); i++) {
                if (wordToGuess.charAt(i) == guess && guessedWord[i] == '_') {
                    guessedWord[i] = guess;
                    correctGuess = true;
                }
            }

            if (!correctGuess) {
                attemptsLeft--;
                System.out.println("❌ Wrong guess!");
            } else {
                System.out.println("✅ Correct guess!");
            }

            // Check if the word is fully guessed
            if (String.valueOf(guessedWord).equals(wordToGuess)) {
                wordGuessed = true;
            }
        }

        // Final hangman display
        System.out.println(HANGMAN_STAGES[MAX_ATTEMPTS - attemptsLeft]);

        // End result
        if (wordGuessed) {
            System.out.println("\n🎉 Congratulations! You guessed the word: " + wordToGuess);
        } else {
            System.out.println("\n💀 Game Over! The word was: " + wordToGuess);
        }

        scanner.close();
    }
}
