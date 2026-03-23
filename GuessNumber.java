public class GuessNumber {
    private static void showInstructions() {
        System.out.println("Welcome to Guess the Number!");
        System.out.println("I am thinking of a number between 1 and 100.");
        System.out.println("Enter your guess and I will tell you if it is higher or lower.");
        System.out.println("Keep guessing until you find the correct number.");
    }

    public static void main(String[] args) {
        showInstructions();
    }
}
