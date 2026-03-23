import java.util.Random;

public class GuessNumber {
    private static final Random RANDOM = new Random();

    private static void showInstructions() {
        System.out.println("Welcome to Guess the Number!");
        System.out.println("I am thinking of a number between 0 and 100.");
        System.out.println("Enter your guess and I will tell you if it is higher or lower.");
        System.out.println("Keep guessing until you find the correct number.");
    }

    private static int generateRandomNumber() {
        return RANDOM.nextInt(101);
    }

    private static void playGame() {
        int numberToGuess = generateRandomNumber();
        int userGuess = -1;

        while (userGuess != numberToGuess) {
            System.out.print("Enter your guess: ");
            userGuess = Integer.parseInt(System.console().readLine());

            if (userGuess < numberToGuess) {
                System.out.println("Higher!");
            } else if (userGuess > numberToGuess) {
                System.out.println("Lower!");
            } else {
                System.out.println("Congratulations! You've guessed the number!");
            }
        }
    }

    public static void main(String[] args) {
        showInstructions();
        playGame();
    }
}
