import java.util.Scanner;
import java.util.Random;

class GuessingGame {
    int secretNo;
    int attempt;

    // Constructor
    GuessingGame() {
        Random ran = new Random();
        secretNo = ran.nextInt(100) + 1; // Generates a number between 1 and 100
        attempt = 0;
    }

    void startGame() {
        int guess;
        Scanner sc = new Scanner(System.in);

        System.out.println("==================");
        System.out.println("    Game Start    ");
        System.out.println("==================");
        System.out.println("Guess a number between 1 and 100:");

        do {
            System.out.print("Enter your guess: ");
            guess = sc.nextInt();
            attempt++;

            if (guess > secretNo) {
                System.out.println("TOO HIGH");
            } else if (guess < secretNo) {
                System.out.println("TOO LOW");
            } else {
                System.out.println("Congratulations! You guessed it in " + attempt + " attempts.");
            }
        } while (guess != secretNo);

        sc.close();
    }

    public static void main(String[] args) {
        GuessingGame game = new GuessingGame();
        game.startGame();
    }
}
