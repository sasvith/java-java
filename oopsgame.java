import java.util.Random;
import java.util.Scanner;

public class EasyBoardGameOOP {

    // =========================
    //        Player Class
    // =========================
    class Player {
        private String name;
        private int position;

        public Player(String name) {
            this.name = name;
            this.position = 0;
        }

        public String getName() {
            return name;
        }

        public int getPosition() {
            return position;
        }

        public void move(int steps) {
            position += steps;
        }

        public void moveBack(int steps) {
            position -= steps;
        }

        public boolean hasWon(int goal) {
            return position == goal;
        }

        public boolean passedGoal(int goal) {
            return position > goal;
        }
    }

    // =========================
    //       Dice Class
    // =========================
    class Dice {
        private Random rand = new Random();

        public int roll() {
            return rand.nextInt(6) + 1;
        }
    }

    // =========================
    //       Game Logic
    // =========================
    private final int GOAL = 20;
    private Player player;
    private Player computer;
    private Dice dice;

    public EasyBoardGameOOP() {
        player = new Player("You");
        computer = new Player("Computer");
        dice = new Dice();
    }

    public void startGame() {
        Scanner input = new Scanner(System.in);

        System.out.println("=== SIMPLE BOARD GAME (OOP - SINGLE FILE) ===");
        System.out.println("Reach exactly 20 to win!");
        System.out.println("----------------------------------------------");

        while (true) {
            // ----- Player Turn -----
            System.out.print("\nPress ENTER to roll...");
            input.nextLine();

            int roll = dice.roll();
            player.move(roll);
            System.out.println(player.getName() + " rolled " + roll +
                               " | Position: " + player.getPosition());

            // Player checks
            if (player.hasWon(GOAL)) {
                System.out.println("\n🎉 YOU WIN!");
                break;
            }
            if (player.passedGoal(GOAL)) {
                System.out.println("You passed 20! Moving back 2.");
                player.moveBack(2);
            }

            applyBonus(player);

            // ----- Computer Turn -----
            int compRoll = dice.roll();
            computer.move(compRoll);
            System.out.println(computer.getName() + " rolled " + compRoll +
                               " | Position: " + computer.getPosition());

            if (computer.hasWon(GOAL)) {
                System.out.println("\n💻 Computer Wins!");
                break;
            }
            if (computer.passedGoal(GOAL)) {
                System.out.println("Computer passed 20! Moving back 2.");
                computer.moveBack(2);
            }

            applyBonus(computer);
        }

        System.out.println("\nGame Over.");
    }

    // Bonus when divisible by 5
    private void applyBonus(Player p) {
        if (p.getPosition() % 5 == 0 && p.getPosition() != 0) {
            System.out.println(p.getName() + " gets a BONUS +1!");
            p.move(1);
        }
    }

    // =========================
    //          MAIN
    // =========================
    public static void main(String[] args) {
        EasyBoardGameOOP game = new EasyBoardGameOOP();
        game.startGame();
    }
}
