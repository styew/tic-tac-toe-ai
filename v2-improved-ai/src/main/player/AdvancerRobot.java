package player;

import engine.GameConfig;
/**A more advanced robot class in its choices. Focused on how you win - how to block
 * opponent's victory - how to gain an advantage in the middle of the map - random play if none
 * of the above are possible.*/
public class AdvancerRobot extends Robot {

    /**Method responsible for returning a smarter move from the robot
     * @param map is the matrix of the game map
     * @return returns an array with the robot's chosen position*/
    @Override
    public int[] robot_choose(char[][] map) {
        return bestScore(map);
    }


    private int[] bestScore(char[][] map) {
        //possibility of the robot winning immediately
        for (int y = 0; y < map.length; y++) {
            for (int x = 0; x < map[y].length; x++) {
                if (map[y][x] == ' ' && predictMove(map,x,y, 'O')) {
                    return new int[]{x, y};
                }
            }
        }
        //possibility of the robot blocking immediately
        for (int y = 0; y < map.length; y++) {
            for (int x = 0; x < map[y].length; x++) {
                if (map[y][x] == ' ' && predictMove(map,x,y, 'X')) {
                    return new int[]{x, y};
                }
            }
        }
        //possibility of the robot playing in the center immediately
        if (map[1][1] == ' ') {
            return new int[]{1, 1};
        }
        //random position selection
        return super.robot_choose(map);
    }

    /**Method responsible for simulating if there is a win of one of the Symbols (X or O)
     * @param x position played on the horizontal axis
     * @param y position played on the vertical axis
     * @param symbol (X or O) for simulation
     * @return True or False depending on the simulation parameters of the winner*/
    private boolean predictMove(char[][]map, int x,int y,char symbol){
        map[y][x] = symbol;
        int result = check_winner(map);
        map[y][x] = ' ';

        if (symbol == 'O') {
            return result == 2; // robot wins
        } else {
            return result == 1; // play wins
        }

    }
    /** Checks if there is a winner for both the robot and the player.
     * Checks if the board is full by round = 9
     * @return Player won returns 1 or
     * Robot won returns 2 or
     * Game continues returns 0*/
    private int check_winner(char[][] map) {
        if (map[0][0] != ' ' && map[1][1] == map[0][0] && map[0][0] == map[2][2]) {
            if (map[0][0] == 'X') {
                return 1;
            } else {
                return 2;
            }
        }
        if (map[0][2] != ' ' && map[1][1] == map[0][2] && map[2][0] == map[0][2]) {
            if (map[0][2] == 'X') {
                return 1;
            } else {
                return 2;
            }
        }
        for (int i = 0; i < map.length; i++) {
            if (map[i][0] != ' ' && map[i][1] == map[i][2] && map[i][0] == map[i][1]) {
                if (map[i][0] == 'X') {
                    return 1;
                } else {
                    return 2;
                }
            }
            if (map[0][i] != ' ' && map[1][i] == map[2][i] && map[0][i] == map[1][i]) {
                if (map[0][i] == 'X') {
                    return 1;
                } else {
                    return 2;
                }
            }
        }
        return 0;

    }


}
