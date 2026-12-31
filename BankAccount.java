
public class BankAccount {

    // Private field
    private double balance;

    // Constructor
    public BankAccount(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            this.balance = 0;
        }
    }

    // Getter method
    public double getBalance() {
        return balance;
    }

    // Setter method
    public void setBalance(double amount) {
        if (amount >= 0) {
            balance = amount;
        } else {
            System.out.println("Error: Balance cannot be negative!");
        }
    }

    // Deposit method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    // Withdraw method
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("Invalid withdrawal!");
        }
    }

    // Main method - Test cases
    public static void main(String[] args) {

        BankAccount account = new BankAccount(1000);

        System.out.println("Initial Balance: " + account.getBalance());

        // Test 1: Valid deposit
        account.deposit(500);
        System.out.println("After Deposit: " + account.getBalance());

        // Test 2: Valid withdrawal
        account.withdraw(200);
        System.out.println("After Withdrawal: " + account.getBalance());

        // Test 3: Negative balance using setter
        account.setBalance(-500);
        System.out.println("After Negative Setter: " + account.getBalance());

        // Test 4: Withdraw more than balance
        account.withdraw(5000);
        System.out.println("After Invalid Withdrawal: " + account.getBalance());

        // Test 5: Direct access is not allowed
        // account.balance = -1000; // Compilation error

        System.out.println("Final Balance: " + account.getBalance());
    }
}
