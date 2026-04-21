package ui;

import engine.GameConfig;
import player.AdvancerRobot;
import player.Robot;
import engine.GameEng;
import java.util.Scanner;
/**Class that allows manual viewing and testing of the game*/
public class TicTacToe {
    Scanner input = new Scanner(System.in);

    //Method that controls the player's path on the board and prints the cursor position to the screen.
    private int[] coordinates(char[][] map) {
        int pos_x = 1;
        int pos_y = 1;
        while (true) {
            mapPrintCursor(map, pos_x, pos_y);
            String line = input.nextLine();
            if (line.length() == 1) {
                if ((line.equals("D") || line.equals("d")) && pos_x < map.length - 1) {
                    pos_x = pos_x + 1;
                } else if ((line.equals("a") || line.equals("A")) && pos_x > 0) {
                    pos_x = pos_x - 1;
                } else if ((line.equals("s") || line.equals("S")) && pos_y < map.length - 1) {
                    pos_y = pos_y + 1;
                } else if ((line.equals("W") || line.equals("w")) && pos_y > 0) {
                    pos_y = pos_y - 1;
                } else {
                    System.out.println("Invalid Input or the position is occupied");
                }
            } else if (line.isEmpty() && map[pos_y][pos_x] == ' ') {
                return new int[]{pos_x, pos_y};
            } else {
                System.out.println("Invalid Input or the position is occupied");
            }
        }
    }

    //Method that prints the board to the display
    private void mapPrint(char[][] map) {
        System.out.println("######## TIC TAC TOC ########");
        System.out.print("\n");
        for (int i = 0; i < map.length; i++) {
            System.out.print(" ");
            for (int j = 0; j < map[i].length; j++) {
                System.out.print(map[i][j]);
                if (j < map[i].length - 1) {
                    System.out.print(" | ");
                }
            }
            if (i < map.length - 1) {
                System.out.print("\n");
                System.out.println(" -----------");
            }
        }
        System.out.print("\n");
    }

    //Method that prints the cursor above the board on the display
    private void mapPrintCursor(char[][] map, int cursor_x, int cursor_y) {
        System.out.println("######## TIC TAC TOC ########");
        System.out.print("\n");
        for (int i = 0; i < map.length; i++) {
            System.out.print(" ");
            for (int j = 0; j < map[i].length; j++) {
                if (i == cursor_y && j == cursor_x) {
                    System.out.print("+");
                } else {
                    System.out.print(map[i][j]);
                }
                if (j < map[i].length - 1) {
                    System.out.print(" | ");
                }
            }
            if (i < map.length - 1) {
                System.out.print("\n");
                System.out.println(" -----------");
            }
        }
        System.out.print("\n");
    }

    private void InfoForGame(){
        System.out.println("########INFO TIC TAC TOC INFO########");
        System.out.println("The movement keys are 'W' 'S' 'A' 'D'.");
        System.out.println("Type one of the keys and press enter to move.");
        System.out.println("To choose your playing position, simply press enter.");
    }

    /**Method responsible for the game's loop logic.*/
    public void GameLoop() {
        GameConfig game_config = new GameConfig();
        //The difference in robot logic!
        Robot robot = new AdvancerRobot();
        GameEng eng = new GameEng(game_config, robot);
        Scanner input_replay = new Scanner(System.in);
        boolean game_over = false;
        while (true) {
            InfoForGame();
            while (!game_over) {
                int[] player_choose = coordinates(game_config.getMap());
                int result = eng.start(player_choose[0], player_choose[1], 'X');

                if (result == 1) {
                    mapPrint(game_config.getMap());
                    System.out.println("Player wins!");
                    game_over = true;
                }
                if (result == 2) {
                    mapPrint(game_config.getMap());
                    System.out.println("Player lost, Robot wins!");
                    game_over = true;
                }
                if (result == 12) {
                    mapPrint(game_config.getMap());
                    System.out.println("Game over! No one wins");
                    game_over = true;
                }
            }
            System.out.print("\n");
            System.out.print("Do you want play again? (Y/N): ");
            String replay = input_replay.nextLine();
            if (replay.equalsIgnoreCase("Y")) {
                game_over = false;
                game_config.reset_game();
            } else if (replay.equalsIgnoreCase("N")) {
                break;
            } else {
                System.out.println("Invalid Input");
            }
        }
    }
}