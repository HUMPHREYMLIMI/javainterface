public class Main2 {
    public static void main(String[] args) {
        // Shape
        Shape circle = new Circle(5);
        Shape rectangle = new Rectangle(4, 6);
        System.out.println("Circle area: " + circle.getArea());
        System.out.println("Rectangle area: " + rectangle.getArea());

        // Multiple Interfaces
        Duck duck = new Duck();
        duck.fly();
        duck.swim();

        // Payable
        Payable emp = new Employee(15000);
        Payable contractor = new Contractor(200, 80);
        System.out.println("Employee Salary: " + emp.calculateSalary());
        System.out.println("Contractor Salary: " + contractor.calculateSalary());
    }
}