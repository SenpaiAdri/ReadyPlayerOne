import java.util.Scanner;

//SIX HOURS GAME
public class Game9 {
    private static final int CAMERA_COUNT = 9;
    private static final int PLAYER_ROOM_CAMERA = 0;
    private static final int STARTING_CAMERA = 9;
    private static final int MOVEMENT_DELAY = 10;
    private static final int POWER_TOTAL = 100;
    private static final int MAX_HOURS = 7;
    private static int animatronicCamera;
    private static int POWER;
    private static int currentHour;
    private static int currentMinute;
    public static boolean playerWins; // Identification for coin reward

    public static void SixHoursGame() {
        Scanner scanner = new Scanner(System.in);
        boolean playAgain = true; // Variable to control the outer while loop

        while (playAgain) {
            initializeGame();
            System.out.println("------------------------------------------------------------------------------");
            System.out.println("                Welcome to the Six Hours in Java! (made by KHO)");
            System.out.println("Survive until 7:00 AM by monitoring the cameras and managing your power usage.");
            System.out.println("______________________________________________________________________________");
            System.out.println("Instructions:");
            System.out.println("1. DO NOT LET IT GET IN YOUR ROOM");
            System.out.println("2. CLOSE THE DOOR IF IT IS NEAR");
            System.out.println("3. USE THE LIGHTS TO KNOW ITS PRESENCE");
            System.out.println("4. CHECK THE CAMERAS TO LOCATE IT");
            System.out.println("5. USING CAMERAS,DOOR AND LIGHTS USES YOUR POWER");
            System.out.println("6. USE YOUR POWER WISELY");

            while (currentHour <= MAX_HOURS) {
                printSeparator();
                System.out.println("Current Time: " + currentHour + ":" + String.format("%02d", currentMinute) + " AM"); // formats the time into hour and minute (0:00)
                System.out.println("Power remaining: " + POWER + "%");
                printSeparator();

                if (currentHour == MAX_HOURS && currentMinute >= 0) {
                    printSeparator();
                    System.out.println("            Congratulations! You survived until 7:00 AM. You Win!");
                    printSeparator();
                    playerWins = true; // Player wins
                    break;
                } else if (animatronicCamera == PLAYER_ROOM_CAMERA) {
                    printSeparator();
                    System.out.println("               The animatronic got in your room. Game Over!");
                    printSeparator();
                    playerWins = false; // Player loses
                    break;
                } else if (POWER == 0) {
                    printSeparator();
                    System.out.println("   You ran out of power and the animatronic gets in your room. Game Over!");
                    printSeparator();
                    playerWins = false; // Player loses
                    break;
                }

                System.out.println("Player actions:");
                System.out.println("\t[1] Check cameras");
                System.out.println("\t[2] Close the door");
                System.out.println("\t[3] Turn on lights");
                System.out.println("\t[4] Skip time");
                printSeparator();
                System.out.print("Action: ");

                    try {
                        int action = scanner.nextInt();
                        scanner.nextLine();

                        switch (action) {
                            case 1: // Identifies the location of animatronic
                                timeUpdate(); // updates time
                                moveAnimatronic(); // make animatronic move (The moment pattern is randomized it can either advance in 1 index by 50% or 2 index by 50%, but can only move 1 index if animatronic is on camera 1, which in its next move will lead to game over
                                checkCameras(); // prints status of every camera (consume power)
                                break;
                            case 2: // Closes door, if animatronic is present on camera 1, it will go back to starting point (camera 9) otherwise it will stay on current camera
                                timeUpdate(); // updates time
                                closeDoor(); // door closes (consume power)
                                break;
                            case 3: // Identifies presence of animatronic in camera 1 without triggering moveAnimatronic(); that will lead to game over
                                turnOnLights(); // turn the lights on (consumes power)
                                break;
                            case 4: // A way for player to save power by skipping a time, but also make the animatronic move
                                timeUpdate(); // updates time
                                animatronicMovementBehavior(); // make animatronic move towards the player chance to instantly reach camera 1
                                break;
                            default: // simple try-catch
                                printSeparator();
                                System.out.println("\tInvalid action!");
                                break;
                        }
                    } catch (Exception e) {
                        printSeparator();
                        System.out.println("\tInvalid input!");
                        scanner.nextLine();
                    }
                }

                //Stops the game
                playAgain = false;
            }
        promptLoading();
        printSeparator();
        System.out.println("\t\t\t\t\t\tThank you for playing!");
        printSeparator();
        promptLoading();
        printSeparator();
        System.out.println("\t\t\t\t\t\tReturning to Library...");
        printSeparator();
        promptLoading();
        printNext();
        MainSystem.Library();
    }
    private static void initializeGame() {
        animatronicCamera = STARTING_CAMERA;
        POWER = POWER_TOTAL;
        currentHour = 1;
        currentMinute = 0;
    }
    private static void timeUpdate() {
        currentMinute += MOVEMENT_DELAY;
        if (currentMinute >= 60) {
            currentHour++;
            currentMinute = 0;
            // format to simulate the time
        }
    }
    private static void checkCameras() {
        printSeparator();
        System.out.println("\tChecking cameras...");

        for (int camera = 1; camera <= CAMERA_COUNT; camera++) {
            String status = (camera == animatronicCamera) ? "Animatronic" : "Clear";
            System.out.println("Camera " + camera + ": " + status);
        }
        if (POWER == 100) {
            POWER -= 4; // reduce power by 4, if power is still full
        } else {
            POWER -= 3; // reduce power by 3
        }
    }
    private static void closeDoor() {
        if (animatronicCamera == 1) {
            if (Math.random() < 0.033) {
                animatronicBehavior(); // Unpredictable movements
            } else {
                animatronicCamera = STARTING_CAMERA;
            }
        }
        printSeparator();
        System.out.println("\t\t\tThe door is closed.");
        if (POWER == 100) {
            POWER -= 4; // reduce power by 4, if power is still full
        } else {
            POWER -= 3; // reduce power by 3
        }
    }
    private static void turnOnLights() {
        printSeparator();
        if (animatronicCamera == 1) {
            System.out.println("\t\t\tLights turned on. Animatronic presence detected.");
            animatronicBehavior(); // Unpredictable movements
        } else {
            System.out.println("\t\t\tLights turned on. No animatronic presence detected.");
        }
        if (POWER == 100) {
            POWER -= 4; // reduce power by 4, if power is still full
        } else {
            POWER -= 3; // reduce power by 3
        }
    }
    private static void moveAnimatronic() {
        if (currentMinute % MOVEMENT_DELAY == 0) {
            if (animatronicCamera == 9) {
                animatronicCamera = 8;
            } else if (animatronicCamera == 8) {
                if (Math.random() < 0.5) {
                    animatronicCamera = 6;
                } else {
                    animatronicCamera = 5;
                }
            } else if (animatronicCamera == 7) {
                if (Math.random() < 0.5) {
                    animatronicCamera = 5;
                } else {
                    animatronicCamera = 4;
                }
            } else if (animatronicCamera == 6) {
                if (Math.random() < 0.5) {
                    animatronicCamera = 4;
                } else {
                    animatronicCamera = 3;
                }
            } else if (animatronicCamera == 5) {
                if (Math.random() < 0.5) {
                    animatronicCamera = 3;
                } else {
                    animatronicCamera = 2;
                }
            } else if (animatronicCamera == 4) {
                if (Math.random() < 0.5) {
                    animatronicCamera = 2;
                } else {
                    animatronicCamera = 1;
                }
            } else if (animatronicCamera == 3) {
                if (Math.random() < 0.5) {
                    animatronicCamera = 1;
                } else {
                    animatronicCamera = 2;
                }
            } else if (animatronicCamera == 2) {
                if (Math.random() < 0.90) {
                    animatronicCamera = 1;
                }
            } else if (animatronicCamera == 1) {
                animatronicCamera = PLAYER_ROOM_CAMERA;
            }
        }
    }
    public static void animatronicBehavior() {
        if (animatronicCamera == 1) {                                          // Happens when animatronic is in camera 1
            if (Math.random() < 0.05) { animatronicCamera = STARTING_CAMERA;   // 5% chance to move back to camera 9
                }
            if (Math.random() < 0.05) { animatronicCamera = 5;                 // 5% chance to move back to camera 5
                }
            if (Math.random() < 0.05) { animatronicCamera = 3;                 // 5% chance to move back to camera 3
                }
            if (Math.random() < 0.05) { animatronicCamera = 2;                 // 5% chance to move back to camera 2
                }
            if (Math.random() < 0.01) { animatronicCamera = 1;                 // 1% chance to stay on camera 1 (haha)
            }
        }
    }
    public static void animatronicMovementBehavior() {
        if ((animatronicCamera == 7) || (animatronicCamera == 8)) {   // Happens only in camera 7 or 8
            if (Math.random() < 0.03) {
                animatronicCamera = 1;                                // 3% chance to instantly move to camera 1
            } else {
                moveAnimatronic(); // Proceeds normal movement pattern
            }
        } else {
            moveAnimatronic();     // Proceeds normal movement pattern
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
