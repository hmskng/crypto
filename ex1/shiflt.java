import java.util.Scanner;

public class shift {

    // Function to encrypt
    public static String encrypt(String text, int key) {
        String result = "";

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (Character.isUpperCase(ch)) {
                result += (char) ((ch + key - 65) % 26 + 65);
            }
            else if (Character.isLowerCase(ch)) {
                result += (char) ((ch + key - 97) % 26 + 97);
            }
            else {
                result += ch; // keep spaces/symbols unchanged
            }
        }
        return result;
    }

    // Function to decrypt
    public static String decrypt(String text, int key) {
        return encrypt(text, 26 - key); // reverse shift
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the message: ");
        String text = sc.nextLine();

        System.out.print("Enter shift key: ");
        int key = sc.nextInt();

        String encrypted = encrypt(text, key);
        String decrypted = decrypt(encrypted, key);

        System.out.println("Encrypted Text: " + encrypted);
        System.out.println("Decrypted Text: " + decrypted);

        sc.close();
    }
}