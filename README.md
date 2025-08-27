# Snakes & Ladders (Java Console Game)
- A classic Snakes & Ladders game implemented in Java with a console interface.

## Requirements
- Java 24
- Maven 3.6+ (optional - can also run with plain Java)

## Setup & Run

### Option 1: Using Maven (Recommended)
1. Clone repository:
   ```bash
   git clone https://github.com/yourusername/snake-ladder.git
   cd snake-ladder
   ```

2. Compile and run the game:
   ```bash
   mvn clean compile exec:java
   ```

   Or step by step:
   ```bash
   mvn clean compile
   mvn exec:java
   ```

3. Run unit tests:
   ```bash
   mvn test
   ```

### Option 2: Using Plain Java
1. Compile the project:
   ```bash
   javac -d target/classes src/main/java/org/example/*.java
   ```

2. Run the game:
   ```bash
   java -cp target/classes org.example.Main
   ```

## Gameplay

- Enter dice rolls (1–6) when prompted
- Type `exit` to quit the game (case-insensitive)
- The game ends when you reach exactly position 100
- If your roll overshoots 100, you stay at your current position
- Ladders take you up, snakes slide you down

### Ladders (Climb Up!)
- Position 7 → 33
- Position 37 → 85
- Position 51 → 72
- Position 63 → 99

### Snakes (Slide Down!)
- Position 36 → 19
- Position 65 → 35
- Position 87 → 32
- Position 97 → 21

## Example Gameplay
```
Welcome to Snakes & Ladders!

    Enter dice rolls (1–6). Type 'exit' to quit.
    Enter dice roll: 4
    New position: 4
    Current position: 4, Dice outcome: 3
    New position: 33   <-- ladder from 7 to 33
    Current position: 33, Dice outcome: 4
    New position: 85   <-- ladder from 37 to 85
    Current position: 85, Dice outcome: 2
    New position: 32   <-- snake from 87 to 32
...
```

## Maven Commands

**Available commands:**
- **Compile**: `mvn clean compile`
- **Run**: `mvn exec:java` (after compiling)
- **Compile & Run**: `mvn clean compile exec:java`
- **Test**: `mvn test`
- **Package**: `mvn clean package`
- **Install**: `mvn clean install` (compiles, tests, and installs to local repo)

**Important**: Always compile before running other goals. Use `mvn clean compile` first, then other commands.

## Testing

The project includes comprehensive unit tests covering:

### GameTest.java
- Player movement and position tracking
- Ladder climbing functionality
- Snake sliding mechanics
- Winning conditions
- Overshoot prevention
- Dice roll validation

### BoardTest.java
- Ladder positions and destinations
- Snake positions and destinations
- Normal position handling
- Board initialization
- Edge cases and boundary conditions
