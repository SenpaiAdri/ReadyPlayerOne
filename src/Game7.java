import java.util.*;

//BLACKJACK GAME
public class Game7 {
    private static List<String> deck;       // List to hold the deck of cards
    private static List<String> playerHand; // List to hold the player's hand
    private static List<String> dealerHand; // List to hold the dealer's hand
    private static int playerScore;         // Score of the player's hand
    private static int dealerScore;         // Score of the dealer's hand
    private static Random random;           // Random number generator
    private static Scanner scanner;         // Scanner for user input
    public static boolean playerWins;       // identify if player wins the game

    public static void BlackJack() {
        deck = new ArrayList<>();
        playerHand = new ArrayList<>();
        dealerHand = new ArrayList<>();
        playerScore = 0;
        dealerScore = 0;
        random = new Random();
        scanner = new Scanner(System.in);
        printSeparator();
        System.out.println("\t\t\t\t\t\tWelcome to BlackJack!");
        printSeparator();
        initializeDeck();
        shuffleDeck();
        dealInitialCards();

        while (true) {
            displayHands();
            if (playerScore == 21) {
                System.out.println("\t\t\t\t\t\tYou win! BlackJack!");
                printSeparator();
                playerWins = true;
                break;
            }
            if (playerScore > 21) {
                System.out.println("\t\t\t\t\t\tYou bust! Dealer wins!");
                printSeparator();
                playerWins = false;
                break;
            }
            System.out.println("Choose an action:\t[1] Hit\t [2] Stand");
            String choice = String.valueOf(getPlayerChoice());
            printSeparator();

            if (choice.equals("1")) {
                hitPlayer();
            } else if (choice.equals("2")) {
                playDealerTurn();
                determineWinner();
                break;
            }
        }
        if (playAgain()) {
            resetGame();
            BlackJack();
        } else {
            System.out.println("\t\t\t\t\t\t\t Thank you for playing!");
            printSeparator();
            System.out.println("\t\t\t\t\t\t\tReturning to Library...");
            printSeparator();
        }
        promptLoading();
        printNext();
        MainSystem.Library();
    }

    private static void initializeDeck() {
        deck.clear();

        String[] suits = {"Hearts", "Diamonds", "Clubs", "Spades"};
        String[] ranks = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K", "A"};

        // Generate the deck of cards
        for (String suit : suits) {
            for (String rank : ranks) {
                deck.add(rank + " of " + suit);
            }
        }
    }

    private static void shuffleDeck() {
            for (int i = deck.size() - 1; i > 0; i--) {
                int j = random.nextInt(i + 1);
                String temp = deck.get(i);
                deck.set(i, deck.get(j));
                deck.set(j, temp);
        }
    }
    private static void dealInitialCards() {
        playerHand.clear();
        dealerHand.clear();

        // Deal two cards to the player and the dealer
        for (int i = 0; i < 2; i++) {
            playerHand.add(deck.remove(deck.size() - 1));
            dealerHand.add(deck.remove(deck.size() - 1));
        }
        calculateScores();
    }

    private static void displayHands() {
        System.out.println("Player's hand: " + playerHand + " (Score: " + playerScore + ")");
        System.out.println("Dealer's hand: " + dealerHand.get(0));
        printSeparator();
    }

    private static int getPlayerChoice() {
        int choice = scanner.nextInt();

        while (choice != 1 && choice != 2) {
            System.out.println("Invalid choice! Choose an action: (1) Hit, (2) Stand");
            choice = scanner.nextInt();
            printSeparator();
        }
        return choice;
    }

    private static void hitPlayer() {
        playerHand.add(deck.remove(deck.size() - 1));
        calculateScores();
    }

    private static void playDealerTurn() {
        while (dealerScore < 17) {
            dealerHand.add(deck.remove(deck.size() - 1));
            calculateScores();
        }
    }

    private static void calculateScores() {
        playerScore = calculateScore(playerHand);
        dealerScore = calculateScore(dealerHand);
    }

    private static int calculateScore(List<String> hand) {
        int score = 0;
        int numAces = 0;

        // Calculate the score of the hand
        for (String card : hand) {
            String rank = card.split(" ")[0];

            if (rank.equals("A")) {
                score += 11;
                numAces++;
            } else if (rank.equals("K") || rank.equals("Q") || rank.equals("J")) {
                score += 10;
            } else {
                score += Integer.parseInt(rank);
            }
        }
        // Adjust the score if there are aces and the score is over 21
        while (score > 21 && numAces > 0) {
            score -= 10;
            numAces--;
        }
        return score;
    }

    private static void determineWinner() {
        System.out.println("Player's hand: " + playerHand + " (Score: " + playerScore + ")");
        System.out.println("Dealer's hand: " + dealerHand + " (Score: " + dealerScore + ")");

        // Compare scores to determine the winner
        if (playerScore == dealerScore) {
            System.out.println("It's a tie!");
            playerWins = false;
        } else if (playerScore > dealerScore || dealerScore > 21) {
            printSeparator();
            System.out.println("You win!");
            printSeparator();
            playerWins = true;
        } else {
            System.out.println("Dealer wins!");
            printSeparator();
            playerWins = false;
        }
    }

    private static boolean playAgain() {
        System.out.println("Do you want to play again? [Y] Yes\t[N] No");
        scanner.nextLine(); // Consume the newline character from previous input
        String choice = scanner.nextLine().trim().toUpperCase();
        printSeparator();

        while (!choice.equals("Y") && !choice.equals("N")) {

            System.out.println("Invalid choice! Do you want to play again? [Y] Yes\t[N] No");
            choice = scanner.nextLine().trim().toUpperCase();
            printSeparator();
            if (choice.equals("N")) {
                System.out.println("\t\t\t\t\t\t\t Thank you for playing!");
                printSeparator();
                System.out.println("\t\t\t\t\t\t\tReturning to Library...");
                printSeparator();
                promptLoading();
                printNext();
                MainSystem.Library();
            }
        }
        return choice.equals("Y");
    }

    private static void resetGame() {
        playerHand.clear();
        dealerHand.clear();
        playerScore = 0;
        dealerScore = 0;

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
