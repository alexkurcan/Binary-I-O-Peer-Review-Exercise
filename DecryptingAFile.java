/*
 * Purpose: Decrypt a file that was encrypted by adding 5 to each byte.
 * Name: DecryptingAFile
 * Programmer: Alex Kurcan
 * Date: 1/14/2026
*/

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class DecryptingAFile {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Name of the encrypted file (already exists)
        String encryptedFile = "Exercise17_14.dat";
        System.out.println("Encrypted file: " + encryptedFile);

        // Ask user for the decrypted file name
        System.out.print("Enter a name for the decrypted file: ");
        String decryptedFile = scanner.nextLine();

        try {
            // Open the encrypted file for reading
            FileInputStream input = new FileInputStream(encryptedFile);

            // Create the decrypted file for writing
            FileOutputStream output = new FileOutputStream(decryptedFile);

            int value;

            // Read one byte at a time until end of file
            while ((value = input.read()) != -1) {

                // Decrypt the byte by subtracting 5
                output.write(value - 5);
            }

            // Close files
            input.close();
            output.close();

            System.out.println("Decryption finished.");

        } catch (IOException e) {
            System.out.println("File error.");
        }
    }
}
