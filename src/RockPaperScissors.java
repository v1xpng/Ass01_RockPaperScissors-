import java.util.Scanner;

public class RockPaperScissors {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        String playA = "";
        String playB = "";
        String playAgain = "";

        do {
            boolean validA = false;
            do {
                System.out.print("Enter Player A move [R,P,S]: ");
                playA = in.nextLine();

                if (playA.equalsIgnoreCase("R") ||
                        playA.equalsIgnoreCase("P") ||
                        playA.equalsIgnoreCase("S")) {
                    validA = true;
                } else {
                    System.out.println("Invalid input: " + playA);
                    System.out.println("Please enter R, P, or S.\n");
                }
            } while (!validA);

            boolean validB = false;
            do {
                System.out.print("Enter Player B move [R,P,S]: ");
                playB = in.nextLine();

                if (playB.equalsIgnoreCase("R") ||
                        playB.equalsIgnoreCase("P") ||
                        playB.equalsIgnoreCase("S")) {
                    validB = true;
                } else {
                    System.out.println("Invalid input: " + playB);
                    System.out.println("Please enter R, P, or S.\n");
                }
            } while (!validB);

            System.out.println();


            if (playA.equalsIgnoreCase("R")) {
                if (playB.equalsIgnoreCase("R")) {
                    System.out.println("It's a tie R x R!");
                } else if (playB.equalsIgnoreCase("P")) {
                    System.out.println("Paper covers Rock, Player B wins!");
                } else {
                    System.out.println("Rock breaks Scissors, Player A wins!");
                }
            } else if (playA.equalsIgnoreCase("P")) {
                if (playB.equalsIgnoreCase("R")) {
                    System.out.println("Paper covers Rock, Player A wins!");
                } else if (playB.equalsIgnoreCase("P")) {
                    System.out.println("It's a tie P x P!");
                } else {
                    System.out.println("Scissors cuts Paper, Player B wins!");
                }
            } else if (playA.equalsIgnoreCase("S")) {
                if (playB.equalsIgnoreCase("R")) {
                    System.out.println("Rock breaks Scissors, Player B wins!");
                } else if (playB.equalsIgnoreCase("P")) {
                    System.out.println("Scissors cuts Paper, Player A wins!");
                } else {
                    System.out.println("It's a tie, S x S!");
                }
            }

            System.out.println();


            boolean validPlayAgain = false;
            do {
                System.out.print("Would you like to play again? (Y/N): ");
                playAgain = in.nextLine();

                if (playAgain.equalsIgnoreCase("Y") || playAgain.equalsIgnoreCase("N")) {
                    validPlayAgain = true;
                } else {
                    System.out.println("Invalid input: " + playAgain);
                    System.out.println("Please enter Y or N.\n");
                }
            } while (!validPlayAgain);

            System.out.println();

        } while (playAgain.equalsIgnoreCase("Y"));
    }
}