public class Main1 {

            public static void main(String[] args) {

                Guitar guitar = new Guitar();
                Piano piano = new Piano();
                guitar.play();
                piano.play();


                Car car = new Car();
                Vehicle bike = new Bike();
                car.drive();
                bike.drive();


                Drivable bus = new Bus();
                bus.start();
                bus.stop();


                Calculator add = new Addition();
                System.out.println("Addition: " + add.operate(10, 5));
                System.out.println("Subtraction: " + Calculator.subtract(10, 5));
            }
        }