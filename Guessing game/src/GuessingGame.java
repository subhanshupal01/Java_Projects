import java.util.Random;
import java.util.Scanner;

public static class GuessingGame {

    static void numberGuessingGame() {
        Scanner sc = new Scanner(System.in);

//        creating random number
        Random random = new Random();
        int randomNumber = random.nextInt(100) + 1;

//        intro of game
        System.out.println("This is number guessing game ");
        System.out.println("enter your guess between 1 to 100");

        int i = 0;
        while (true) {
//            enter guess number
            System.out.print("Enter your guess: ");
            int guess = sc.nextInt();
            i++;

//        comparing guess

            if (guess == randomNumber) {
                System.out.println("congratulations!!  you guessed right in " + i + " turn");
                break;
            } else if (guess < randomNumber) {
                System.out.println("Guess little low!!");
            } else {
                System.out.println("Guess little high!!");
            }
        }
    }
}

public static void main(String[] args) {
    GuessingGame.numberGuessingGame();
}