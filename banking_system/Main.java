package banking_system;

public class Main {
    public static void main(String[] args) {
        Customer cust1 = new Customer("Ravi", new SavingsAccount("SA1001", 5000));
        Customer cust2 = new Customer("Priya", new CurrentAccount("CA2001", 3000));
        Customer cust3 = new Customer("Anil", new FixedDeposit("FD3001", 10000));

        cust1.showAccountDetails();
        cust1.makeWithdrawal(2000);

        System.out.println();

        cust2.showAccountDetails();
        cust2.makeWithdrawal(4000);

        System.out.println();

        cust3.showAccountDetails();
        cust3.makeWithdrawal(1000);
    }
}
