import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.io.*;
import java.util.Scanner;

public class des {
    private static final String ALGORITHM = "DES";

    // Converts string key to 8-byte DES key
    public static SecretKey getKey(String myKey) throws Exception {
        byte[] keyBytes = new byte[8];
        byte[] inputBytes = myKey.getBytes();
        System.arraycopy(inputBytes, 0, keyBytes, 0, Math.min(inputBytes.length, keyBytes.length));
        return new SecretKeySpec(keyBytes, ALGORITHM);
    }

    public static void encryptFile(String inputFile, String outputFile, SecretKey key) throws Exception {
        Cipher cipher = Cipher.getInstance(ALGORITHM);
        cipher.init(Cipher.ENCRYPT_MODE, key);

        try (FileInputStream fis = new FileInputStream(inputFile);
             FileOutputStream fos = new FileOutputStream(outputFile)) {

            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = fis.read(buffer)) != -1) {
                byte[] output = cipher.update(buffer, 0, bytesRead);
                if (output != null) fos.write(output);
            }
            byte[] outputBytes = cipher.doFinal();
            if (outputBytes != null) fos.write(outputBytes);
        }
    }

    public static void decryptFile(String inputFile, String outputFile, SecretKey key) throws Exception {
        Cipher cipher = Cipher.getInstance(ALGORITHM);
        cipher.init(Cipher.DECRYPT_MODE, key);

        try (FileInputStream fis = new FileInputStream(inputFile);
             FileOutputStream fos = new FileOutputStream(outputFile)) {

            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = fis.read(buffer)) != -1) {
                byte[] output = cipher.update(buffer, 0, bytesRead);
                if (output != null) fos.write(output);
            }
            byte[] outputBytes = cipher.doFinal();
            if (outputBytes != null) fos.write(outputBytes);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("DES File Encryption/Decryption Application");
        System.out.print("Enter file path to encrypt: ");
        String inputFile = scanner.nextLine();

        System.out.print("Enter encryption key (min 8 chars for full strength): ");
        String keyString = scanner.nextLine();

        String encryptedFile = "encrypted_" + inputFile;
        String decryptedFile = "decrypted_" + inputFile;

        try {
            SecretKey key = getKey(keyString);

            System.out.println("Encrypting...");
            encryptFile(inputFile, encryptedFile, key);
            System.out.println("File encrypted as: " + encryptedFile);

            System.out.println("Decrypting...");
            decryptFile(encryptedFile, decryptedFile, key);
            System.out.println("File decrypted as: " + decryptedFile);
        } catch (Exception e) {
            System.err.println("An error occurred: " + e.getMessage());
        }
    }
}