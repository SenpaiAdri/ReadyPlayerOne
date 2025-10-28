import java.util.*;

//Guess the Letter
public class Game2 {
    private static final String[] Letter = {"A", "B", "C", "D", "E", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "X", "T", "U", "V", "W", "X", "Y", "Z"};
    private static final int MAX_TRIES = 15;
    private static Scanner scanner;
    private static String letterToGuess;
    private static StringBuilder guessedLetter;
    private static int triesLeft;
    public static boolean playerWins;

    public static void GuessTheLetter() {
        scanner = new Scanner(System.in);

        printSeparator();
        System.out.println("\t\t\t\t\tWelcome to Guess a Letter Game!");
        printSeparator();
        System.out.println("You need to guess the hidden letter from A to Z.");
        System.out.println("You have " + MAX_TRIES + " tries to guess the word.");

        playGame();

        GameOver();
    }

    private static void GameOver() {
        System.out.println("\t\t\t\t\t\t\t\t  Game Over!");
        printSeparator();
        System.out.print("\n");
        promptLoading();
        printSeparator();
        System.out.println("\t\t\t\t\t\t\tReturning to Library...");
        printSeparator();
        promptLoading();
        printNext();
        MainSystem.Library();
    }

    private static void playGame() {
        initializeGame();
        while (triesLeft > 0 && guessedLetter.indexOf("_") != -1) {
            printSeparator();
            System.out.println("Letter: " + guessedLetter);
            System.out.println("Tries Left: " + triesLeft);
            printSeparator();
            System.out.print("Guess a letter: ");
            String guess = scanner.nextLine().toUpperCase();
            printSeparator();

            if (guess.length() != 1) {
                System.out.println("Please enter a single letter.");
                continue;
            } else if (guess.matches("[0-9]")) {
                System.out.print("Don't Enter a Number, ");
            }

            if (isLetterAlreadyGuessed(guess.charAt(0))) {
                System.out.println("You have already guessed that letter. Try another letter.");
                continue;
            }

            updateGuessedLetter(guess.charAt(0));

            if (letterToGuess.contains(guess)) {
                System.out.println("Correct guess!");
            } else {
                System.out.println("Incorrect guess!");
                triesLeft--;
            }
        }

        if (triesLeft == 0) {
            printSeparator();
            System.out.println("You ran out of tries. The Letter was: " + letterToGuess);
            printSeparator();
            playerWins = false;
        } else {
            printSeparator();
            System.out.println("Congratulations! You guessed the Letter: " + letterToGuess);
            printSeparator();
            playerWins = true;
        }
    }

    private static void initializeGame () {
        letterToGuess = getRandomWord();
        guessedLetter = new StringBuilder("_".repeat(letterToGuess.length()));
        triesLeft = MAX_TRIES;
    }

    private static String getRandomWord () {
        int index = (int) (Math.random() * Letter.length);
        return Letter[index];
    }

    private static boolean isLetterAlreadyGuessed ( char letter){
        return guessedLetter.indexOf(String.valueOf(letter)) != -1;
    }
    private static void updateGuessedLetter ( char letter){
        for (int i = 0; i < letterToGuess.length(); i++) {
            if (letterToGuess.charAt(i) == letter) {
                guessedLetter.setCharAt(i, letter);
            }
        }
    }
    private static void printSeparator() {
        System.out.println("______________________________________________________________________________");
    }
    private static void printNext() {
        for (int x = 0; x <= 20; x++) {
            System.out.print("\n");
        }
    }
    private static void promptLoading() {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}