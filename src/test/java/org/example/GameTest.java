package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for Game functionality including player movement,
 * ladder climbing, snake sliding, overshooting, and winning conditions.
 */
class GameTest {
    private Game game;

    /**
     * Set up a new game instance before each test.
     */
    @BeforeEach
    void setUp() {
        game = new Game();
    }

    /**
     * Test basic player movement without any ladders or snakes.
     * Player starts at position 0 and moves by dice roll value.
     */
    @Test
    @DisplayName("Test simple move from starting position")
    void testSimpleMove() {
        // Player starts at 0, rolls 3, should be at position 3
        assertEquals("New position: 3", game.move(3));
    }

    /**
     * Test ladder functionality - when player lands on ladder start position,
     * they should be moved to the ladder end position.
     * Board has ladder at position 7 → 33.
     */
    @Test
    @DisplayName("Test ladder climb from position 7 to 33")
    void testLadder() {
        game.move(6); // Move from 0 to 6
        // Next move: 6 + 1 = 7, which has a ladder leading to 33
        assertEquals("New position: 33", game.move(1));
    }

    /**
     * Test snake functionality - when player lands on snake head position,
     * they should slide down to the snake tail position.
     * Board has snake at position 36 → 19.
     */
    @Test
    @DisplayName("Test snake slide from position 36 to 19")
    void testSnake() {
        // Strategic moves to reach position 35, then land on snake at 36
        game.move(6); // 0 → 6
        game.move(6); // 6 → 12
        game.move(6); // 12 → 18
        game.move(6); // 18 → 24
        game.move(6); // 24 → 30
        game.move(5); // 30 → 35

        // Next move: 35 + 1 = 36, which has a snake leading down to 19
        assertEquals("New position: 19", game.move(1));
    }

    /**
     * Test overshooting validation - when player's move would exceed position 100,
     * the move should be invalid and player stays at current position.
     * Game rule: Player must land exactly on 100 to win.
     */
    @Test
    @DisplayName("Test overshoot prevention when move exceeds position 100")
    void testOvershoot() {
        // Step 1: Navigate to position 95 using strategic moves
        // Path involves encountering both snakes and ladders
        game.move(6);  // 0 → 6
        game.move(6);  // 6 → 12
        game.move(6);  // 12 → 18
        game.move(6);  // 18 → 24
        game.move(6);  // 24 → 30
        game.move(6);  // 30 → 36 (snake: 36 → 19)
        game.move(6);  // 19 → 25
        game.move(6);  // 25 → 31
        game.move(6);  // 31 → 37 (ladder: 37 → 85)
        game.move(5);  // 85 → 90
        game.move(5);  // 90 → 95

        // Step 2: Move closer to winning position
        game.move(3); // 95 → 98

        // Step 3: Attempt to overshoot (98 + 5 = 103 > 100)
        // Should be invalid and player stays at 98
        assertEquals("Invalid move, stay at 98", game.move(5));
    }

    /**
     * Test winning condition - when player lands exactly on position 100,
     * they should win the game and receive a victory message.
     * This test uses an optimal path with strategic ladder usage.
     */
    @Test
    @DisplayName("Test winning the game by landing exactly on position 100")
    void testWin() {
        // Step 1: Navigate to position 99 using optimal path with ladders
        // This path efficiently uses two ladders: 7→33 and 37→85
        game.move(6);  // 0 → 6
        game.move(1);  // 6 → 7 (ladder: 7 → 33)
        game.move(4);  // 33 → 37 (ladder: 37 → 85)
        game.move(6);  // 85 → 91
        game.move(5);  // 91 → 96
        game.move(3);  // 96 → 99

        // Step 2: Final winning move (99 + 1 = 100)
        // Player lands exactly on 100 and wins the game
        assertEquals(Game.WIN_MESSAGE, game.move(1));
    }

    // ========== DICE ROLL VALIDATION TESTS ==========

    /**
     * Test invalid dice roll validation - dice roll less than 1.
     * Should throw IllegalArgumentException.
     */
    @Test
    @DisplayName("Test invalid dice roll - value less than 1")
    void testInvalidDiceRollTooLow() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> game.move(0),
            "Dice roll of 0 should throw IllegalArgumentException"
        );
        assertEquals(Game.DICE_ROLL_ERROR_MESSAGE, exception.getMessage());
    }

    /**
     * Test invalid dice roll validation - dice roll greater than 6.
     * Should throw IllegalArgumentException.
     */
    @Test
    @DisplayName("Test invalid dice roll - value greater than 6")
    void testInvalidDiceRollTooHigh() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> game.move(7),
            "Dice roll of 7 should throw IllegalArgumentException"
        );
        assertEquals(Game.DICE_ROLL_ERROR_MESSAGE, exception.getMessage());
    }

    /**
     * Test invalid dice roll validation - negative dice roll.
     * Should throw IllegalArgumentException.
     */
    @Test
    @DisplayName("Test invalid dice roll - negative value")
    void testInvalidDiceRollNegative() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> game.move(-1),
            "Negative dice roll should throw IllegalArgumentException"
        );
        assertEquals(Game.DICE_ROLL_ERROR_MESSAGE, exception.getMessage());
    }

    /**
     * Test boundary dice roll values - minimum valid value (1).
     */
    @Test
    @DisplayName("Test boundary dice roll - minimum valid value 1")
    void testValidDiceRollMinimum() {
        // Should not throw exception and should move player to position 1
        assertEquals("New position: 1", game.move(1));
    }

    /**
     * Test boundary dice roll values - maximum valid value (6).
     */
    @Test
    @DisplayName("Test boundary dice roll - maximum valid value 6")
    void testValidDiceRollMaximum() {
        // Should not throw exception and should move player to position 6
        assertEquals("New position: 6", game.move(6));
    }

    // ========== POSITION GETTER TESTS ==========

    /**
     * Test getPosition() method - initial position should be 0.
     */
    @Test
    @DisplayName("Test getPosition() returns initial position 0")
    void testGetInitialPosition() {
        assertEquals(Integer.valueOf(0), game.getPosition(), "Initial position should be 0");
    }

    /**
     * Test getPosition() method after simple move.
     */
    @Test
    @DisplayName("Test getPosition() after simple move")
    void testGetPositionAfterMove() {
        game.move(4);
        assertEquals(Integer.valueOf(4), game.getPosition(), "Position should be 4 after moving 4 from start");
    }

    /**
     * Test getPosition() method after ladder climb.
     */
    @Test
    @DisplayName("Test getPosition() after ladder climb")
    void testGetPositionAfterLadder() {
        game.move(6); // Move to 6
        game.move(1); // Move to 7, ladder takes to 33
        assertEquals(Integer.valueOf(33), game.getPosition(), "Position should be 33 after ladder climb from 7");
    }

    /**
     * Test getPosition() method after snake slide.
     */
    @Test
    @DisplayName("Test getPosition() after snake slide")
    void testGetPositionAfterSnake() {
        // Navigate to position 35
        game.move(6); // 0 → 6
        game.move(6); // 6 → 12
        game.move(6); // 12 → 18
        game.move(6); // 18 → 24
        game.move(6); // 24 → 30
        game.move(5); // 30 → 35
        game.move(1); // 35 → 36, snake takes to 19

        assertEquals(Integer.valueOf(19), game.getPosition(), "Position should be 19 after snake slide from 36");
    }

    /**
     * Test getPosition() method after invalid overshoot move.
     * Position should remain unchanged.
     */
    @Test
    @DisplayName("Test getPosition() remains unchanged after overshoot")
    void testGetPositionAfterOvershoot() {
        // Move to position 98
        game.move(6);  // 0 → 6
        game.move(1);  // 6 → 7 (ladder: 7 → 33)
        game.move(4);  // 33 → 37 (ladder: 37 → 85)
        game.move(6);  // 85 → 91
        game.move(5);  // 91 → 96
        game.move(2);  // 96 → 98

        // Verify position before overshoot attempt
        assertEquals(Integer.valueOf(98), game.getPosition(), "Position should be 98 before overshoot attempt");

        // Attempt overshoot
        game.move(6); // Would be 104, should stay at 98
        assertEquals(Integer.valueOf(98), game.getPosition(), "Position should remain 98 after overshoot attempt");
    }

    // ========== COMPREHENSIVE EDGE CASE TESTS ==========

    /**
     * Test all valid dice roll values (1-6) work correctly.
     */
    @Test
    @DisplayName("Test all valid dice roll values 1-6")
    void testAllValidDiceRolls() {
        Game testGame = new Game();

        // Test each valid dice roll value
        for (Integer diceRoll = 1; diceRoll <= 6; diceRoll++) {
            Game freshGame = new Game();
            String result = freshGame.move(diceRoll);
            assertEquals(Game.NEW_POSITION_MESSAGE + diceRoll, result,
                "Dice roll " + diceRoll + " should move to position " + diceRoll);
            assertEquals(diceRoll, freshGame.getPosition(),
                "Position should be " + diceRoll + " after rolling " + diceRoll);
        }
    }

    /**
     * Test multiple consecutive moves and position tracking.
     */
    @Test
    @DisplayName("Test multiple consecutive moves with position tracking")
    void testMultipleMovesWithPositionTracking() {
        // Move 1: 0 → 2
        game.move(2);
        assertEquals(Integer.valueOf(2), game.getPosition());

        // Move 2: 2 → 5
        game.move(3);
        assertEquals(Integer.valueOf(5), game.getPosition());

        // Move 3: 5 → 11
        game.move(6);
        assertEquals(Integer.valueOf(11), game.getPosition());

        // Move 4: 11 → 15
        game.move(4);
        assertEquals(Integer.valueOf(15), game.getPosition());
    }

    /**
     * Test setPosition method with invalid position values.
     */
    @Test
    @DisplayName("Test setPosition with invalid position values")
    void testSetPositionWithInvalidValues() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> game.setPosition(-1),
            "Setting position to -1 should throw IllegalArgumentException"
        );
        assertEquals(
            String.format(Game.POSITION_VALIDATION_ERROR_MESSAGE, 0, 100),
            exception.getMessage()
        );
    }
}
