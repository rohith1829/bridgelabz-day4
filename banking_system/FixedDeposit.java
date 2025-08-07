package banking_system;
public class FixedDeposit extends Account {
    public FixedDeposit(String accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public void withdraw(double amount) {
        System.out.println("Withdrawal not allowed from Fixed Deposit.");
    }

    @Override
    public double calculateInterest() {
        return balance * 0.08; // 8% interest
    }
}
