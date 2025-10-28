import java.io.*;
import java.util.Scanner;

public class Shop {
    static Scanner sc = new Scanner(System.in);

    //initialize game prize
    static int game2Price = 5;
    static int game3Price = 5;
    static int game4Price = 5;
    static int game5Price = 10;
    static int game6Price = 10;
    static int game7Price = 20;
    static int game8Price = 30;
    static int game9Price = 30;

    //SHOP SYSTEM
    public static void MainShop() {
        MainSystem.coin = MainSystem.getCurrentCoins(MainSystem.username);
        //prints the content of the shop
        printSeparator();
        System.out.println("\t\t\t\t\t\t\t\t[ S H O P ]");
        printSeparator();
        System.out.println("Coin(s): " + MainSystem.coin);
        System.out.print("\n");
        //displays games available to buy
        DisplayGamesNotOwned();

        //initialize the decision
        String decide = "";

        //input the user decision
        //loop until the decision is E
        while(!decide.equalsIgnoreCase("E")){
            //inputs the user decision
            System.out.print("Response: ");
            decide = sc.nextLine();
            printSeparator();

            //exits in the shop
            if (decide.equalsIgnoreCase("E")) {
                System.out.println("\t\t\t\t\t\t\tReturning to Library...");
                printSeparator();
                promptLoading();
                printNext();
                MainSystem.Library();
            }
            //buy game 2
            else if (decide.equals("2") && MainSystem.game2.equals("0") && (MainSystem.coin >= game2Price)){
                BuyGames(decide);
            }
            //buy game 3
            else if (decide.equals("3") && MainSystem.game3.equals("0") && (MainSystem.coin >= game3Price)){
                BuyGames(decide);
            }
            //buy game 4
            else if (decide.equals("4") && MainSystem.game4.equals("0") && (MainSystem.coin >= game4Price)){
                BuyGames(decide);
            }
            //buy game 5
            else if (decide.equals("5") && MainSystem.game5.equals("0") && (MainSystem.coin >= game5Price)){
                BuyGames(decide);
            }
            //buy game 6
            else if (decide.equals("6") && MainSystem.game6.equals("0") && (MainSystem.coin >= game6Price)){
                BuyGames(decide);
            }
            //buy game 7
            else if (decide.equals("7") && MainSystem.game7.equals("0") && (MainSystem.coin >= game7Price)){
                BuyGames(decide);
            }
            //buy game 8
            else if (decide.equals("8") && MainSystem.game8.equals("0") && (MainSystem.coin >= game8Price)){
                BuyGames(decide);
            }
            //buy game 9
            else if (decide.equals("9") && MainSystem.game9.equals("0") && (MainSystem.coin >= game9Price)){
                BuyGames(decide);
            }
            //display this if game coin is less than the game price
            else if (decide.matches("[2-4]") && (MainSystem.coin < game2Price || MainSystem.coin < game3Price || MainSystem.coin < game4Price)) {
                System.out.println("Insufficient coin, Play games and win to earn coin.");
            }
            else if (decide.matches("[5-6]") && MainSystem.coin < game5Price || MainSystem.coin < game6Price) {
                System.out.println("Insufficient coin, Play games and win to earn coin.");
            }
            else if (decide.equals("7") && MainSystem.coin < game7Price) {
                System.out.println("Insufficient coin, Play games and win to earn coin.");
            }
            else if (decide.matches("[8-9]") && (MainSystem.coin < game8Price || MainSystem.coin < game9Price)) {
                System.out.println("Insufficient coin, Play games and win to earn coin.");
            }
            else {
                System.out.println("Wrong input. Try Again.");
                printSeparator();
            }
        }
    }

    //Method to display games available in the shop
    public static void DisplayGamesNotOwned(){
        //Game1 is free
        //Game2
        if (MainSystem.game2.equals("0")) {
            System.out.println("\t[2] Guess the Letter\t\t:5 coins");
        }
        //Game3
        if (MainSystem.game3.equals("0")) {
            System.out.println("\t[3] Guess Mario Character\t:5 coins");
        }
        //Game4
        if (MainSystem.game4.equals("0")) {
            System.out.println("\t[4] Match the Symbols\t\t:5 coins");
        }
        //Game5
        if (MainSystem.game5.equals("0")) {
            System.out.println("\t[5] Rock Paper Scissors\t\t:10 coins");
        }
        //Game6
        if (MainSystem.game6.equals("0")) {
            System.out.println("\t[6] Eridu\t\t\t\t\t:10 coins");
        }
        //Game7
        if (MainSystem.game7.equals("0")) {
            System.out.println("\t[7] BlackJack \t\t\t\t:20 coins");
        }
        //Game8
        if (MainSystem.game8.equals("0")) {
            System.out.println("\t[8] Tic Tac Toe\t\t\t\t:30 coins");
        }
        //Game9
        if (MainSystem.game9.equals("0")) {
            System.out.println("\t[9] Six Hours Game\t\t\t:30 coins");
        }

        //notify the user if they had all the games
        if (MainSystem.game2.equals("1") && MainSystem.game3.equals("1") && MainSystem.game4.equals("1") && MainSystem.game5.equals("1") && MainSystem.game6.equals("1") && MainSystem.game7.equals("1") && MainSystem.game8.equals("1") && MainSystem.game9.equals("1")) {
            System.out.println("\tNo games currently on the market.");
        }

        System.out.println("\n\t[E] Return");
        printSeparator();
    }

    //method to buy games and update the database
    //this system is a bit similar to the currency system
    //BUY SYSTEM
    public static void BuyGames(String decide) {
        try {
            StringBuilder storeDataToUpdate = new StringBuilder();
            BufferedReader reader = new BufferedReader(new FileReader(MainSystem.Account_File));
            String line;

            while ((line = reader.readLine()) != null){
                //splits the data
                String[] data = line.split(", ");
                //store the data to be used later
                String ID = data[0];
                String data2 = data[1];

                //copy the state of owned games
                String game1 = data[3];
                String game2 = data[4];
                String game3 = data[5];
                String game4 = data[6];
                String game5 = data[7];
                String game6 = data[8];
                String game7 = data[9];
                String game8 = data[10];
                String game9 = data[11];

                //method to store the new data or old data into the StringBuilder
                //buy game 2
                if (ID.equals(MainSystem.username) && decide.equals("2") && !game2.equals("1")) {
                    String newData = ID + ", " + data2 + ", " + (MainSystem.coin - game2Price) + ", " +
                            game1 + ", " + 1 + ", " + game3 + ", " + game4 + ", " + game5 + ", " + game6 + ", " + game7 + ", " + game8 + ", " + game9;
                    storeDataToUpdate.append(newData);
                    MainSystem.game2 = "1";
                    System.out.println("Game 2 bought successfully!");
                    printSeparator();
                }
                //buy game 3
                else if (ID.equals(MainSystem.username) && decide.equals("3") && !game3.equals("1")) {
                    String newData = ID + ", " + data2 + ", " + (MainSystem.coin - game3Price) + ", " +
                            game1 + ", " + game2 + ", " + 1 + ", " + game4 + ", " + game5 + ", " + game6 + ", " + game7 + ", " + game8 + ", " + game9;
                    storeDataToUpdate.append(newData);
                    MainSystem.game3 = "1";
                    System.out.println("Game 3 bought successfully!");
                    printSeparator();
                }
                //buy game 4
                else if (ID.equals(MainSystem.username) && decide.equals("4") && !game4.equals("1")) {
                    String newData = ID + ", " + data2 + ", " + (MainSystem.coin - game4Price) + ", " +
                            game1 + ", " + game2 + ", " + game3 + ", " + 1 + ", " + game5 + ", " + game6 + ", " + game7 + ", " + game8 + ", " + game9;
                    storeDataToUpdate.append(newData);
                    MainSystem.game4 = "1";
                    System.out.println("Game 4 bought successfully!");
                    printSeparator();
                }
                //buy game 5
                else if (ID.equals(MainSystem.username) && decide.equals("5") && !game5.equals("1")) {
                    String newData = ID + ", " + data2 + ", " + (MainSystem.coin - game5Price) + ", " +
                            game1 + ", " + game2 + ", " + game3 + ", " + game4 + ", " + 1 + ", " + game6 + ", " + game7 + ", " + game8 + ", " + game9;
                    storeDataToUpdate.append(newData);
                    MainSystem.game5 = "1";
                    System.out.println("Game 5 bought successfully!");
                    printSeparator();
                }
                //buy game 6
                else if (ID.equals(MainSystem.username) && decide.equals("6") && !game6.equals("1")) {
                    String newData = ID + ", " + data2 + ", " + (MainSystem.coin - game6Price) + ", " +
                            game1 + ", " + game2 + ", " + game3 + ", " + game4 + ", " + game5 + ", " + 1 + ", " + game7 + ", " + game8 + ", " + game9;
                    storeDataToUpdate.append(newData);
                    MainSystem.game6 = "1";
                    System.out.println("Game 6 bought successfully!");
                    printSeparator();
                }
                //buy game 7
                else if (ID.equals(MainSystem.username) && decide.equals("7") && !game7.equals("1")) {
                    String newData = ID + ", " + data2 + ", " + (MainSystem.coin - game7Price) + ", " +
                            game1 + ", " + game2 + ", " + game3 + ", " + game4 + ", " + game5 + ", " + game6 + ", " + 1 + ", " + game8 + ", " + game9;
                    storeDataToUpdate.append(newData);
                    MainSystem.game7 = "1";
                    System.out.println("Game 7 bought successfully!");
                    printSeparator();
                }
                //buy game 8
                else if (ID.equals(MainSystem.username) && decide.equals("8") && !game8.equals("1")) {
                    String newData = ID + ", " + data2 + ", " + (MainSystem.coin - game8Price) + ", " +
                            game1 + ", " + game2 + ", " + game3 + ", " + game4 + ", " + game5 + ", " + game6 + ", " + game7 + ", " + 1 + ", " + game9;
                    storeDataToUpdate.append(newData);
                    MainSystem.game8 = "1";
                    System.out.println("Game 8 bought successfully!");
                    printSeparator();
                }
                //buy game9
                else if (ID.equals(MainSystem.username) && decide.equals("9") && !game9.equals("1")) {
                    String newData = ID + ", " + data2 + ", " + (MainSystem.coin - game9Price) + ", " +
                            game1 + ", " + game2 + ", " + game3 + ", " + game4 + ", " + game5 + ", " + game6 + ", " + game7 + ", " + game8 + ", " + 1;
                    storeDataToUpdate.append(newData);
                    MainSystem.game9 = "1";
                    System.out.println("Game 9 bought successfully!");
                    printSeparator();
                } else {
                    //keep the data from what it is
                    storeDataToUpdate.append(line);
                }
                //add newline to write in the file
                storeDataToUpdate.append("\n");

            }
            //this method writes the stored data into the file
            File outputFile = new File(MainSystem.Account_File);
            try (PrintWriter  pw = new PrintWriter(new FileOutputStream(outputFile, false))){
                //prints the new data
                pw.print(storeDataToUpdate);
            }
        } catch (Exception e) {
            //if there's an error, prints the cause of an error
            e.printStackTrace();
        }
        //back to library after the transaction has done
        System.out.println("\t\t\t\t\t\t\tReturning to Library...");
        printSeparator();
        promptLoading();
        printNext();
        MainSystem.Library();

    }

    //method to display a line between processes

    private static void printSeparator() {
        System.out.println("______________________________________________________________________________");
    }

    //this method prints a blank line (Assume that the user enter a new window)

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
