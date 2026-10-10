import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

//        variables
        System.out.print("Enter account holder name: ");
        String accountHolderName = sc.nextLine();
        if (accountHolderName.trim().isEmpty()) {
            System.out.println("account holder name cannot be empty");
            return;
        }

        System.out.print("Enter account number: ");
        int accountNumber = sc.nextInt();
        if (accountNumber <= 0) {
            System.out.println("Account number must be grater than 0");
            return;
        }

        System.out.print("Enter initial balance: ");
        double balance = sc.nextDouble();
        if (balance < 0) {
            System.out.println("amount caanot be in negative");
            return;
        }

        System.out.print("Enter 4-digit pin:");
        int pin = sc.nextInt();
        if (pin < 1000 || pin > 9999) {
            System.out.println("Enter 4-digit pin!!");
            return;
        }

        BankAccount account = new BankAccount(accountHolderName, accountNumber, balance, pin);

//        verify pin
        int attempts = 0;
        for (int i = 0; i < 3; i++) {
            System.out.println("verify your 4-digit pin ");
            int enteredPin = sc.nextInt();
            if (!account.verifyPin(enteredPin)) {
                System.out.println("Incorrect pin!!");
                attempts++;
                if (attempts == 3) {
                    System.out.println("Too many attempts!! account locked.");
                    break;
                }
            } else {
                int choice;
                do {
                    System.out.println("\n----------------banking menu----------------");
                    System.out.println("1. Deposit money");
                    System.out.println("2. withdraw money");
                    System.out.println("3. check balance");
                    System.out.println("4. account details");
                    System.out.println("5. Transaction history");
                    System.out.println("6. Logout");

                    System.out.print("Enter your choice: ");
                    choice = sc.nextInt();

                    switch (choice) {
                        case 1:
                            System.out.print("Enter amount to deposit: ");
                            double depositAmount = sc.nextDouble();
                            account.depositMoney(depositAmount);
                            break;

                        case 2:
                            System.out.print("Enter amount to withdraw: ");
                            double withdrawAmount = sc.nextDouble();
                            account.withdrawMoney(withdrawAmount);
                            break;

                        case 3:
                            account.checkBalance();
                            break;

                        case 4:
                            account.accountDetails();
                            break;

                        case 5:
                            account.transactionHistory();
                            break;

                        case 6:
                            System.out.println("You have been logged out!!");
                            break;

                        default:
                            System.out.println("Invalid input! ");

                    }
                }
                while (choice != 6);
            }
            break;
        }
        sc.close();
    }
}
