import java.util.Scanner;

public class RockPaperScissors {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean playAgain = true;

        while (playAgain) {
            String moveA = getValidMove(scanner, "Player A");
            String moveB = getValidMove(scanner, "Player B");

            displayResult(moveA, moveB);

            playAgain = askPlayAgain(scanner);
        }

        System.out.println("Thanks for playing!");
        scanner.close();
    }

    private static String getValidMove(Scanner scanner, String player) {
        String move;
        do {
            System.out.print(player + " enter move (R/P/S): ");
            String input = scanner.nextLine().trim().toUpperCase();
            if (input.equals("R") || input.equals("P") || input.equals("S")) {
                move = input;
                break;
            }
            System.out.println("Invalid move. Enter R, P, or S.");
        } while (true);
        return move;
    }

    private static String getFullName(String letter) {
        switch (letter) {
            case "R": return "Rock";
            case "P": return "Paper";
            case "S": return "Scissors";
            default: return "";
        }
    }

    private static void displayResult(String moveA, String moveB) {
        String nameA = getFullName(moveA);
        String nameB = getFullName(moveB);
        System.out.println(nameA + " vs " + nameB);

        if (moveA.equals(moveB)) {
            System.out.println("It's a Tie!");
            return;
        }

        boolean aWins = (moveA.equals("R") && moveB.equals("S")) ||
                        (moveA.equals("P") && moveB.equals("R")) ||
                        (moveA.equals("S") && moveB.equals("P"));

        if (aWins) {
            System.out.println("Player A wins!");
        } else {
            System.out.println("Player B wins!");
        }
    }

    private static boolean askPlayAgain(Scanner scanner) {
        String response;
        do {
            System.out.print("Play again? (Y/N): ");
            response = scanner.nextLine().trim().toUpperCase();
            if (response.equals("Y")) return true;
            if (response.equals("N")) return false;
            System.out.println("Enter Y or N.");
        } while (true);
    }
}
