import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.Mac;
import org.bouncycastle.crypto.engines.AESEngine;
import org.bouncycastle.crypto.macs.CMac;
import org.bouncycastle.crypto.params.KeyParameter;

import java.util.Arrays;
import java.util.Scanner;

public class CMACProgram {

    // Function to generate CMAC
    public static byte[] generateCMAC(byte[] key, byte[] message) {
        Mac cmac = new CMac(new AESEngine());
        CipherParameters params = new KeyParameter(key);

        cmac.init(params);
        cmac.update(message, 0, message.length);

        byte[] output = new byte[cmac.getMacSize()];
        cmac.doFinal(output, 0);

        return output;
    }

    // Convert byte array to hex
    public static String toHex(byte[] data) {
        StringBuilder sb = new StringBuilder();
        for (byte b : data) {
            sb.append(String.format("%02x", b));
        }
        return sb.toString();
    }

    // Case 1: Generate CMAC
    public static byte[] case1(Scanner sc) {
        System.out.print("Enter message: ");
        String msg = sc.nextLine();

        System.out.print("Enter secret key (16 chars): ");
        String keyStr = sc.nextLine();

        byte[] key = keyStr.getBytes();
        byte[] cmac = generateCMAC(key, msg.getBytes());

        System.out.println("Generated CMAC: " + toHex(cmac));
        return cmac;
    }

    // Case 2: Verify CMAC
    public static void case2(Scanner sc, byte[] originalTag) {
        System.out.print("Enter same message for verification: ");
        String msg = sc.nextLine();

        System.out.print("Enter same secret key: ");
        String keyStr = sc.nextLine();

        byte[] newTag = generateCMAC(keyStr.getBytes(), msg.getBytes());

        if (Arrays.equals(originalTag, newTag)) {
            System.out.println("Verification Successful: Message is authentic");
        } else {
            System.out.println("Verification Failed!");
        }
    }

    // Case 3: Tampering detection
    public static void case3(Scanner sc, byte[] originalTag) {
        System.out.print("Enter tampered message: ");
        String msg = sc.nextLine();

        System.out.print("Enter same secret key: ");
        String keyStr = sc.nextLine();

        byte[] newTag = generateCMAC(keyStr.getBytes(), msg.getBytes());

        if (!Arrays.equals(originalTag, newTag)) {
            System.out.println("Tampering Detected! CMAC verification failed");
        } else {
            System.out.println("No tampering detected (unexpected)");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        byte[] storedTag = null;

        while (true) {
            System.out.println("\n--- CMAC Demonstration ---");
            System.out.println("1. Generate CMAC");
            System.out.println("2. Verify CMAC");
            System.out.println("3. Tamper Detection");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    storedTag = case1(sc);
                    break;
                case 2:
                    if (storedTag != null)
                        case2(sc, storedTag);
                    else
                        System.out.println("Generate CMAC first!");
                    break;
                case 3:
                    if (storedTag != null)
                        case3(sc, storedTag);
                    else
                        System.out.println("Generate CMAC first!");
                    break;
                case 4:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }