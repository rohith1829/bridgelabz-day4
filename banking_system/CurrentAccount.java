package banking_system;

public class CurrentAccount extends Account {
    public CurrentAccount(String accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("Withdrawn ₹" + amount + " from Current Account.");
        } else {
            System.out.println("Overdraft not allowed in this simulation.");
        }
    }

    @Override
    public double calculateInterest() {
        return 0; // No interest for current accounts
    }
}
