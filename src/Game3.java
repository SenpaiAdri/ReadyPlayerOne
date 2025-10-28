import java.util.Random;
import java.util.Scanner;

//Guess Mario Characters
public class Game3 {
    public static boolean playerWins;
    public static void GuessMarioCharacter() {
        String[] words = {"Mario", "Luigi", "Bowser", "Princess Peach", "Yoshi"};
        Random random = new Random();
        String randomWord = words[random.nextInt(words.length)];
        boolean guessedCorrectly = false;
        int guessCount = 0;

        Scanner scanner = new Scanner(System.in);
        printSeparator();
        System.out.println("\t\t\t\tGuess the random character from Mario!");
        printSeparator();
        for (int i = 0; i < words.length; i++) {
            System.out.print( "\t[" + words[i] + "]\t");
        }
        System.out.println();

        while (!guessedCorrectly) {
            printSeparator();
            System.out.print("Enter your guess: ");
            String guess = scanner.nextLine();
            guessCount++;

            printSeparator();
            System.out.println("Attempts: " + guessCount);
            printSeparator();

            if (guess.equalsIgnoreCase(randomWord)) {
                System.out.println("\t\tCongratulations! You guessed the correct character in " + guessCount + " guesses.");
                printSeparator();
                promptLoading();
                System.out.print("\n");
                printSeparator();
                System.out.println("\t\t\t\t\t\t\tReturning to Library...");
                printSeparator();
                promptLoading();
                printNext();
                playerWins = true;
                guessedCorrectly = true;
            } else {
                System.out.println("Wrong guess. Try again!");
            }
        }
        MainSystem.Library();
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
