package org.example;

public class Game {
    // String constants for all messages
    public static final String DICE_ROLL_ERROR_MESSAGE = "Dice roll must be between 1 and 6";
    public static final String INVALID_MOVE_MESSAGE = "Invalid move, stay at ";
    public static final String WIN_MESSAGE = "Yay!! You won!!";
    public static final String NEW_POSITION_MESSAGE = "New position: ";
    public static final String POSITION_VALIDATION_ERROR_MESSAGE = "Position must be between %d and %d";

    // Game constants
    private static final Integer MIN_DICE_VALUE = 1;
    private static final Integer MAX_DICE_VALUE = 6;
    private static final Integer WINNING_POSITION = 100;
    private static final Integer STARTING_POSITION = 0;

    private final Board board;
    private Integer position;

    public Game() {
        this.board = new Board();
        setPosition(STARTING_POSITION); // start outside the board
    }

    public String move(Integer diceRoll) {
        if (diceRoll < MIN_DICE_VALUE || diceRoll > MAX_DICE_VALUE) {
            throw new IllegalArgumentException(DICE_ROLL_ERROR_MESSAGE);
        }

        Integer newPos = position + diceRoll;

        if (newPos > WINNING_POSITION) {
            return INVALID_MOVE_MESSAGE + position;
        }

        if (newPos.equals(WINNING_POSITION)) {
            return WIN_MESSAGE;
        }

        setPosition(board.getNewPosition(newPos));
        return NEW_POSITION_MESSAGE + position;
    }

    public Integer getPosition() {
        return position;
    }

    public void setPosition(Integer newPosition) {
        if (newPosition < STARTING_POSITION || newPosition > WINNING_POSITION) {
            throw new IllegalArgumentException(
                String.format(POSITION_VALIDATION_ERROR_MESSAGE, STARTING_POSITION, WINNING_POSITION)
            );
        }
        this.position = newPosition;
    }
}
