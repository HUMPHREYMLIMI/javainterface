public interface Logger {

   public  void log(String message); // abstract

    default void info(String msg) {
        System.out.println("[INFO] " + msg);
    }
}
