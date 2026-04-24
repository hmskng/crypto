import java.util.Scanner;

public class playfair {

    static char matrix[][] = new char[5][5];

    // Function to generate key matrix
    static void generateMatrix(String key) {
        boolean used[] = new boolean[26];
        key = key.toUpperCase().replaceAll("J", "I");

        String result = "";

        // Add key characters
        for (int i = 0; i < key.length(); i++) {
            char ch = key.charAt(i);
            if (ch >= 'A' && ch <= 'Z' && !used[ch - 'A']) {
                used[ch - 'A'] = true;
                result += ch;
            }
        }

        // Add remaining alphabets
        for (char ch = 'A'; ch <= 'Z'; ch++) {
            if (ch == 'J') continue;
            if (!used[ch - 'A']) {
                result += ch;
            }
        }

        // Fill matrix
        int k = 0;
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                matrix[i][j] = result.charAt(k++);
            }
        }
    }

    // Find position
    static int[] findPos(char ch) {
        if (ch == 'J') ch = 'I';
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (matrix[i][j] == ch) {
                    return new int[]{i, j};
                }
            }
        }
        return null;
    }

    // Prepare text
    static String prepareText(String text) {
        text = text.toUpperCase().replaceAll("J", "I").replaceAll(" ", "");
        String result = "";

        for (int i = 0; i < text.length(); i++) {
            result += text.charAt(i);
            if (i + 1 < text.length() && text.charAt(i) == text.charAt(i + 1)) {
                result += 'X';
            }
        }

        if (result.length() % 2 != 0) {
            result += 'X';
        }

        return result;
    }

    // Encryption
    static String encrypt(String text) {
        String result = "";

        for (int i = 0; i < text.length(); i += 2) {
            char a = text.charAt(i);
            char b = text.charAt(i + 1);

            int posA[] = findPos(a);
            int posB[] = findPos(b);

            // Same row
            if (posA[0] == posB[0]) {
                result += matrix[posA[0]][(posA[1] + 1) % 5];
                result += matrix[posB[0]][(posB[1] + 1) % 5];
            }
            // Same column
            else if (posA[1] == posB[1]) {
                result += matrix[(posA[0] + 1) % 5][posA[1]];
                result += matrix[(posB[0] + 1) % 5][posB[1]];
            }
            // Rectangle
            else {
                result += matrix[posA[0]][posB[1]];
                result += matrix[posB[0]][posA[1]];
            }
        }

        return result;
    }

    // Decryption
    static String decrypt(String text) {
        String result = "";

        for (int i = 0; i < text.length(); i += 2) {
            char a = text.charAt(i);
            char b = text.charAt(i + 1);

            int posA[] = findPos(a);
            int posB[] = findPos(b);

            // Same row
            if (posA[0] == posB[0]) {
                result += matrix[posA[0]][(posA[1] + 4) % 5];
                result += matrix[posB[0]][(posB[1] + 4) % 5];
            }
            // Same column
            else if (posA[1] == posB[1]) {
                result += matrix[(posA[0] + 4) % 5][posA[1]];
                result += matrix[(posB[0] + 4) % 5][posB[1]];
            }
            // Rectangle
            else {
                result += matrix[posA[0]][posB[1]];
                result += matrix[posB[0]][posA[1]];
            }
        }

        return result;
    }

    // Print matrix
    static void printMatrix() {
        System.out.println("Key Matrix:");
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter key: ");
        String key = sc.nextLine();

        generateMatrix(key);
        printMatrix();

        System.out.print("Enter plaintext: ");
        String text = sc.nextLine();

        String prepared = prepareText(text);

        String enc = encrypt(prepared);
        String dec = decrypt(enc);

        System.out.println("Prepared Text: " + prepared);
        System.out.println("Encrypted Text: " + enc);
        System.out.println("Decrypted Text: " + dec);

        sc.close();
    }
}