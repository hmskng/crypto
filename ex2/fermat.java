import java.util.Scanner;

public class fermat {

    // Function for modular exponentiation
    static long power(long base, long exp, long mod) {
        long result = 1;
        base = base % mod;

        while (exp > 0) {
            if (exp % 2 == 1)
                result = (result * base) % mod;

            base = (base * base) % mod;
            exp = exp / 2;
        }
        return result;
    }

    // Fermat primality test
    static boolean isPrime(long n, int iterations) {
        if (n <= 1 || n == 4) return false;
        if (n <= 3) return true;

        for (int i = 0; i < iterations; i++) {
            long a = 2 + (long)(Math.random() % (n - 4));

            if (power(a, n - 1, n) != 1)
                return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number to test: ");
        long n = sc.nextLong();

        System.out.print("Enter number of iterations: ");
        int k = sc.nextInt();

        if (isPrime(n, k))
            System.out.println(n + " is probably prime.");
        else
            System.out.println(n + " is composite.");

        sc.close();
    }
}