class RecursionUtility {
    static int factorial(int n) {
        if (n <= 1) return 1;
        else return n * factorial(n - 1);
    }
}

public class DemoRecursion {
    public static void main(String[] args) {
        int n = 5;
        System.out.println("Factorial of " + n + " is " + RecursionUtility.factorial(n));
    }
}
