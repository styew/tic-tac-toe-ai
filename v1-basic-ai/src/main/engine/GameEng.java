package engine;
import player.Robot;

/**Class responsible for simulating two game moves, including the robot's configurations and intelligence type.*/
public class GameEng{
    //Basic game settings and information
    private GameConfig game_config;
    //The robot's type of intelligence
    private Robot robot;
    //variable to determine winner or draw
    private int winner;

    /**Method to define robot configuration types and intelligence for the game
     * @param game_config the type of basic game information
     * @param robot the type of robot intelligence*/
    public GameEng(GameConfig game_config, Robot robot) {
        this.game_config = game_config;
        this.robot = robot;
    }

    /**Method that simulates the scenario of an entire play. player-> check for a draw or if the player won ->

     * robot's play -> check for a winner, draw, or if the game continues.

     * @param x position on the horizontal axis of the played board
     * @param y position on the vertical axis of the played board
     * @param symbol between X or O of the players
     * @return 1 if player won, 12 if the game ended in a draw, 2 if the robot won, 0 if the game continues or -1 for invalid move*/
    public int start(int x, int y, char symbol) {
        if (!game_config.choose_movement(x, y, symbol)) {
            return -1;
        }
        winner = game_config.check_winner();
        if (winner == 1) {
            return 1;
        } else if (winner == 12) {
            return 12;
        }
        int[] posRobot = robot.robot_choose(game_config.getMap());
        game_config.choose_movement(posRobot[0], posRobot[1], 'O');
        winner = game_config.check_winner();
        return winner;
    }
}
