import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.Random;
public class Game5 {
    public static boolean playerWins;
    static Scanner scan = new Scanner(System.in);
    public static void RockPaperScissors() {
        boolean winnerStatus = mainGame();
        if (winnerStatus){
            System.out.println("You won!");
            playerWins = true;
        }else {
            printSeparator();
            System.out.println("You lost! :(");
            printSeparator();
            playerWins = false;
        }
        printSeparator();
        System.out.println("\t\t\t\t\t\t\tReturning to Library...");
        printSeparator();
        promptLoading();
        printNext();
        MainSystem.Library();
    }
    public static boolean mainGame(){
        int roundNum = 1;
        int playerScore = 0;
        int botScore = 0;
        System.out.println("Welcome to rock paper scissors");
        while (true) {
            String decision;
            printSeparator();
            System.out.println("Round " + roundNum);
            printSeparator();
            System.out.println("\t[R] Rock");
            System.out.println("\t[P] Paper");
            System.out.println("\t[S] Scissor");
            printSeparator();
            while (true){
                try {
                    System.out.print("Choose a move: ");
                    decision = scan.nextLine();
                    printSeparator();
                    if (decision.length()>1){
                        throw new InputMismatchException();
                    }
                    if (Character.isDigit(decision.charAt(0))){
                        throw new StringIndexOutOfBoundsException();
                    }
                    if (!decision.equalsIgnoreCase("R") && !decision.equalsIgnoreCase("P") && !decision.equalsIgnoreCase("S") ){
                        throw new IOException();
                    }
                    break;
                } catch (InputMismatchException e){
                    System.out.println("Must only input one character");
                    printSeparator();
                } catch (StringIndexOutOfBoundsException e){
                    System.out.println("Numbers are not allowed!");
                    printSeparator();
                } catch (IOException e){
                    System.out.println("You must only choose between R, P, or S");
                    printSeparator();
                }
            }
            String playerMove = "";
            if (decision.equalsIgnoreCase("R")){
                System.out.println("You played Rock!");
                playerMove = "Rock";
            } else if (decision.equalsIgnoreCase("P")) {
                System.out.println("You played Paper");
                playerMove = "Paper";
            } else if (decision.equalsIgnoreCase("S")) {
                System.out.println("You played Scissor");
                playerMove = "Scissor";
            }
            Random random = new Random();
            int robotDecision = random.nextInt(1, 4);
            String robotMove = "";
            if (robotDecision == 1) {
                robotMove = "Rock";
            }
            if (robotDecision == 2){
                robotMove = "Paper";
            }
            if (robotDecision == 3){
                robotMove = "Scissor";
            }
            System.out.println("Robot played " + robotMove);

            if (playerMove.equalsIgnoreCase(robotMove)){
                printSeparator();
                System.out.println("Draw");
                printSeparator();
            } else if (playerMove.equalsIgnoreCase("Rock") && robotMove.equalsIgnoreCase("Paper")) {
                botScore++;
            }else if (playerMove.equalsIgnoreCase("Rock") && robotMove.equalsIgnoreCase("Scissor")) {
                playerScore++;
            } else if (playerMove.equalsIgnoreCase("Paper") && robotMove.equalsIgnoreCase("Rock")) {
                playerScore++;
            } else if (playerMove.equalsIgnoreCase("Paper") && robotMove.equalsIgnoreCase("Scissor")) {
                botScore++;
            } else if (playerMove.equalsIgnoreCase("Scissor") && robotMove.equalsIgnoreCase("Rock")) {
                botScore++;
            } else if (playerMove.equalsIgnoreCase("Scissor") && robotMove.equalsIgnoreCase("Paper")) {
                playerScore++;
            }
            if(playerScore == 3){
                return true;
            } else if (botScore == 3) {
                return false;
            } else {
                System.out.println("Player score: " + playerScore);
                System.out.println("Bot score: " + botScore);
                roundNum++;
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