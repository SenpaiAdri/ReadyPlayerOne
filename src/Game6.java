import java.util.*;

//ERIDU
public class Game6 {

    public static boolean playerWins;

    public static void Eridu() {

        Scanner sc = new Scanner(System.in);
        boolean startGame = true;

        do {
            Random rng = new Random();
            int demon_initial_hp = 100;
            int adventurer_initial_hp = 100;
            String commence = "";
            String battle_again = "";
            String respawn = "";

            // game monologue with delay for each line

            System.out.println("\n\n   ---------------------ERIDU---------------------\n\n");
            try {
                Thread.sleep(2000);
                System.out.println("Mighty adventurer, The Kingdom of Eridu is in Peril!");
                Thread.sleep(2000);
                System.out.println("The Evil Demon King is Lurking at the Castle Gates.");
                Thread.sleep(2000);
                System.out.println("Threatening to Unleash Hell Upon the Land! \n");
                Thread.sleep(2500);
                System.out.println("Hurry! Roll Your Dice and Call the Attack!");
                Thread.sleep(2000);
                System.out.println("Use Your Luck to Cleanse The Kingdom from the Evil's Hand!");
                System.out.println("" + "\n");
                Thread.sleep(2000);


                boolean valid_commence_response = false;
                while (!valid_commence_response) {
                        System.out.print("Start battle? [Y] Yes\t[N] No ");
                        commence = sc.nextLine();
                        if (commence.equalsIgnoreCase("Y")) {
                            valid_commence_response = true;
                        }else {
                            System.out.println("Invalid response\n");
                        }
                        if (commence.equalsIgnoreCase("N")) {
                            valid_commence_response = true;
                        }
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            if (commence.equalsIgnoreCase("Y")) {
                boolean alive = true;
                int adv_attacks = 0;
                int demon_attacks = 0;
                int demon_half_hp = 0;
                int heal_counter = 0;

                System.out.println("\nThe Archpriest of Eridu: \nMighty Adventurer, take this Holy Cross.");
                System.out.println("Keep it so that it may bring you victory");

                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                System.out.println("\nBattle Begins! \n");
                try {
                    Thread.sleep(1200);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                // loops the entire battle scene
                while (alive) {

                    // -------------this contains the adventurer's randomized attack dmg, attack type, conditional power ups, and events-----------

                    // Event: adventurer receives healing
                    if (adventurer_initial_hp <= 30 && adventurer_initial_hp >= 10) {

                        heal_counter++;

                        if (heal_counter == 1) {
                            try {
                                Thread.sleep(1200);
                                System.out.print("Event incoming ");
                                Thread.sleep(1200);
                                System.out.print(". ");
                                Thread.sleep(1200);
                                System.out.print(". ");
                                Thread.sleep(1200);
                                System.out.print(". ");
                                Thread.sleep(1200);
                                System.out.println("\n\n-------------------- Event ------------------------\n");
                                Thread.sleep(2000);
                                System.out.println("(The sky brightened, as a beam of light pierced through \nthe thick dark clouds and strikes the adventurer)\n");
                                Thread.sleep(4000);
                                System.out.println("The 3 Clerics on the castle wall: RECOVERY PRISM!!!\n");
                                Thread.sleep(3000);
                                System.out.println("** The Healer Party Enters The Battle **");
                                adventurer_initial_hp += 30;
                                System.out.println("\nYou have been healed for 30 HP\n");
                                Thread.sleep(1000);
                                System.out.println("Your HP " + adventurer_initial_hp + "\n\n");
                                Thread.sleep(2000);

                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }
                        }

                        if (heal_counter == 2 || heal_counter == 3 || heal_counter == 4) {
                            try {
                                Thread.sleep(2000);
                                System.out.println("The Healer Party: RECOVERY PRISM!!!\n");
                                Thread.sleep(2000);
                                System.out.println("You have been healed for 30 HP\n");
                                adventurer_initial_hp += 30;
                                Thread.sleep(1000);
                                System.out.println("Your HP " + adventurer_initial_hp + "\n\n");
                                Thread.sleep(2000);
                            }  catch (InterruptedException e) {
                                e.printStackTrace();
                            }
                        }

                        if (heal_counter == 5) {
                            try {
                                Thread.sleep(2000);
                                System.out.println("(The Healer Party is out of Mana)");
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }
                        }
                    }

                    // this contains the mechanics for adventurer's normal attack
                    int adv_first_phase_atk = rng.nextInt(30);
                    String[] adv_norm_atk_variation = {"Stabbed", "Ignited", "Unleashed a Fast Thrust against", "Unleashed a Wind Slash against"};
                    int random_adv_atk = rng.nextInt(adv_norm_atk_variation.length);
                    boolean adv_norm_atk = true;


                    // when adventurer hp becomes 1, unleashes ultimate atk, deals 99999999 dmg and ends the game.
                    if(adventurer_initial_hp == 1) {
                        adv_norm_atk = false;
                        int q;

                        try {
                            System.out.println("\n");
                            Thread.sleep(1200);

                            for (q = 0; q < 66; q++) {
                                System.out.print("-");
                                Thread.sleep(20);
                            }

                            Thread.sleep(2000);
                            System.out.println("\n\n(The Adventurer falls to the ground...)");
                            Thread.sleep(3000);
                            System.out.println("\nThe Demon King:");
                            Thread.sleep(2500);
                            System.out.println("You stood on the wrong side, kid.");
                            Thread.sleep(2500);
                            System.out.println("\nAdventurer: You may be right...");
                            Thread.sleep(2500);
                            System.out.println("But this is the place I called home.");
                            Thread.sleep(3000);
                            System.out.println("\n\n---------------STATUS RECEIVED: HERO------------------");
                            Thread.sleep(2500);
                            System.out.println("\n(A loud thunder shudders the battlefield...)");
                            Thread.sleep(2500);
                            System.out.println("(A sword borne of lightning, falls down to the ground)");
                            Thread.sleep(2000);
                            System.out.println("\nThe Demon King: You shall perish!");
                            Thread.sleep(2000);
                            System.out.println("\nNETHERFLAME!!");
                            Thread.sleep(2000);
                            System.out.println("\n\nThe Archpriest of Eridu: SANCTUM GATE!!");
                            Thread.sleep(3000);
                            System.out.println("\n(A barrier of golden walls surrounded the Adventurer)");
                            Thread.sleep(3000);
                            System.out.println("\n(Adventurer grabs the mysterious glowing sword)");
                            Thread.sleep(3000);
                            System.out.println("\nAdventurer(Hero): ");
                            Thread.sleep(2000);
                            System.out.println("\nSwordskill: 10 strikes of Azure...");
                            Thread.sleep(5000);
                            System.out.println("\n\nAdventurer: Not today.\n\n");
                            Thread.sleep(500);

                            int ten_strikes_of_azure_atk;
                            adv_first_phase_atk = 99999999;

                            for (ten_strikes_of_azure_atk = 0; ten_strikes_of_azure_atk < 10; ten_strikes_of_azure_atk++) {

                                System.out.println("Lightning strikes the Demon King for " + adv_first_phase_atk + " damage");
                                Thread.sleep(50);
                            }

                            System.out.println();

                            int end_loading_1_hero;

                            for (end_loading_1_hero = 0; end_loading_1_hero < 3; end_loading_1_hero++) {

                                Thread.sleep(1000);
                                System.out.print(".");
                            }

                            Thread.sleep(2000);
                            System.out.println("\n\n------------------------------------------------------");
                            Thread.sleep(2000);
                            System.out.println("\nThe Evil Demon King perished, as the skies roared with thunder");
                            Thread.sleep(2000);
                            System.out.println("\nunleashed by the Hero's legendary swordskill.");
                            Thread.sleep(2000);
                            System.out.println("\n\nMoments later... The skies begin to clear up ");
                            Thread.sleep(2000);
                            System.out.println("\nas the hoards of soldier demons retreat back into the depths of the mountains.");
                            Thread.sleep(2000);
                            System.out.println("\n\nAnd the peace on the Kingdom of Eridu returned once again.");

                            int end_loading_2_hero;
                            for (end_loading_2_hero = 0; end_loading_2_hero < 5; end_loading_2_hero++) {

                                Thread.sleep(1500);
                                System.out.println(".");
                            }

                            Thread.sleep(1500);
                            System.out.println("\n(Or so the Church proclaimed...)");

                            int end_loading_3_hero;
                            for (end_loading_3_hero = 0; end_loading_3_hero < 3; end_loading_3_hero++) {

                                Thread.sleep(1000);
                                System.out.println(".");
                            }

                            Thread.sleep(1500);
                            System.out.println("\n\n---------------THE END------------------");

                            startGame = false;
                            break;


                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }

                    if (adv_norm_atk == true) {
                        System.out.println("You " + adv_norm_atk_variation[random_adv_atk] + " the Demon King for " + adv_first_phase_atk + " damage");
                    }

                    demon_initial_hp -= adv_first_phase_atk;

                    if (demon_initial_hp <= 0) {
                        demon_initial_hp = 0;
                    }
                    System.out.println("Demon King's HP " + demon_initial_hp + "\n");
                    adv_attacks++;

                    // adventurer wins
                    if (demon_initial_hp <= 0) {
                        System.out.println("\n");
                        System.out.println("Congratulations Mighty Adventurer, \nYou have Finally Saved the Land of Eridu from the Evil Demon King!");
                        playerWins = true;
                        System.out.println("You have Achieved Victory in " + adv_attacks + " Attacks.");
                        System.out.println("\nMay We Meet Again Adventurer!");
                        System.out.println();

                    }

                    // this is a delay between adventurer attack and demon attack
                    try {
                        Thread.sleep(2000);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }

                    // ------------This contains the Demon King's randomized attack dmg, attack type, conditional power ups, and events-------------

                    int demon_first_phase_atk = rng.nextInt(30);

                    // increases demon attack dmg when demon hp falls to 50 or below

                    if (demon_initial_hp <= 50) {
                        demon_first_phase_atk = rng.nextInt(25, 50);
                        demon_half_hp++;

                        if (demon_half_hp == 1) {
                            try {
                                Thread.sleep(1200);
                                System.out.print(". ");
                                Thread.sleep(1200);
                                System.out.print(". ");
                                Thread.sleep(1200);
                                System.out.print(". ");
                                Thread.sleep(1200);
                                System.out.println("\n\n-------------------- Demon King (Enraged) ------------------------\n");
                                Thread.sleep(2000);
                                System.out.println("The Demon King: \nSuch insolence... You have no idea why you are here...");
                                Thread.sleep(2000);
                                System.out.println("What I must do, doesn't concern you.\n");
                                Thread.sleep(2000);
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }
                        }
                    }

                    // this contains the mechanics for demon king's normal attack
                    String[] demon_norm_atk_variation = {"Unleashed a Magic Blast", "Slashed You", "Howled", "Unleashed Shadow Strike"};
                    int random_demon_atk = rng.nextInt(demon_norm_atk_variation.length);

                    System.out.println("The Demon King " + demon_norm_atk_variation[random_demon_atk] + " for " + demon_first_phase_atk + " damage");
                    adventurer_initial_hp -= demon_first_phase_atk;

                    if (adventurer_initial_hp <= 0) {
                        adventurer_initial_hp = 0;
                    }

                    System.out.println("Your HP " + adventurer_initial_hp + "\n");
                    demon_attacks++;

                    // demon wins
                    if (adventurer_initial_hp <= 0) {
                        System.out.println("\n ");

                        System.out.println("You Died" + "\n");
                        System.out.println("You have been defeated in " + demon_attacks + " attacks\n");
                        playerWins = false;

                        //response validity checker
                        boolean valid_respawn_response = false;
                        while(!valid_respawn_response) {
                            System.out.print("Do you wish to respawn? [Y] Yes\t[N] No ");
                            respawn = sc.nextLine();

                            if (respawn.equalsIgnoreCase("Y")) {
                                valid_respawn_response = true;
                            } else {
                                System.out.println("Invalid response\n");
                            }

                            if (respawn.equalsIgnoreCase("N")) {
                                valid_respawn_response = true;
                            }
                        }

                        //yes or no response action
                        if (respawn.equalsIgnoreCase("Y")) {
                            try {
                                System.out.println("\nGod: So be it. ");
                                Thread.sleep(1200);
                                System.out.println("(Time became static, then all changes have been reverted...)");
                            }catch (InterruptedException e) {
                                e.printStackTrace();
                            }
                            alive = false;
                        }
                        if (respawn.equalsIgnoreCase("N")) {
                            System.out.println("\n(Your adventure has ended.)");
                            System.out.println("Game Over! Returning to Library...");
                            MainSystem.Library();
                            startGame = false;
                            break;
                        }

                    }

                    // delay between demon king and adventurer attack 2
                    try {
                        Thread.sleep(2000);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }

            // if the player doesn't want to begin battle
                    if (commence.equalsIgnoreCase("N")) {
                        System.out.println();
                        System.out.println("(The adventurer decided to leave....)");
                        System.out.println("(The Kingdom was burned to ashes by the Evil Demon King)");
                        playerWins = false;
                        MainSystem.Library();
                    }

                    // reruns the game if player chooses to battle again
        } while (startGame);
    }
}
