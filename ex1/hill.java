import java.util.Scanner;

public class hill{

    // Function to get determinant
    static int determinant(int key[][]) {
        return (key[0][0] * key[1][1] - key[0][1] * key[1][0]);
    }

    // Function to find modular inverse
    static int modInverse(int det) {
        det = det % 26;
        for (int i = 1; i < 26; i++) {
            if ((det * i) % 26 == 1)
                return i;
        }
        return -1;
    }

    // Encryption
    static String encrypt(String text, int key[][]) {
        String result = "";
        text = text.toUpperCase().replaceAll(" ", "");

        if (text.length() % 2 != 0)
            text += "X"; // padding

        for (int i = 0; i < text.length(); i += 2) {
            int a = text.charAt(i) - 'A';
            int b = text.charAt(i + 1) - 'A';

            int x = (key[0][0]*a + key[0][1]*b) % 26;
            int y = (key[1][0]*a + key[1][1]*b) % 26;

            result += (char)(x + 'A');
            result += (char)(y + 'A');
        }
        return result;
    }

    // Decryption
    static String decrypt(String text, int key[][]) {
        String result = "";

        int det = determinant(key);
        det = (det % 26 + 26) % 26;

        int invDet = modInverse(det);

        if (invDet == -1) {
            return "Key not invertible!";
        }

        // Inverse matrix
        int invKey[][] = new int[2][2];
        invKey[0][0] = key[1][1];
        invKey[1][1] = key[0][0];
        invKey[0][1] = -key[0][1];
        invKey[1][0] = -key[1][0];

        // Apply mod 26 and multiply with inverse determinant
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                invKey[i][j] = (invKey[i][j] * invDet) % 26;
                if (invKey[i][j] < 0)
                    invKey[i][j] += 26;
            }
        }

        // Decrypt
        for (int i = 0; i < text.length(); i += 2) {
            int a = text.charAt(i) - 'A';
            int b = text.charAt(i + 1) - 'A';

            int x = (invKey[0][0]*a + invKey[0][1]*b) % 26;
            int y = (invKey[1][0]*a + invKey[1][1]*b) % 26;

            result += (char)(x + 'A');
            result += (char)(y + 'A');
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int key[][] = new int[2][2];

        System.out.println("Enter 2x2 key matrix:");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                key[i][j] = sc.nextInt();
            }
        }

        sc.nextLine(); // consume newline

        System.out.print("Enter plaintext: ");
        String text = sc.nextLine();

        String enc = encrypt(text, key);
        String dec = decrypt(enc, key);

        System.out.println("Encrypted Text: " + enc);
        System.out.println("Decrypted Text: " + dec);

        sc.close();
    }
}