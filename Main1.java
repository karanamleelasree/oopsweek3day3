
class ATM {
    private int accountNumber;
    private int pin;
    private double balance;

    // Constructor
    ATM(int accountNumber, int pin, double balance) {
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.balance = balance;
    }

    // PIN verification
    boolean verifyPin(int enteredPin) {
        return this.pin == enteredPin;
    }

    // Cash withdrawal
    void withdraw(int enteredPin, double amount) {
        if (!verifyPin(enteredPin)) {
            System.out.println("Invalid PIN!");
        } else if (amount <= 0) {
            System.out.println("Invalid withdrawal amount!");
        } else if (amount > balance) {
            System.out.println("Insufficient balance!");
        } else {
            balance -= amount;
            System.out.println("Please collect your cash: Rs. " + amount);
            System.out.println("Withdrawal successful!");
        }
    }

    // Balance enquiry
    void balanceEnquiry(int enteredPin) {
        if (!verifyPin(enteredPin)) {
            System.out.println("Invalid PIN!");
        } else {
            System.out.println("Account Number: " + accountNumber);
            System.out.println("Available Balance: Rs. " + balance);
        }
    }
}

public class Main1 {
    public static void main(String[] args) {

        // Creating ATM account
        ATM atm = new ATM(101, 1234, 10000);

        // Successful withdrawal
        atm.withdraw(1234, 2000);

        // Balance enquiry
        atm.balanceEnquiry(1234);

        // Invalid PIN
        atm.withdraw(1111, 1000);

        // Invalid withdrawal amount
        atm.withdraw(1234, -500);

        // Insufficient balance
        atm.withdraw(1234, 15000);
    }
}
