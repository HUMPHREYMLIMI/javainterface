class CheckingAccount implements Account {
    private double balance = 0;

    @Override
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited R" + amount + " into Checking. Balance: R" + balance);
    }

    @Override
    public void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("Withdrew R" + amount + " from Checking. Balance: R" + balance);
        } else {
            System.out.println("Insufficient funds in Checking.");
        }
    }

    @Override
    public double getBalance() {
        return balance;
    }
}