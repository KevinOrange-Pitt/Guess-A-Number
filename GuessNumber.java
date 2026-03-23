public class GuessNumber {
    private static void showInstructions() {
        System.out.println("Welcome to Guess the Number!");
        System.out.println("I am thinking of a number between 1 and 100.");
        System.out.println("Enter your guess and I will tell you if it is higher or lower.");
        System.out.println("Keep guessing until you find the correct number.");
    }

    private static void playGame() {
        int numberToGuess = (int) (Math.random() * 100) + 1;
        int userGuess = 0;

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
