package engine;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GameConfigTest {

    @Test
    void shouldPlaceMoveOnEmptyCell() {
        GameConfig config = new GameConfig();
        assertTrue(config.choose_movement(0, 0, 'X'));
    }

    @Test
    void shouldRejectMoveOnOccupiedCell() {
        GameConfig config = new GameConfig();
        config.choose_movement(0, 0, 'X');
        assertFalse(config.choose_movement(0, 0, 'O'));
    }

    @Test
    void shouldDetectHorizontalWin() {
        GameConfig config = new GameConfig();
        config.choose_movement(0, 0, 'X');
        config.choose_movement(1, 0, 'X');
        config.choose_movement(2, 0, 'X');
        assertEquals(1, config.check_winner());
    }

    @Test
    void shouldDetectDraw() {
        GameConfig config = new GameConfig();
        char[][] moves = {
                {'X','O','X'},
                {'X','O','O'},
                {'O','X','X'}
        };

        for (int y = 0; y < 3; y++) {
            for (int x = 0; x < 3; x++) {
                config.choose_movement(x, y, moves[y][x]);
            }
        }
        assertEquals(12, config.check_winner());
    }
}
