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

    public static void main(String[] args) {
        showInstructions();
        int targetNumber = generateRandomNumber();
        System.out.println("Random number generated and stored.");
    }
}
