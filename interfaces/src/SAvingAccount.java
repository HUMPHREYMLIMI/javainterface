public class SAvingAccount implements Account {
    private double balance = 0;

    @Override
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited R" + amount + " into Savings. Balance: R" + balance);
    }

    @Override
    public void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("Withdrew R" + amount + " from Savings. Balance: R" + balance);
        } else {
            System.out.println("Insufficient funds in Savings.");
        }
    }

    @Override
    public double getBalance() {
        return balance;
    }
}