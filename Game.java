import java.util.Random;
import java.util.Scanner;

public class Game {

    public static void main(String[] args) {
        
        Random rand = new Random();

        System.out.println(" Welcome to the Game :");
        System.out.println("Rock, Paper and Scissors!");

        System.out.println("\nThe rules of game are :");
        System.out.println(" Rock beats Scissors");
        System.out.println(" Scissors beats Paper");
        System.out.println(" Paper beats Rock");
        System.out.println(" If both of players choose same choice then it is a tie and game will continue until one player wins:\n");

        String[] choices = {"rock", "paper", "scissors"};
        Scanner sc = new Scanner(System.in);

        while (true) {
            
            System.out.print("Enter your choice among rock,paper or scissors: ");
            String player = sc.nextLine().toLowerCase();

            
            if (!player.equals("rock") && !player.equals("paper") && !player.equals("scissors")) {
                System.out.println(" Wrong choice! Please enter rock, paper or scissors.\n");
                continue;
            }

            
            String computer = choices[rand.nextInt(3)];
            System.out.println("Computer chose: " + computer);

            
            if (player.equals(computer)) {
                System.out.println(" Tie game! Rematch...\n");
                continue; 
            } 
            else if ((player.equals("rock") && computer.equals("scissors")) ||
                     (player.equals("scissors") && computer.equals("paper")) ||
                     (player.equals("paper") && computer.equals("rock"))) {
                System.out.println(" You win!");
            } else {
                System.out.println(" You lose! Computer wins.");
            }
            break; 
        }

        
    }
}
