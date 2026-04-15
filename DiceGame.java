import java.util.*;

public class DiceGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        String choice = "y";

        System.out.println("🎮 Dice Rolling Game");

        while (choice.equalsIgnoreCase("y")) {
            System.out.println("Press ENTER to roll the dice...");
            sc.nextLine();

            int dice = rand.nextInt(6) + 1; // 1 to 6

            System.out.println("🎲 You rolled: " + dice);

            System.out.print("Roll again? (y/n): ");
            choice = sc.nextLine();
        }

        System.out.println("Thanks for playing!");
    }
}