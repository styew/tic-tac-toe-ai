package player;

/**class responsible for the intelligence behind the robot's movement choices*/
public class Robot {
    //position of the robot's selection on the X-axis
    private int cursor_x;
    //position of the robot's selection on the Y-axis
    private int cursor_y;

    /**Method in which the robot chooses the position for the next move
     * @param map is the matrix of the game map
     * @return returns an array with the robot's chosen position*/
    public int[] robot_choose(char[][] map) {
        while (true) {
            cursor_x = (int) (Math.random() * map.length);
            cursor_y = (int) (Math.random() * map[0].length);
            if (map[cursor_y][cursor_x] == ' ') {
                return new int[]{cursor_x, cursor_y};
            }

        }
    }

}
