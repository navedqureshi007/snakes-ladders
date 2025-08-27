package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Game game = new Game();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to Snakes & Ladders!");
        System.out.println("Enter dice rolls (1-6)./Type 'exit' to quit.");

        while (true) {
            System.out.print("Current position: "+game.getPosition()+", Dice outcome: ");
            String input = scanner.next();
            System.out.println();

            if (input.equalsIgnoreCase("exit")) {
                System.out.println("Game exited.");
                break;
            }

            try {
                Integer dice = Integer.parseInt(input);
                String result = game.move(dice);
                System.out.println(result);
                if (result.equals(Game.WIN_MESSAGE)) {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid number (1–6).");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        scanner.close();
    }
}
