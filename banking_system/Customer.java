package banking_system;

public class Customer {
    private String name;
    private Account account;

    public Customer(String name, Account account) {
        this.name = name;
        this.account = account;
    }

    public void showAccountDetails() {
        System.out.println("Customer: " + name);
        System.out.println("Account Number: " + account.getAccountNumber());
        System.out.println("Balance: ₹" + account.getBalance());
        System.out.println("Interest: ₹" + account.calculateInterest());
    }

    public void makeWithdrawal(double amount) {
        account.withdraw(amount);
    }
}

