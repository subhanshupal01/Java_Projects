//code start
public class ATM {
    private double balance;
    private int pin;
     public ATM(double balance, int pin){
         this.balance = balance;
         this.pin = pin;
     }
//     verify pin method
    public void verifyPIn(int enteredPin) throws InvalidPinException{
         if (enteredPin < 1000 || enteredPin > 9999){
             throw new IllegalArgumentException("Enter exactly 4 digits!");
         }
         if (enteredPin != pin){
             throw new InvalidPinException("Invalid Pin!!");
         }
        System.out.println("Pin Verified! successfully");
    }

//    check balance method
    public void checkBalance(){
        System.out.println("Available balance: " + balance);
    }

//    deposit money method
    public void depositMoney(double amount){
         if (amount <= 0){
             throw new IllegalArgumentException("Amount must be greater than zero");
         }
         balance = amount + balance;
         System.out.println("Deposited Money: " + amount + " successfully");
        System.out.println("Available balance: " + balance);
    }

//    withdraw money method
    public void withdrawMoney(int amount) throws InsufficientBalanceException{
         if (amount <= 0){
             throw new IllegalArgumentException("Amount must be greater than zero");
         }
         if (amount > balance){
             throw new InsufficientBalanceException("Insufficient Balance!");
         }
         balance = balance - amount;
         System.out.println("Withdrawal Money: " + amount + " successfully");
         System.out.println("Remaining balance: ₹" + balance);
    }

//    change pin method
    public void changePin(int oldPin, int newPin) throws InvalidPinException{
         if (oldPin != pin){
             throw new InvalidPinException("Invalid Pin!!");
         }
         if (newPin < 1000 || newPin > 9999){
             throw new IllegalArgumentException("Pin must contain exactly 4 digits");
         }
         pin = newPin;
        System.out.println("Pin changed successfully");
    }
}
