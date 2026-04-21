package player;
/**
 * Deterministic robot implementation used mainly for testing.
 * This robot always selects the first available empty position
 * on the game board.
 */
public class FakeRobot extends Robot {

    /**Method in which the robot always chooses the first available position
     * from left to right and top to bottom
     * @param map is the matrix of the game map
     * @return array of the robot's chosen position
     * @throws IllegalStateException if the board is full*/
    @Override
    public int[] robot_choose(char[][] map) {
        for (int y = 0; y < map.length; y++) {
            for (int x = 0; x < map[0].length; x++) {
                if (map[y][x] == ' ') return new int[]{x, y};
            }
        }
        throw new IllegalStateException("Full Map");
    }
}