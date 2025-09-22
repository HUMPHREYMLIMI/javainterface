public class CashPaymrnt implements Payment {
    @Override
    public void process(double amount) {
        System.out.println("Processing cash payment of R" + amount);
    }
}