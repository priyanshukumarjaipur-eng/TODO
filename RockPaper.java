package Project_rock_paper;
import java.util.Random;
import java.util.Scanner;

public class RockPaper {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        Random rand = new Random();

        // 0 = Rock, 1 = Paper, 2 = Scissors
        System.out.println("Enter your choice: 0=Rock, 1=Paper, 2=Scissors");
        int userChoice = s.nextInt();

        int computerChoice = rand.nextInt(3); // random number between 0–2

        // Show choices
        System.out.println("You chose: " + choiceName(userChoice));
        System.out.println("Computer chose: " + choiceName(computerChoice));
       
        // Decide winner
        if (userChoice == computerChoice) {
            System.out.println("It's a tie!");
        } else if ((userChoice == 0 && computerChoice == 2) ||
                   (userChoice == 1 && computerChoice == 0) ||
                   (userChoice == 2 && computerChoice == 1)) {
            System.out.println("You win!");
        } else {
            System.out.println("Computer wins!");
        }
           s.close();
   

       
    }

    // Helper method to convert number to string
    public static String choiceName(int choice) {
        switch (choice) {
            case 0: return "Rock";
            case 1: return "Paper";
            case 2: return "Scissors";
            default: return "Invalid";
        }
    }
}