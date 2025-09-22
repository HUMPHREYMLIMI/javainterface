public interface Drivable {
    void start();

    default void stop() {
        System.out.println("Vehicle stopped");
    }
}