public class Employee implements Payable {
    private double monthlySalary;

   public Employee(double monthlySalary) {
        this.monthlySalary = monthlySalary;
    }

    public double calculateSalary() {
        return monthlySalary;
    }
}