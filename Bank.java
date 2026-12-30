
public class Bank {
    double balance;

    public double getbalance() {
        return balance;
    }

    public void setbalance(int amount) {
        balance += amount;
    }

    public void hackbalance() {
        balance = 9999999.00999;
    }

    public static void main(String[] args) {
        Bank bank = new Bank();

        System.out.println("Initial Balance: " + bank.getbalance());

        bank.setbalance(5000);
        System.out.println("After Deposit: " + bank.getbalance());

        bank.hackbalance();
        System.out.println("After Hack: " + bank.getbalance());

        bank.balance = 5556655.00;
        System.out.println("Final Balance: " + bank.getbalance());
    }
}
