import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ATM atm = new ATM(250, 4005);

        System.out.println("===== WELCOME TO ATM =====");
        System.out.print("Enter your PIN: ");

        try {
            int enteredPin = sc.nextInt();

            atm.verifyPIn(enteredPin);


            while (true) {
                System.out.println("\n===== ATM MENU =====");
                System.out.println("1. Check Balance");
                System.out.println("2. Deposit Money");
                System.out.println("3. Withdraw Money");
                System.out.println("4. Change PIN");
                System.out.println("5. Exit");

                System.out.println("Enter your choice: ");


                try {
                    int choice = sc.nextInt();

                    switch (choice) {

                        case 1:
                            atm.checkBalance();
                            break;

                        case 2:
                            System.out.println("Enter amount to deposit: ");
                            int depositAmount = sc.nextInt();
                            atm.depositMoney(depositAmount);
                            break;

                        case 3:
                            System.out.println("Enter amount to withdraw: ");
                            int withdrawAmount = sc.nextInt();
                            atm.withdrawMoney(withdrawAmount);
                            break;

                        case 4:
                            System.out.println("Enter old PIN: ");
                            int oldPin = sc.nextInt();

                            System.out.println("Enter new PIN: ");
                            int newPin = sc.nextInt();

                            atm.changePin(oldPin, newPin);
                            break;

                        case 5:
                            System.out.println("Thank you for using ATM");
                            sc.close();
                            return;

                        default:
                            System.out.println("Invalid choice");
                    }

                } catch (InvalidPinException |
                         InsufficientBalanceException |
                         IllegalArgumentException e) {
                    System.out.println("error " + e.getMessage());
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input! please enter a number ");
                    sc.next();
                } catch (Exception e) {
                    System.out.println("unexpected error " + e.getMessage());
                }
            }
        } catch (InvalidPinException e) {
            System.out.println("Error " + e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("Invalid input! please enter a number ");
        } catch (IllegalArgumentException e){
            System.out.println("Error " + e.getMessage());
        }
        sc.close();
    }
}