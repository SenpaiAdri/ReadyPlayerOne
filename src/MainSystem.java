import java.io.*;
import java.util.Scanner;

public class MainSystem {

    private static final File file = new File("src\\AccountRecords.txt");   //set up database's location
    public static final String Account_File = file.getAbsolutePath();
    static Scanner sc = new Scanner(System.in);
    static int coin = 0;        //initialize coin value
    static String username;     //initialize username for later use
    static String game1, game2, game3, game4, game5, game6, game7, game8, game9;        //store games that are owned

        //MAIN METHOD
    public static void main(String[] args) {
        printSeparator();
        System.out.println("\t\tWelcome to Ready Player One!");
        LogInSystem();
    }

        //LIBRARY SYSTEM
    public static void Library() {
        //check if player wins
        if (Game1.playerWins || Game2.playerWins || Game3.playerWins || Game4.playerWins || Game5.playerWins || Game6.playerWins || Game7.playerWins || Game8.playerWins || Game9.playerWins) {
            //if player wins, update the coin value
            currency();
        }
        //display username and coin total
        printSeparator();
        System.out.println("\t\t\t\t\t Welcome to your Ready Player One!");
        printSeparator();
        System.out.println("Username: "  + username + "\n" +"Coin(s): " + getCurrentCoins(username));
        printSeparator();

        //display games
        DisplayOwnedGames(game1, game2, game3, game4, game5, game6, game7, game8, game9);

        /*
        * GAME1 = GUESS THE NUMBER
        * GAME2 = GUESS THE LETTER
        * GAME3 = GUESS MARIO CHARACTER
        * GAME4 = MATCH THE SYMBOL
        * GAME5 = ROCK PAPER SCISSORS
        * GAME6 = CRUZ(UNDER DEVELOPMENT)
        * GAME7 = BLACKJACK
        * GAME8 = TIC TAC TOE
        * GAME9 = SIX HOURS GAME
        */

        System.out.print("Response: ");
        String decide = sc.next();
        printSeparator();
        if (decide.equals("1") && !game1.equals("0")) {   //transfer to Game1 if game is owned
            printNext();
            Game1.GuessTheNumber();
        }
        else if (decide.equals("2") && !game2.equals("0")) {   //transfer to Game2 if game is owned
            printNext();
            Game2.GuessTheLetter();
        }
        else if (decide.equals("3") && !game3.equals("0")) {   //transfer to Game3 if game is owned
            printNext();
            Game3.GuessMarioCharacter();
        }
        else if (decide.equals("4") && !game4.equals("0")) {   //transfer to Game4 if game is owned
            printNext();
            Game4.MatchTheSymbol();
        }
        else if (decide.equals("5") && !game5.equals("0")) {   //transfer to Game5 if game is owned
            printNext();
            Game5.RockPaperScissors();
        }
        else if (decide.equals("6") && !game6.equals("0")) {   //transfer to Game6 if game is owned
            printNext();
            Game6.Eridu();
        }
        else if (decide.equals("7") && !game7.equals("0")) {   //transfer to Game7 if game is owned
            printNext();
            Game7.BlackJack();
        }
        else if (decide.equals("8") && !game8.equals("0")) {   //transfer to Game8 if game is owned
            printNext();
            Game8.TicTacToeGame();
        }
        else if (decide.equals("9") && !game9.equals("0")) {   //transfer to Game9 if game is owned
            printNext();
            Game9.SixHoursGame();
        }
        else if (decide.equalsIgnoreCase("S")) {  //transfer to shop
            printNext();
            Shop.MainShop();
        }
        else if (decide.equalsIgnoreCase("E")) {  //log out
            System.out.println("\t\t\t\t\t\t\t\tSigning out...");
            printSeparator();
            promptLoading();
            printNext();
            main(null);
        } else {
            System.out.println("Invalid input, try again.");
            printSeparator();
            Library();
        }

    }

    //This method display's the game
    private static void DisplayOwnedGames(String game1, String game2, String game3, String game4, String game5, String game6, String game7, String game8, String game9) {
        System.out.println("Choose a game: ");
        //Game1
        if (game1.equals("1")) {
            System.out.println("\t[1] Guess the Number");
        }
        if (game2.equals("1")) {
            System.out.println("\t[2] Guess the Letter");
        }
        //Game2
        if (game3.equals("1")) {
            System.out.println("\t[3] Guess Mario Character");
        }
        //Game3
        if (game4.equals("1")) {
            System.out.println("\t[4] Match the Symbols");
        }
        //Game4
        if (game5.equals("1")) {
            System.out.println("\t[5] Rock Paper Scissors");
        }
        //Game6
        if (game6.equals("1")) {
            System.out.println("\t[6] Eridu");
        }
        //Game7
        if (game7.equals("1")) {
            System.out.println("\t[7] BlackJack");
        }
        //Game8
        if (game8.equals("1")) {
            System.out.println("\t[8] Tic Tac Toe");
        }
        //Game9
        if (game9.equals("1")) {
            System.out.println("\t[9] Six Hours Game");
        }

        System.out.println("\n\t[S] Shop\n\t[E] Sign out");
        printSeparator();
    }

        //CURRENCY SYSTEM
    public static void currency() {
        //update current coin
        coin = getCurrentCoins(username);

        try {
            int updatedCoin = GameReward();

            //this method copy and rewrite the text in the file
            //initialize the data to store the data to be written and also read the coins in the file
            StringBuilder storedDataToUpdate = new StringBuilder();
            BufferedReader br = new BufferedReader(new FileReader(Account_File));
            String line;

            //scan the txt file
            while ((line = br.readLine()) != null) {
                //split the line in the file
                String[] data = line.split(", ");
                //store the id to be used and other data to write in the file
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

                //store the new data if id matches in the line
                if (ID.equals(username) && (Game1.playerWins || Game2.playerWins || Game3.playerWins || Game4.playerWins || Game5.playerWins || Game6.playerWins || Game7.playerWins || Game8.playerWins || Game9.playerWins)) {
                    //store the old data and the updated coin value
                    String newData = ID + ", " + data2 + ", " + updatedCoin + ", " +
                            game1 + ", " + game2 + ", " + game3 + ", " + game4 + ", " + game5 + ", " + game6 + ", " + game7 + ", " + game8 + ", " + game9;
                    ResetPlayerWins();
                    storedDataToUpdate.append(newData);
                } else {
                    //keep the old data
                    storedDataToUpdate.append(line);
                }
                //input new line
                storedDataToUpdate.append("\n");
            }

            //method to write the data into the file
            File outputFile = new File(Account_File);
            try (PrintWriter pw = new PrintWriter(new FileOutputStream(outputFile, false))) {
                // Write the updated data to the file
                pw.print(storedDataToUpdate);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //This method updates the coin's updater to add in the user's current coin value
    public static int GameReward() {
        //check if the user wins the game. Add a coin if the user win
        //set coin variable to be used later
        int updatedCoin = coin;

        //Game 1(Guess the Number) reward
        if (Game1.playerWins) {
            //update coin if user wins
            updatedCoin = ++coin;
            //notify the user if the coin was added as a reward for winning
            printSeparator();
            System.out.println("\t\t\t\t1 coin added.");
        }

        //Game 2(Guess the Letter) reward
        if (Game2.playerWins) {
            //update coin if user wins
            updatedCoin = ++coin;
            //notify the user if the coin was added as a reward for winning
            printSeparator();
            System.out.println("\t\t\t\t1 coin added.");
        }

        //Game 3(Guess the Mario Character) reward
        if (Game3.playerWins) {
            //update coin if user wins
            updatedCoin = 2 + coin;
            //notify the user if the coin was added as a reward for winning
            printSeparator();
            System.out.println("\t\t\t\t2 coin added.");
        }

        //Game 4(Match the Symbol) reward
        if (Game4.playerWins) {
            //update coin if user wins
            updatedCoin = 20 + coin;
            //notify the user if the coin was added as a reward for winning
            printSeparator();
            System.out.println("\t\t\t\t20 coin added.");
        }

        //Game 5 reward
        if (Game5.playerWins) {
            //update coin if user wins
            updatedCoin = 5 + coin;
            //notify the user if the coin was added as a reward for winning
            printSeparator();
            System.out.println("\t\t\t\t5 coin added.");
        }

        //Game 6 reward
        if (Game6.playerWins) {
            //update coin if user wins
            updatedCoin = 10 + coin;
            //notify the user if the coin was added as a reward for winning
            printSeparator();
            System.out.println("\t\t\t\t10 coin added.");
        }

        //Game 7 reward
        if (Game7.playerWins) {
            //update coin if user wins
            updatedCoin = 5 + coin;
            //notify the user if the coin was added as a reward for winning
            printSeparator();
            System.out.println("\t\t\t\t5 coin added.");
        }

        //Game 8 reward
        if (Game8.playerWins) {
            //update coin if user wins
            updatedCoin = (5 + coin);
            //notify the user if the coin was added as a reward for winning
            printSeparator();
            System.out.println("\t\t\t\t5 coin added.");
        }

        //check if the user wins a game and print the current/updated coin
        if (Game9.playerWins) {
            //update coin if user wins
            updatedCoin = 15 + coin;
            //notify the user if the coin was added as a reward for winning
            printSeparator();
            System.out.println("\t\t\t\t15 coin added.");
        }

        return updatedCoin;
    }

    //Get the current coin value
    public static int getCurrentCoins(String id) {
        //reads the file and return the current amount of coin
        try (BufferedReader br = new BufferedReader(new FileReader(Account_File))) {
            String line;
            while ((line = br.readLine()) != null) {
                //splits the line when it sees a ", "
                String[] data = line.split(", ");

                //store the ID and the data
                String currentId = data[0];

                //if the line matches in the ID, return the coin stored
                if (currentId.equals(id)) {
                    // Found the matching ID, return the amount of coins
                    return Integer.parseInt(data[2]);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        //return its value as it is
        return 0;
    }

        //LOG IN SYSTEM
    public static void LogInSystem(){
        //initialize the boolean for loop
        boolean loggedIn = false;

        while(!loggedIn) {
            //asks the user where to go
            printSeparator();
            System.out.println("Please log in to continue:\n\t[1] Log In\n\t[2] Sign Up\n\t[3] Exit");
            printSeparator();
            String decide;
            System.out.print("Response: ");
            decide = sc.next();

            if (decide.equalsIgnoreCase("1")){ // log in
                loggedIn = logIn();
            } else if (decide.equalsIgnoreCase("2")) { // sign up
                printSeparator();
                System.out.println("\t\t\t\t\t You are now creating an account.");
                signUp();
            } else if (decide.equalsIgnoreCase("3")) { // exit
                printSeparator();
                printNext();
                printSeparator();
                System.out.println("\t\t\t\t\t\t\tExiting system...");
                printSeparator();
                promptLoading();
                System.exit(0);
            } else {
                printSeparator();
                System.out.println("Check input. Try again.");
            }
        }
        Library();
    }

    //Log-in Method
    private static boolean logIn(){

        //set the scanner for user input(for logic use since space line sometimes gives error or logical problems)
        Scanner ScanUsername = new Scanner(System.in);
        Scanner ScanPassword = new Scanner(System.in);

        //prompt the user's account
        printSeparator();
        System.out.print("Enter Username: ");
        String username = ScanUsername.next();
        MainSystem.username = username;

        System.out.print("Enter Password: ");
        String password = ScanPassword.next();

        printSeparator();

        try {
            //initialize method to read the file
            File accounts = new File(Account_File);
            Scanner fileScanner = new Scanner(accounts);

            //scans the file
            while (fileScanner.hasNext()) {
                //stores the line in the text file to the line data
                String line = fileScanner.nextLine();
                //splits the line when the content found ", "
                String[] account = line.split(", ");

                //stores the data to be compared
                String UsernameContainer = account[0];
                String PasswordContainer = account[1];
                String AccountCoin = account[2];

                //also, store the owned games to know what is needed to be shown
                String game1 = account[3];
                String game2 = account[4];
                String game3 = account[5];
                String game4 = account[6];
                String game5 = account[7];
                String game6 = account[8];
                String game7 = account[9];
                String game8 = account[10];
                String game9 = account[11];

                /*
                * string question
                *
                * */

                //when success logging in, account coin will be updated in the global variable data
                coin = Integer.parseInt(AccountCoin);

                if (username.equals(UsernameContainer) && password.equals(PasswordContainer)) {
                    System.out.println("\t\t\t\t\t\tLogin Successful! Loading...");
                    printSeparator();
                    promptLoading();
                    printNext();

                    //method to know what are the games that are owned
                    GetGameMethod(game1, game2, game3, game4, game5, game6, game7, game8, game9);

                    //reset's the game winning status(for logic use)
                    ResetPlayerWins();

                    //returns true to break the loop in the log in system
                    return true;
                }
            }
            System.out.println("Invalid username or password, please try again.");
            fileScanner.close();
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
        return false;
    }

    //This method checks the user's owned Games
    private static void GetGameMethod(String game1, String game2, String game3, String game4, String game5, String game6, String game7, String game8, String game9) {
        //Game1
        if (game1.equals("1")) {
            MainSystem.game1 = "1";
        } else {
            MainSystem.game1 = "0";
        }
        //Game2
        if (game2.equals("1")) {
            MainSystem.game2 = "1";
        } else {
            MainSystem.game2 = "0";
        }
        //Game3
        if (game3.equals("1")) {
            MainSystem.game3 = "1";
        } else {
            MainSystem.game3 = "0";
        }
        //Game4
        if (game4.equals("1")) {
            MainSystem.game4 = "1";
        } else {
            MainSystem.game4 = "0";
        }
        //Game5
        if (game5.equals("1")) {
            MainSystem.game5 = "1";
        } else {
            MainSystem.game5 = "0";
        }
        //Game6
        if (game6.equals("1")) {
            MainSystem.game6 = "1";
        } else {
            MainSystem.game6 = "0";
        }
        //Game7
        if (game7.equals("1")) {
            MainSystem.game7 = "1";
        } else {
            MainSystem.game7 = "0";
        }
        //Game8
        if (game8.equals("1")) {
            MainSystem.game8 = "1";
        } else {
            MainSystem.game8 = "0";
        }
        //Game9
        if (game9.equals("1")) {
            MainSystem.game9 = "1";
        } else {
            MainSystem.game9 = "0";
        }
    }

    //Sign-up Method
    private static void signUp(){
        //set up scanner for username and password(for logic use)
        Scanner ScanUsername = new Scanner(System.in);
        Scanner ScanPassword = new Scanner(System.in);

        //input new username
        printSeparator();
        System.out.println("Note: Username and Password should not contain any white spaces.\n");
        System.out.print("Enter Username: ");
        String username = ScanUsername.nextLine();

        //input new password
        System.out.print("Enter Password: ");
        String password = ScanPassword.nextLine();

        //Check if the username already exists or contains a space
        if (username.contains(" ") || password.contains(" ")) {
            System.out.println("Invalid username or password. Please try again.");
            LogInSystem();
            return;     //breaks
        }
        if (isUsernameExists(username)) {
            System.out.println("Username Already Exists. Please try again.");
            LogInSystem();
            return;     //breaks
        }
        printSeparator();

        //initialize coin variable as the starting coin of the account
        int signUpCoin = 0;
        try {
            //method to write the data
            FileWriter file = new FileWriter(Account_File, true);

            //the pattern in the txt file is >> USERNAME, PASSWORD, COIN, GAME1, GAME2, GAME3, GAME4, GAME5, GAME6, GAME7, GAME8, GAME9
            //  0 for not owned, 1 for owned
            //the game1 is 1 because it is free
            file.write(username + ", " + password + ", " + signUpCoin +
                    ", " + 1 + ", " + 0 + ", " + 0 + ", " + 0 + ", " + 0 + ", " + 0 + ", " + 0 + ", " + 0 + ", " + 0 +"\n");
            file.close();

            System.out.println("\t\t\t\t\t\t\tSign Up Success.");
            printSeparator();
            System.out.println("\t\t\t\t\t  Returning to Login page...");
            promptLoading();

            //reset's the Game's winning status(for logic use)
            ResetPlayerWins();
        } catch (IOException e){
            System.out.println("Error occurred, please try again.");
        }
    }

    //this method return true if the username entered has already been taken
    private static boolean isUsernameExists(String username) {
        //this method scans the whole file and checks if the username exist in the file
        try {
            File file = new File(Account_File);
            Scanner fileScanner = new Scanner(file);

            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] userData = line.split(", ");
                String existingUsername = userData[0];

                if (existingUsername.equals(username)) {
                    return true; // Username already exists
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return false; // Username doesn't exist
    }

    //This method reset's every game's winning condition(For logic use)
    public static void ResetPlayerWins() {
        Game1.playerWins = false;
        Game2.playerWins = false;
        Game3.playerWins = false;
        Game4.playerWins = false;
        Game5.playerWins = false;
        Game6.playerWins = false;
        Game7.playerWins = false;
        Game8.playerWins = false;
        Game9.playerWins = false;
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