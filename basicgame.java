import java.util.Random;
import java.util.Scanner;

public class EasyBoardGame {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random rand = new Random();

        int playerPos = 0;
        int computerPos = 0;
        final int GOAL = 20;

        System.out.println("=== SIMPLE BOARD GAME ===");
        System.out.println("Reach exactly 20 to win!");
        System.out.println("---------------------------");

        while (true) {
            System.out.print("\nPress ENTER to roll the die...");
            input.nextLine();

            // Player turn (using operators)
            int playerRoll = rand.nextInt(6) + 1; // 1-6
            playerPos += playerRoll;
            System.out.println("You rolled: " + playerRoll + " | Your position: " + playerPos);

            // Check if player wins (comparison + logical)
            if (playerPos == GOAL) {
                System.out.println("\n🎉 YOU WIN!");
                break;
            } else if (playerPos > GOAL) {
                System.out.println("You passed 20! Move back 2 spaces (using -=).");
                playerPos -= 2;  
            }

            // Computer turn
            int computerRoll = rand.nextInt(6) + 1;
            computerPos += computerRoll;
            System.out.println("Computer rolled: " + computerRoll + " | Computer position: " + computerPos);

            // Check if computer wins
            if (computerPos == GOAL) {
                System.out.println("\n💻 Computer Wins! Try again.");
                break;
            } else if (computerPos > GOAL) {
                System.out.println("Computer passed 20! Moving back 2 spaces.");
                computerPos -= 2;
            }

            // Extra rule using modulo operator
            if (playerPos % 5 == 0 && playerPos != 0) {
                System.out.println("BONUS! Your position is divisible by 5. Move +1!");
                playerPos += 1;
            }

            if (computerPos % 5 == 0 && computerPos != 0) {
                System.out.println("Computer gets a BONUS +1!");
                computerPos += 1;
            }
        }

        System.out.println("\nGame Over.");
    }
}
