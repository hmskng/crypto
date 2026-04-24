import java.util.Scanner;

public class miller {

    // Modular exponentiation
    static long power(long base, long exp, long mod) {
        long result = 1;
        base = base % mod;

        while (exp > 0) {
            if (exp % 2 == 1)
                result = (result * base) % mod;

            base = (base * base) % mod;
            exp /= 2;
        }
        return result;
    }

    // Check one iteration
    static boolean millerTest(long d, long n) {
        long a = 2 + (long)(Math.random() % (n - 4));
        long x = power(a, d, n);

        if (x == 1 || x == n - 1)
            return true;

        while (d != n - 1) {
            x = (x * x) % n;
            d *= 2;

            if (x == 1) return false;
            if (x == n - 1) return true;
        }
        return false;
    }

    // Main function
    static boolean isPrime(long n, int k) {
        if (n <= 1 || n == 4) return false;
        if (n <= 3) return true;

        long d = n - 1;

        while (d % 2 == 0)
            d /= 2;

        for (int i = 0; i < k; i++) {
            if (!millerTest(d, n))
                return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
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