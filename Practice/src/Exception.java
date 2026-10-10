import java.util.Scanner;
import java.util.InputMismatchException;

public class Exception{
   

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter your gender (Male/Female): ");
            String gender = sc.nextLine();

            System.out.print("Enter your age: ");
            int age = sc.nextInt();

            System.out.println("Gender: " + gender);
            System.out.println("Age: " + age);
        }

        catch (InputMismatchException e) {
            System.out.println("Input Mismatch Exception: Please enter age in numbers only.");
        }
    }
}
