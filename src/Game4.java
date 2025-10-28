import java.util.*;

//Match the Symbols
public class Game4 {
    public static boolean playerWins;

    public static void MatchTheSymbol() {
        Scanner scanner = new Scanner(System.in);

            printSeparator();
            System.out.println("\t  Match the Symbols!");
            printSeparator();
            System.out.print("\n");
            printStartGrid();

        boolean playAgain;
        do {
            char[][] boxer = generateBoxer();
            char[][] box = generateBox();

            int counter = 0;
            int[] hold = new int[2];
            char[] holder = new char[2];
            boolean matched;

            do {
                try {
                    if (counter == 2) {
                        counter = 0;
                    }
                    printSeparator();
                    System.out.print("Enter a number (1-16) (Press Q to quit): ");
                    String userInput = scanner.nextLine();

                    if (userInput.equalsIgnoreCase("Q")) {
                        printSeparator();
                        System.out.println("\t\t\t\t\t\t\t\tYou quit the game.");
                        printSeparator();
                        System.out.println("\t\t\t\t\t\t\tReturning to Library...");
                        printSeparator();
                        promptLoading();
                        playerWins = false;
                        printNext();
                        MainSystem.Library();
                        return; // Breaks
                    }
                    int position = Integer.parseInt(userInput);

                    if (position < 1 || position > 16) {
                        printSeparator();
                        System.out.print("Enter a number (1-16) (Press Q to quit): ");
                        scanner.nextLine();
                        continue;
                    }

                    int row = (position - 1) / 4;
                    int column = (position - 1) % 4;

                    if (box[row][column] == boxer[row][column]) {
                        System.out.println("Symbol has already been revealed!");
                        continue;
                    }

                    box[row][column] = boxer[row][column];
                    printGrid(box);

                    if (isMatched(box, boxer)) {
                        System.out.println("\t\t\t\t\t\t\t\t\tCongratulations!");
                        System.out.println("\t\t\t\t\t\tYou have matched all symbols!");
                        printSeparator();
                        System.out.println("\t\t\t\t\t\t\tReturning to Library...");
                        printSeparator();
                        promptLoading();
                        playerWins = true;
                        MainSystem.Library();
                        break;
                    }

                    if (counter == 0) {
                        hold[0] = position;
                        holder[0] = box[row][column];
                    } else if (counter == 1) {
                        hold[1] = position;
                        holder[1] = box[row][column];
                    }

                    if (counter == 1) {
                        matched = holder[0] == holder[1];
                        if (matched) {
                            System.out.println("Matched!");
                        } else {
                            int row1 = (hold[0] - 1) / 4;
                            int column1 = (hold[0] - 1) % 4;
                            int row2 = (hold[1] - 1) / 4;
                            int column2 = (hold[1] - 1) % 4;
                            box[row1][column1] = ' ';
                            box[row2][column2] = ' ';
                            System.out.println("Symbols not matched!");
                        }
                    }
                    counter++;
                } catch (InputMismatchException | NumberFormatException e) {
                    printSeparator();
                    System.out.print("Enter a number (1-16) (Press Q to quit): ");
                    scanner.nextLine();
                }

            } while (true);
            playAgain = scanner.next().equalsIgnoreCase("N");
            scanner.nextLine();

        } while (!playAgain);
    }

    private static char[][] generateBoxer() {
        String symbols = "!!@@##$$%%&&??**";
        Random random = new Random();
        List<Integer> numbers = new ArrayList<>();
        boolean verifier;

        for (int i = 0; i < symbols.length(); i++) {
            do {
                verifier = false;
                int randomNumber = random.nextInt(symbols.length());
                if (!numbers.contains(randomNumber)) {
                    numbers.add(randomNumber);
                } else {
                    verifier = true;
                }
            } while (verifier);
        }

        char[][] boxer = new char[4][4];
        int index = 0;

        for (int i = 0; i < boxer.length; i++) {
            for (int j = 0; j < boxer.length; j++) {
                boxer[i][j] = symbols.charAt(numbers.get(index));
                index++;
            }
        }

        return boxer;
    }

    private static char[][] generateBox() {
        char[][] box = new char[4][4];
        for (char[] row : box) {
            Arrays.fill(row, ' ');
        }
        return box;
    }

    private static boolean isMatched(char[][] box, char[][] boxer) {
        return Arrays.deepEquals(box, boxer);
    }

    private static void printStartGrid() {
        int gridSize = 4;
        for (int row = 0; row < gridSize; row++) {
            for (int col = 0; col < gridSize; col++) {
                System.out.print(" [  ] ");
            }
            System.out.println("\n");
        }
    }

    private static void printGrid(char[][] grid) {
        printSeparator();
        System.out.print("\n");
        for (char[] row : grid) {
            for (char symbol : row) {
                System.out.print(" [ " + symbol + " ] ");
            }
            System.out.println("\n");
        }
        printSeparator();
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

