package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

class BoardTest {
    private Board board;

    @BeforeEach
    void setUp() {
        board = new Board();
    }

    // ========== LADDER VALIDATION TESTS ==========

    @Test
    @DisplayName("Test ladder at position 7 leads to position 33")
    void testLadderAt7() {
        assertEquals(Integer.valueOf(33), board.getNewPosition(7),
            "Ladder at position 7 should lead to position 33");
    }

    @Test
    @DisplayName("Test ladder at position 37 leads to position 85")
    void testLadderAt37() {
        assertEquals(Integer.valueOf(85), board.getNewPosition(37),
            "Ladder at position 37 should lead to position 85");
    }

    @Test
    @DisplayName("Test ladder at position 51 leads to position 72")
    void testLadderAt51() {
        assertEquals(Integer.valueOf(72), board.getNewPosition(51),
            "Ladder at position 51 should lead to position 72");
    }

    @Test
    @DisplayName("Test ladder at position 63 leads to position 99")
    void testLadderAt63() {
        assertEquals(Integer.valueOf(99), board.getNewPosition(63),
            "Ladder at position 63 should lead to position 99");
    }

    // ========== SNAKE VALIDATION TESTS ==========

    @Test
    @DisplayName("Test snake at position 36 leads to position 19")
    void testSnakeAt36() {
        assertEquals(Integer.valueOf(19), board.getNewPosition(36),
            "Snake at position 36 should lead to position 19");
    }

    @Test
    @DisplayName("Test snake at position 65 leads to position 35")
    void testSnakeAt65() {
        assertEquals(Integer.valueOf(35), board.getNewPosition(65),
            "Snake at position 65 should lead to position 35");
    }

    @Test
    @DisplayName("Test snake at position 87 leads to position 32")
    void testSnakeAt87() {
        assertEquals(Integer.valueOf(32), board.getNewPosition(87),
            "Snake at position 87 should lead to position 32");
    }

    @Test
    @DisplayName("Test snake at position 97 leads to position 21")
    void testSnakeAt97() {
        assertEquals(Integer.valueOf(21), board.getNewPosition(97),
            "Snake at position 97 should lead to position 21");
    }

    // ========== LADDER POSITION VALIDATION TESTS ==========

    @Test
    @DisplayName("Test ladder start positions don't overlap with snake positions")
    void testLadderStartPositionsDontOverlapWithSnakes() {
        Integer[] ladderStarts = {7, 37, 51, 63};
        Integer[] snakeStarts = {36, 65, 87, 97};

        for (Integer ladderStart : ladderStarts) {
            for (Integer snakeStart : snakeStarts) {
                assertNotEquals(ladderStart, snakeStart,
                    "Ladder start position " + ladderStart +
                    " should not overlap with snake start position " + snakeStart);
            }
        }
    }

    // ========== SNAKE POSITION VALIDATION TESTS ==========

    @Test
    @DisplayName("Test snake start positions don't overlap with ladder positions")
    void testSnakeStartPositionsDontOverlapWithLadders() {
        Integer[] snakeStarts = {36, 65, 87, 97};
        Integer[] ladderStarts = {7, 37, 51, 63};

        for (Integer snakeStart : snakeStarts) {
            for (Integer ladderStart : ladderStarts) {
                assertNotEquals(snakeStart, ladderStart,
                    "Snake start position " + snakeStart +
                    " should not overlap with ladder start position " + ladderStart);
            }
        }
    }

    // ========== EDGE CASE VALIDATION TESTS ==========

    @Test
    @DisplayName("Test no ladder or snake at position 1 (starting position)")
    void testNoLadderOrSnakeAtStartingPosition() {
        assertEquals(Integer.valueOf(1), board.getNewPosition(1),
            "Position 1 should not have any ladder or snake");
    }

    @Test
    @DisplayName("Test no ladder or snake at position 100 (winning position)")
    void testNoLadderOrSnakeAtWinningPosition() {
        assertEquals(Integer.valueOf(100), board.getNewPosition(100),
            "Position 100 should not have any ladder or snake");
    }

    @Test
    @DisplayName("Test ladder end positions don't have additional ladders or snakes")
    void testLadderEndPositionsAreNormal() {
        Integer[] ladderEnds = {33, 85, 72, 99};

        for (Integer end : ladderEnds) {
            assertEquals(end, board.getNewPosition(end),
                "Ladder end position " + end + " should not have additional ladders or snakes");
        }
    }

    @Test
    @DisplayName("Test snake end positions don't have additional ladders or snakes")
    void testSnakeEndPositionsAreNormal() {
        Integer[] snakeEnds = {19, 35, 32, 21};

        for (Integer end : snakeEnds) {
            assertEquals(end, board.getNewPosition(end),
                "Snake end position " + end + " should not have additional ladders or snakes");
        }
    }

    // ========== COMPREHENSIVE VALIDATION TESTS ==========

    @Test
    @DisplayName("Test no circular references between ladders and snakes")
    void testNoCircularReferences() {
        // Test that ladder ends don't lead to snake starts that go back to ladder starts
        // Ladder 7→33: position 33 should not be a snake start
        assertEquals(Integer.valueOf(33), board.getNewPosition(33));

        // Ladder 37→85: position 85 should not be a snake start
        assertEquals(Integer.valueOf(85), board.getNewPosition(85));

        // Ladder 51→72: position 72 should not be a snake start
        assertEquals(Integer.valueOf(72), board.getNewPosition(72));

        // Ladder 63→99: position 99 should not be a snake start
        assertEquals(Integer.valueOf(99), board.getNewPosition(99));

        // Test that snake ends don't lead to ladder starts that go back to snake starts
        // Snake 36→19: position 19 should not be a ladder start
        assertEquals(Integer.valueOf(19), board.getNewPosition(19));

        // Snake 65→35: position 35 should not be a ladder start
        assertEquals(Integer.valueOf(35), board.getNewPosition(35));

        // Snake 87→32: position 32 should not be a ladder start
        assertEquals(Integer.valueOf(32), board.getNewPosition(32));

        // Snake 97→21: position 21 should not be a ladder start
        assertEquals(Integer.valueOf(21), board.getNewPosition(21));
    }

    // ========== BOUNDARY AND EDGE CASE TESTS ==========

    /**
     * Test boundary positions at the edges of the board.
     */
    @Test
    @DisplayName("Test boundary positions 1 and 100")
    void testBoundaryPositions() {
        // Position 1 (starting area)
        assertEquals(Integer.valueOf(1), board.getNewPosition(1),
            "Position 1 should not have any special effects");

        // Position 100 (winning position)
        assertEquals(Integer.valueOf(100), board.getNewPosition(100),
            "Position 100 should not have any special effects");
    }

    /**
     * Test positions immediately adjacent to ladder and snake positions.
     */
    @Test
    @DisplayName("Test positions adjacent to ladders and snakes")
    void testAdjacentPositions() {
        // Positions adjacent to ladder starts
        assertEquals(Integer.valueOf(6), board.getNewPosition(6));   // Before ladder at 7
        assertEquals(Integer.valueOf(8), board.getNewPosition(8));   // After ladder at 7
        assertEquals(Integer.valueOf(19), board.getNewPosition(36)); // Before ladder at 37 (but this is a snake!)
        assertEquals(Integer.valueOf(38), board.getNewPosition(38)); // After ladder at 37

        // Positions adjacent to snake starts
        assertEquals(Integer.valueOf(35), board.getNewPosition(35)); // Before snake at 36
        assertEquals(Integer.valueOf(85), board.getNewPosition(37)); // After snake at 36 (but this is a ladder!)
        assertEquals(Integer.valueOf(64), board.getNewPosition(64)); // Before snake at 65
        assertEquals(Integer.valueOf(66), board.getNewPosition(66)); // After snake at 65
    }

    /**
     * Test a comprehensive range of normal positions to ensure they return unchanged.
     */
    @Test
    @DisplayName("Test comprehensive range of normal positions")
    void testComprehensiveNormalPositions() {
        // Test every 10th position that doesn't have ladders or snakes
        Integer[] normalPositions = {2, 3, 4, 5, 8, 9, 10, 11, 13, 14, 15, 16, 17,
                                20, 22, 23, 26, 27, 28, 29, 31, 34, 38, 39, 40,
                                41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 52, 53,
                                54, 55, 56, 57, 58, 59, 60, 61, 62, 64, 66, 67,
                                68, 69, 70, 71, 73, 74, 75, 76, 77, 78, 79, 80,
                                81, 82, 83, 84, 86, 88, 89, 90, 91, 92, 93, 94,
                                95, 96, 98, 100};

        for (Integer position : normalPositions) {
            assertEquals(position, board.getNewPosition(position),
                "Normal position " + position + " should return unchanged");
        }
    }

    /**
     * Test constructor creates board with correct ladder and snake counts.
     */
    @Test
    @DisplayName("Test board initialization creates correct number of special positions")
    void testBoardInitialization() {
        Board testBoard = new Board();

        // Count ladders by testing known ladder positions
        Integer ladderCount = 0;
        Integer[] possibleLadders = {7, 37, 51, 63};
        for (Integer pos : possibleLadders) {
            if (!testBoard.getNewPosition(pos).equals(pos)) {
                ladderCount++;
            }
        }
        assertEquals(Integer.valueOf(4), ladderCount, "Board should have exactly 4 ladders");

        // Count snakes by testing known snake positions
        Integer snakeCount = 0;
        Integer[] possibleSnakes = {36, 65, 87, 97};
        for (Integer pos : possibleSnakes) {
            if (!testBoard.getNewPosition(pos).equals(pos)) {
                snakeCount++;
            }
        }
        assertEquals(Integer.valueOf(4), snakeCount, "Board should have exactly 4 snakes");
    }

    /**
     * Test that multiple Board instances have identical configurations.
     */
    @Test
    @DisplayName("Test multiple board instances have identical configurations")
    void testMultipleBoardInstances() {
        Board board1 = new Board();
        Board board2 = new Board();

        // Test that both boards have identical ladder and snake behavior
        for (Integer position = 1; position <= 100; position++) {
            assertEquals(board1.getNewPosition(position), board2.getNewPosition(position),
                "Both board instances should have identical behavior at position " + position);
        }
    }

}
