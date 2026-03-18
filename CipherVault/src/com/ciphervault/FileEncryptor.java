package com.ciphervault;

import java.io.*;
import java.nio.file.*;

/**
 * FileEncryptor — applies Caesar or Vigenère cipher to entire text files.
 * Demonstrates practical application of encryption to real data.
 */
public class FileEncryptor {

    private final CaesarCipher caesarCipher;
    private final VigenereCipher vigenereCipher;

    public FileEncryptor() {
        this.caesarCipher = new CaesarCipher();
        this.vigenereCipher = new VigenereCipher();
    }

    /**
     * Encrypts a text file using Caesar Cipher and saves to output path.
     */
    public void encryptWithCaesar(String inputPath, String outputPath, int shift) {
        processFile(inputPath, outputPath, content -> caesarCipher.encrypt(content, shift),
                "Caesar (shift=" + shift + ")", "Encrypted");
    }

    /**
     * Decrypts a Caesar-encrypted file.
     */
    public void decryptWithCaesar(String inputPath, String outputPath, int shift) {
        processFile(inputPath, outputPath, content -> caesarCipher.decrypt(content, shift),
                "Caesar (shift=" + shift + ")", "Decrypted");
    }

    /**
     * Encrypts a text file using Vigenère Cipher.
     */
    public void encryptWithVigenere(String inputPath, String outputPath, String keyword) {
        processFile(inputPath, outputPath, content -> vigenereCipher.encrypt(content, keyword),
                "Vigenère (key=" + keyword + ")", "Encrypted");
    }

    /**
     * Decrypts a Vigenère-encrypted file.
     */
    public void decryptWithVigenere(String inputPath, String outputPath, String keyword) {
        processFile(inputPath, outputPath, content -> vigenereCipher.decrypt(content, keyword),
                "Vigenère (key=" + keyword + ")", "Decrypted");
    }

    // ─── PRIVATE HELPERS ────────────────────────────────────────────────────

    @FunctionalInterface
    interface TextTransformer {
        String transform(String input);
    }

    private void processFile(String inputPath, String outputPath,
                              TextTransformer transformer, String method, String action) {
        try {
            // Read entire file content
            String content = new String(Files.readAllBytes(Paths.get(inputPath)));

            // Apply cipher transformation
            String transformed = transformer.transform(content);

            // Write to output file
            Files.write(Paths.get(outputPath), transformed.getBytes());

            System.out.println("\n  ✔ " + action + " successfully using " + method);
            System.out.println("  Input : " + inputPath);
            System.out.println("  Output: " + outputPath);
            System.out.println("  Size  : " + content.length() + " characters processed");

        } catch (NoSuchFileException e) {
            System.out.println("\n  [Error] File not found: " + inputPath);
        } catch (IOException e) {
            System.out.println("\n  [Error] File operation failed: " + e.getMessage());
        }
    }
}
