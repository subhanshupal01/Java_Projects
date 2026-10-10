import java.util.ArrayList;

class BankAccount{
    private String accountHolderName = null;
    private int accountNumber;
    private double balance;
    private int pin;
    //        transaction history
    private final ArrayList<String> transaction = new ArrayList<>();

    BankAccount(String accountHolderName, int accountNumber, double balance, int pin){
        this.accountHolderName = accountHolderName;
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.pin = pin;
    }

//   Deposit method
    void depositMoney(Double amount){
        if (amount > 0){
            balance = balance + amount;
            System.out.println("-----------------------------------");
            System.out.println("Amount deposited successfully! your new balance is " + balance);
            transaction.add("deposited: " + amount);
            System.out.println("-----------------------------------");
        }
        else{
            System.out.println("Invalid amount!! try again ");
        }
    }

//    Withdraw method
    void withdrawMoney(double amount){
        if (amount > 0){
            if (amount  <= balance){
                balance = balance - amount;
                System.out.println("-----------------------------------");
                System.out.println("Amount withdrawn succesfully.");
                System.out.println("Your available balance is " + balance);
                System.out.println("-----------------------------------");

                transaction.add("withdrawn: " + amount);
            }
            else {
                System.out.println("Insufficient Balance! ");
            }
        }
        else{
            System.out.println("Invalid input! ");
        }
    }

//    check balance method
    void checkBalance(){
        System.out.println("Your balance is "+ balance);
    }

//    account details method
    void accountDetails(){
        System.out.println("Account holder name = " + getAccountHolderName());
        System.out.println("Account number = " + getAccountNumber());
        System.out.println("Available amount = " + getBalance());
    }

//    transaction history
    void transactionHistory(){
        System.out.println("----------Transaction history----------");
        for (String transaction : transaction){
            System.out.println(transaction);
        }
    }

//    get balance
    public double getBalance() {
        return balance;
    }

//    get account holder name
    public String getAccountHolderName(){
        return accountHolderName;
    }

//    get account nunber
    public int getAccountNumber(){
        return accountNumber;
    }

//    verify pin
    boolean verifyPin(int enteredPin){
        return pin == enteredPin;
    }
}