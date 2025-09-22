public interface Payment{
        void process(double amount);

        static boolean validate(double amount) {
            return amount > 0;
        }
}
