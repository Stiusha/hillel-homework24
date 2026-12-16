public class Main {
    public static void main(String[] args) {
        Logger instance1 = Logger.getInstance();
        Logger instance2 = Logger.getInstance();

        System.out.println(instance1 == instance2);
        instance1.log("some log");
    }
}