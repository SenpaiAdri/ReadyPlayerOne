import java.util.Random;
import java.util.Scanner;

//Tic Tac Toe
public class Game8 {

    //initialize the data needed
    static Random random = new Random(); //used as a method to be used as a computer move
    static Scanner sc = new Scanner(System.in);

    //1 if player wins
    static boolean playerWins; //used to know if the player wins

    public static void TicTacToeGame() {
        //initialize game board
        char[][] board = {
                {' ', ' ', ' '},
                {' ', ' ', ' '},
                {' ', ' ', ' '}};

        printSeparator();
        System.out.println("\t\t\t\t\t\tWelcome to TicTacToe Game!");
        printSeparator();

        //print the starting game board
        printGameBoard(board);

        //loops the game
        while (true) {
            //input user's move
            playerMove(board, sc);

            //check if game is finished after the move
            if (isGameFinished(board)){
                break;
            }
            //print the updated board
            printGameBoard(board);

            //the computer begins to move
            computerMove(board);

            //check if game is finished after the move
            if (isGameFinished(board)){
                break;
            }
            //print the updated board
            printGameBoard(board);
        }
        //the game ends
        GameOver();
    }

    private static void GameOver() {
        //returns to the library after the game is finished
        System.out.println("\t\t\t\t\t\t\t\tGame Over!");
        printSeparator();
        System.out.println("\t\t\t\t\t\t\tReturning to Library...");
        printSeparator();
        promptLoading();
        printNext();
        MainSystem.Library();
    }

    private static boolean isGameFinished(char[][] board) {
        //check if player wins
        if (
                //horizontals
                (board[0][0] == 'X' && board[0][1] == 'X' && board[0][2] == 'X') ||
                (board[1][0] == 'X' && board[1][1] == 'X' && board[1][2] == 'X') ||
                (board[2][0] == 'X' && board[2][1] == 'X' && board[2][2] == 'X') ||

                //verticals
                (board[0][0] == 'X' && board[1][0] == 'X' && board[2][0] == 'X') ||
                (board[0][1] == 'X' && board[1][1] == 'X' && board[2][1] == 'X') ||
                (board[0][2] == 'X' && board[1][2] == 'X' && board[2][2] == 'X') ||

                //diagonals
                (board[0][0] == 'X' && board[1][1] == 'X' && board[2][2] == 'X') ||
                (board[0][2] == 'X' && board[1][1] == 'X' && board[2][0] == 'X')) {

            //print the updated board
            printGameBoard(board);
            printSeparator();
            System.out.println("Player wins!");
            printSeparator();

            //update the boolean data to know that the player wins
            playerWins = true;
            return true;
        }
        //check if computer wins
        else if (
                //horizontals
                (board[0][0] == 'O' && board[0][1] == 'O' && board[0][2] == 'O') ||
                (board[1][0] == 'O' && board[1][1] == 'O' && board[1][2] == 'O') ||
                (board[2][0] == 'O' && board[2][1] == 'O' && board[2][2] == 'O') ||

                //verticals
                (board[0][0] == 'O' && board[1][0] == 'O' && board[2][0] == 'O') ||
                (board[0][1] == 'O' && board[1][1] == 'O' && board[2][1] == 'O') ||
                (board[0][2] == 'O' && board[1][2] == 'O' && board[2][2] == 'O') ||

                //diagonals
                (board[0][0] == 'O' && board[1][1] == 'O' && board[2][2] == 'O') ||
                (board[0][2] == 'O' && board[1][1] == 'O' && board[2][0] == 'O')) {

            //print the updated board
            printGameBoard(board);
            printSeparator();
            System.out.println("Computer wins!");
            printSeparator();

            //update the boolean data that the player didn't win
            playerWins = false;
            return true;
        }


        //method to know if there is an available slot to move
        for (char[] chars : board) {
            for (char aChar : chars) {
                if (aChar == ' ') {
                    return false;
                }
            }
        }

        //print the updated board
        printGameBoard(board);

        //if the method run's until this part, then it is a tie
        printSeparator();
        System.out.println("Tie! Game Over.");
        printSeparator();
        //update the boolean data that the player didn't win
        playerWins = false;
        return true;
    }

    //method for the computer's move
    private static void computerMove(char[][] board) {
        int computer;
        do {
            //generates a random int numbers for computer move then check if valid, loop again if not valid
            computer = random.nextInt(9) + 1;
        } while (!isValidMove(board, String.valueOf(computer)));

        //prompt the user to know what's the move of computer
        printSeparator();
        System.out.println("Computer choose " + computer);
        printSeparator();

        //calls the method to place the move of computer
        placeMove(board, Integer.toString(computer), 'O');
    }

    //method to call to know if the move is valid
    private static boolean isValidMove(char[][] board, String position) {

        //check if the move of either player or computer is blank
        return switch (position) {
            case "1" -> (board[0][0] == ' ');
            case "2" -> (board[0][1] == ' ');
            case "3" -> (board[0][2] == ' ');
            case "4" -> (board[1][0] == ' ');
            case "5" -> (board[1][1] == ' ');
            case "6" -> (board[1][2] == ' ');
            case "7" -> (board[2][0] == ' ');
            case "8" -> (board[2][1] == ' ');
            case "9" -> (board[2][2] == ' ');
            //return false if the slot is taken
            default -> false;
        };
    }

    //method to call when the player has to move
    private static void playerMove(char[][] board, Scanner sc) {
        String playerTurn;
        //loop until the move is valid
        while (true) {
            //ask the user's move
            printSeparator();
            System.out.print("Enter your turn (1-9): ");
            playerTurn = sc.nextLine();
            printSeparator();

            //check the move if valid
            if (isValidMove(board, playerTurn)) {
                break;
            } else {
                System.out.println(playerTurn + " not a valid move.");
            }
        }
        //update the player's move into the board
        placeMove(board, playerTurn, 'X');
    }

    //method to call to place the move
    private static void placeMove(char[][] board, String position, char symbol) {

        //places the move into specific slot when it is called
        switch (position) {
            case "1" -> board[0][0] = symbol;
            case "2" -> board[0][1] = symbol;
            case "3" -> board[0][2] = symbol;
            case "4" -> board[1][0] = symbol;
            case "5" -> board[1][1] = symbol;
            case "6" -> board[1][2] = symbol;
            case "7" -> board[2][0] = symbol;
            case "8" -> board[2][1] = symbol;
            case "9" -> board[2][2] = symbol;
        }
    }

    //method to call to print the board
    private static void printGameBoard(char[][] board) {
        //printing the game board
        System.out.println("\t|-----|-----|-----|");
        System.out.println("\t|  " + board[0][0] + "  |  " + board[0][1] + "  |  " + board[0][2] + "  |");
        System.out.println("\t|-----|-----|-----|");
        System.out.println("\t|  " + board[1][0] + "  |  " + board[1][1] + "  |  " + board[1][2] + "  |");
        System.out.println("\t|-----|-----|-----|");
        System.out.println("\t|  " + board[2][0] + "  |  " + board[2][1] + "  |  " + board[2][2] + "  |");
        System.out.println("\t|-----|-----|-----|");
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