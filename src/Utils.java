public class Utils {
    public static String getGreeting(String name) {
        return "Hello, " + name + "!";
    }

    public static boolean isEven(int number) {
        return number % 2 == 0;
    }

    public static long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Число не должно быть отрицательным!");
        }
        long result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    }
}