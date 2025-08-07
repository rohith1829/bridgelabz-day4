package banking_system;

public class SavingsAccount extends Account {
    public SavingsAccount(String accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("Withdrawn ₹" + amount + " from Savings Account.");
        } else {
            System.out.println("Insufficient funds in Savings Account.");
        }
    }

    @Override
    public double calculateInterest() {
        return balance * 0.04; // 4% interest
    }
}
