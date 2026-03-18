package com.ciphervault;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * CipherVault — Main CLI entry point.
 * A Java-based encryption toolkit implementing classical cryptography algorithms.
 */
public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final CaesarCipher caesar = new CaesarCipher();
    private static final VigenereCipher vigenere = new VigenereCipher();
    private static final FileEncryptor fileEncryptor = new FileEncryptor();

    public static void main(String[] args) {
        printWelcome();
        boolean running = true;

        while (running) {
            printMenu();
            int choice = readInt("  Enter choice: ");
            System.out.println();

            switch (choice) {
                case 1 -> handleCaesarEncrypt();
                case 2 -> handleCaesarDecrypt();
                case 3 -> handleCaesarBruteForce();
                case 4 -> handleVigenereEncrypt();
                case 5 -> handleVigenereDecrypt();
                case 6 -> handleFileEncryption();
                case 7 -> printCipherInfo();
                case 0 -> {
                    System.out.println("  Stay secure! 🔐");
                    running = false;
                }
                default -> System.out.println("  [Error] Invalid option. Choose from the menu.");
            }
            System.out.println();
        }
        scanner.close();
    }

    // ─── HANDLERS ───────────────────────────────────────────────────────────

    private static void handleCaesarEncrypt() {
        System.out.println("  ── Caesar Cipher — Encrypt ─────────────────");
        System.out.print("  Enter plaintext : ");
        String text = scanner.nextLine();
        int shift = readInt("  Enter shift key (1-25): ");
        String result = caesar.encrypt(text, shift);
        System.out.println("\n  ✔ Encrypted: " + result);
        System.out.println("  Shift used  : " + shift);
    }

    private static void handleCaesarDecrypt() {
        System.out.println("  ── Caesar Cipher — Decrypt ─────────────────");
        System.out.print("  Enter ciphertext: ");
        String text = scanner.nextLine();
        int shift = readInt("  Enter shift key (1-25): ");
        String result = caesar.decrypt(text, shift);
        System.out.println("\n  ✔ Decrypted: " + result);
    }

    private static void handleCaesarBruteForce() {
        System.out.println("  ── Caesar Cipher — Brute Force Attack ──────");
        System.out.println("  (Tries all 25 possible shifts to crack the cipher)");
        System.out.print("  Enter ciphertext: ");
        String text = scanner.nextLine();
        caesar.bruteForce(text);
    }

    private static void handleVigenereEncrypt() {
        System.out.println("  ── Vigenère Cipher — Encrypt ───────────────");
        System.out.print("  Enter plaintext : ");
        String text = scanner.nextLine();
        System.out.print("  Enter keyword   : ");
        String keyword = scanner.nextLine().trim();
        if (keyword.isEmpty()) {
            System.out.println("  [Error] Keyword cannot be empty.");
            return;
        }
        String result = vigenere.encrypt(text, keyword);
        System.out.println("\n  ✔ Encrypted: " + result);
        System.out.println("  Keyword used: " + keyword.toUpperCase());
    }

    private static void handleVigenereDecrypt() {
        System.out.println("  ── Vigenère Cipher — Decrypt ───────────────");
        System.out.print("  Enter ciphertext: ");
        String text = scanner.nextLine();
        System.out.print("  Enter keyword   : ");
        String keyword = scanner.nextLine().trim();
        if (keyword.isEmpty()) {
            System.out.println("  [Error] Keyword cannot be empty.");
            return;
        }
        String result = vigenere.decrypt(text, keyword);
        System.out.println("\n  ✔ Decrypted: " + result);
    }

    private static void handleFileEncryption() {
        System.out.println("  ── File Encryption ─────────────────────────");
        System.out.println("  [1] Encrypt file with Caesar");
        System.out.println("  [2] Decrypt file with Caesar");
        System.out.println("  [3] Encrypt file with Vigenère");
        System.out.println("  [4] Decrypt file with Vigenère");
        int choice = readInt("  Choice: ");

        System.out.print("  Input file path : ");
        String inputPath = scanner.nextLine().trim();
        System.out.print("  Output file path: ");
        String outputPath = scanner.nextLine().trim();

        switch (choice) {
            case 1 -> { int s = readInt("  Shift: "); fileEncryptor.encryptWithCaesar(inputPath, outputPath, s); }
            case 2 -> { int s = readInt("  Shift: "); fileEncryptor.decryptWithCaesar(inputPath, outputPath, s); }
            case 3 -> { System.out.print("  Keyword: "); String k = scanner.nextLine(); fileEncryptor.encryptWithVigenere(inputPath, outputPath, k); }
            case 4 -> { System.out.print("  Keyword: "); String k = scanner.nextLine(); fileEncryptor.decryptWithVigenere(inputPath, outputPath, k); }
            default -> System.out.println("  [Error] Invalid choice.");
        }
    }

    private static void printCipherInfo() {
        System.out.println("\n  ══════════════════════════════════════════════════");
        System.out.println("   📖 About the Ciphers");
        System.out.println("  ══════════════════════════════════════════════════");
        System.out.println("  Caesar Cipher:");
        System.out.println("    • Substitution cipher shifting letters by a fixed key");
        System.out.println("    • Used by Julius Caesar for military communications");
        System.out.println("    • Vulnerable to brute force (only 25 possible keys)");
        System.out.println();
        System.out.println("  Vigenère Cipher:");
        System.out.println("    • Polyalphabetic cipher using a repeating keyword");
        System.out.println("    • Much stronger — different shift for each character");
        System.out.println("    • Called 'le chiffre indéchiffrable' for 300 years");
        System.out.println();
        System.out.println("  Modern cryptography uses AES, RSA, and ECC instead,");
        System.out.println("  but classical ciphers form the foundation of the field.");
        System.out.println("  ══════════════════════════════════════════════════");
    }

    // ─── UI HELPERS ─────────────────────────────────────────────────────────

    private static void printWelcome() {
        System.out.println("\n  ╔══════════════════════════════════════════╗");
        System.out.println("  ║        🔐 CIPHERVAULT v1.0               ║");
        System.out.println("  ║   Classical Cryptography Toolkit in Java ║");
        System.out.println("  ╚══════════════════════════════════════════╝\n");
    }

    private static void printMenu() {
        System.out.println("  ┌──────────────────────────────────────────┐");
        System.out.println("  │               MAIN MENU                  │");
        System.out.println("  ├──────────────────────────────────────────┤");
        System.out.println("  │  CAESAR CIPHER                           │");
        System.out.println("  │  [1] Encrypt text                        │");
        System.out.println("  │  [2] Decrypt text                        │");
        System.out.println("  │  [3] Brute Force Attack                  │");
        System.out.println("  ├──────────────────────────────────────────┤");
        System.out.println("  │  VIGENÈRE CIPHER                         │");
        System.out.println("  │  [4] Encrypt text                        │");
        System.out.println("  │  [5] Decrypt text                        │");
        System.out.println("  ├──────────────────────────────────────────┤");
        System.out.println("  │  [6] File Encryption / Decryption        │");
        System.out.println("  │  [7] Learn about the Ciphers             │");
        System.out.println("  │  [0] Exit                                │");
        System.out.println("  └──────────────────────────────────────────┘");
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int val = scanner.nextInt();
                scanner.nextLine();
                return val;
            } catch (InputMismatchException e) {
                scanner.nextLine();
                System.out.println("  [Error] Please enter a valid number.");
            }
        }
    }
}
