package player;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AdvanceRobotTest {

    @Test
    void AdvanceRobotWinsIfPossible() {
        char[][] map = {
                {'O','O',' '},
                {'X','X',' '},
                {' ',' ',' '}
        };

        Robot smart = new AdvancerRobot();
        int[] move = smart.robot_choose(map);

        assertArrayEquals(new int[]{2,0}, move);

}
    @Test
    void AdvanceRobotBlockIfPossible() {
        char[][] map = {
                {'O',' ',' '},
                {'X','X',' '},
                {' ',' ','O'}
        };

        Robot smart = new AdvancerRobot();
        int[] move = smart.robot_choose(map);

        assertArrayEquals(new int[]{2,1}, move);

    }
    @Test
    void AdvanceRobotPutCenterIfPossible() {
        char[][] map = {
                {'O','O','X'},
                {'X',' ',' '},
                {' ',' ',' '}
        };

        Robot smart = new AdvancerRobot();
        int[] move = smart.robot_choose(map);

        assertArrayEquals(new int[]{1,1}, move);

    }
    @Test
    void AdvanceRobotPutRandomIfPossible() {
        char[][] map = {
                {' ','O','X'},
                {' ','X',' '},
                {'O',' ',' '}
        };

        Robot smart = new AdvancerRobot();
        int[] move = smart.robot_choose(map);
        int x = move[0];
        int y = move[1];
        assertEquals(' ', map[y][x]);

    }
}
