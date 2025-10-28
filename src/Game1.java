import java.util.Scanner;
import java.util.Random;

//Guess the Number
public class Game1 {
    static boolean playerWins;
    public static void GuessTheNumber() {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int secretNumber = random.nextInt(50) + 1; // Generates a random number between 1 and 100
        int attempts = 0;
        int guess = 0;

        printSeparator();
        System.out.println("\t\t\t\t\tWelcome to the Guessing Game!");

        while (guess != secretNumber) {
            printSeparator();
            System.out.print("Enter your guess (1-50): ");
            try {
                guess = scanner.nextInt();
                printSeparator();

                attempts++;

                if (guess < secretNumber) {
                    System.out.println("\t\t\t\t\t\tToo low! Try again.");
                } else if (guess > secretNumber) {
                    System.out.println("\t\t\t\t\t\tToo high! Try again.");
                } else {
                    System.out.println("\t\tCongratulations! You guessed the number in " + attempts + " attempts.");
                    printSeparator();
                    playerWins = true;
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    printSeparator();
                    System.out.println("\t\t\t\t\t\tReturning to library...");
                    printSeparator();
                    promptLoading();
                    printNext();
                    MainSystem.Library();
                }
            } catch (Exception e){
                printSeparator();
                System.out.println("Wrong input, try again.");
                printSeparator();
                scanner.nextLine();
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