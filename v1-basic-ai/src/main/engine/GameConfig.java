package engine;

/**This class contains the 3x3 game map, the round counter, and functions to check for winners,
 * losers, and draws, as well as reset the game and make the game map available to other classes.
 */
public class GameConfig {
    /**counter for each move, both by the player and the robot.*/
    private int round = 0;
    /**map 3x3 of the game that will be filled with X and O*/
    private char[][] map = {
            {' ', ' ', ' '},
            {' ', ' ', ' '},
            {' ', ' ', ' '}
    };

    /** Validation of player movement on the map in relation to X and Y coordinates.
     * @param x column position
     * @param y row position
     * @param symbol player symbol ('X' or 'O')*/
    public boolean choose_movement(int x, int y, char symbol) {
        if (x >= 0 && x < map.length && y >= 0 && y < map[0].length && map[y][x] == ' ') {
            map[y][x] = symbol;
            round++;
            return true;
        }
        return false;
    }

    /** Checks if there is a winner for both the robot and the player.
     * Checks if the board is full by round = 9
     * @return Player won returns 1 or
     * Robot won returns 2 or
     * Game continues returns 0 or
     * Board full (rounds=9) returns 12 for a draw */
    public int check_winner() {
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
        if (round == 9) {
            return 12;
        }
        return 0;

    }
    /** Resets the board and resets the counter (round).*/
    public void reset_game() {
        round = 0;
        for (int i = 0; i < map.length; i++) {
            for (int j = 0; j < map[i].length; j++) {
                map[i][j] = ' ';
            }
        }
    }

    /**Return the board*/
    public char[][] getMap() {
        return map;
    }
}
