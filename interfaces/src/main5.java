public class main5 {
    public static void main(String[] args) {

        //Logger  with Default Method

        Logger logger = new FileLogger();
        logger.log("System started");
        logger.info("Everything is running fine");

        //Payment  with Static Method

        System.out.println("\n--- Payment Test ---");
        double amount1 = 500, amount2 = -50;

        if (Payment.validate(amount1)) {
            Payment payment1 = new CreditCardPayment();
            payment1.process(amount1);
        }

        if (Payment.validate(amount2)) {
            Payment payment2 = new CashPaymrnt();
            payment2.process(amount2);
        } else {
            System.out.println("Invalid payment amount: " + amount2);
        }
           //Bank Account System with Interface
        System.out.println("\n--- Bank Account Testing ---");
        Account savings = new SAvingAccount();
        savings.deposit(100000);
        savings.withdraw(300);
        System.out.println("Final Savings Balance: R" + savings.getBalance());

        Account checking = new CheckingAccount();
        checking.deposit(200000);
        checking.withdraw(20000500); // should fail
        checking.withdraw(500);  // should succeed
        System.out.println("Final Checking Balance: R" + checking.getBalance());
    }
}