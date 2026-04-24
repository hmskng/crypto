import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Scanner;

public class sha {

    // Function to generate SHA-256 hash
    public static String generateSHA(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = md.digest(input.getBytes());

            // Convert bytes to hexadecimal
            StringBuilder hexString = new StringBuilder();
            for (byte b : hashBytes) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) {
                    hexString.append('0');
                }
                hexString.append(hex);
            }
            return hexString.toString();

        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    // Case 1: Short message
    public static void case1(Scanner sc) {
        System.out.print("Enter a short message: ");
        String msg = sc.nextLine();

        String hash = generateSHA(msg);
        System.out.println("SHA-256 Hash: " + hash);
    }

    // Case 2: Avalanche effect
    public static void case2(Scanner sc) {
        System.out.print("Enter Message 1: ");
        String msg1 = sc.nextLine();

        System.out.print("Enter Message 2: ");
        String msg2 = sc.nextLine();

        String hash1 = generateSHA(msg1);
        String hash2 = generateSHA(msg2);

        System.out.println("\nMessage 1 Hash: " + hash1);
        System.out.println("Message 2 Hash: " + hash2);

        if (!hash1.equals(hash2)) {
            System.out.println("\nAvalanche Effect Observed!");
        } else {
            System.out.println("\nHashes are same (unexpected)");
        }
    }

    // Case 3: Large input performance
    public static void case3(Scanner sc) {
        System.out.print("Enter a large message: ");
        String msg = sc.nextLine();

        long start = System.nanoTime();
        String hash = generateSHA(msg);
        long end = System.nanoTime();

        System.out.println("SHA-256 Hash: " + hash);
        System.out.println("Time taken: " + (end - start) + " nanoseconds");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- SHA Algorithm Demonstration ---");
            System.out.println("1. Short Message Hash");
            System.out.println("2. Avalanche Effect");
            System.out.println("3. Large Input Performance");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    case1(sc);
                    break;
                case 2:
                    case2(sc);
                    break;
                case 3:
                    case3(sc);
                    break;
                case 4:
                    System.out.println("Exiting...");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}