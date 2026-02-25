public class App {
    public static void main(String[] args) {
        System.out.println("Urgent fix: Hello! Greetings from main!");

        String message = Utils.getGreeting("World");
        System.out.println(message);

        int number = 42;
        System.out.println("Is " + number + " even? " + Utils.isEven(number));
    }
}
