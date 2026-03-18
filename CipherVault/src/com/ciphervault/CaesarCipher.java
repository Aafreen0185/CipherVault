package com.ciphervault;

/**
 * Caesar Cipher — shifts each letter by a fixed key value.
 * One of the oldest and most well-known encryption techniques.
 *
 * Example: "HELLO" with shift 3 → "KHOOR"
 */
public class CaesarCipher {

    private static final int ALPHABET_SIZE = 26;

    /**
     * Encrypts plaintext using Caesar Cipher.
     * Non-alphabetic characters (spaces, digits, punctuation) are preserved as-is.
     */
    public String encrypt(String plaintext, int shift) {
        shift = normalizeShift(shift);
        return transform(plaintext, shift);
    }

    /**
     * Decrypts ciphertext encrypted with Caesar Cipher.
     * Decryption is just encryption with the reverse shift.
     */
    public String decrypt(String ciphertext, int shift) {
        shift = normalizeShift(shift);
        return transform(ciphertext, ALPHABET_SIZE - shift);
    }

    /**
     * Brute-force attack: tries all 25 possible shifts and returns all results.
     * Useful for cracking Caesar-encrypted messages without knowing the key.
     */
    public void bruteForce(String ciphertext) {
        System.out.println("\n  ── Brute Force Attack (All 25 Shifts) ──────────────────");
        System.out.printf("  %-8s %s%n", "Shift", "Decrypted Text");
        System.out.println("  " + "─".repeat(60));
        for (int shift = 1; shift < ALPHABET_SIZE; shift++) {
            String decrypted = decrypt(ciphertext, shift);
            System.out.printf("  %-8d %s%n", shift, decrypted);
        }
        System.out.println("  " + "─".repeat(60));
        System.out.println("  Tip: Look for the shift that produces readable English!");
    }

    // ─── PRIVATE HELPERS ────────────────────────────────────────────────────

    /**
     * Core transformation — applies shift to each character.
     * Preserves case (upper/lowercase) and skips non-alphabetic chars.
     */
    private String transform(String text, int shift) {
        StringBuilder result = new StringBuilder();
        for (char ch : text.toCharArray()) {
            if (Character.isUpperCase(ch)) {
                result.append((char) ('A' + (ch - 'A' + shift) % ALPHABET_SIZE));
            } else if (Character.isLowerCase(ch)) {
                result.append((char) ('a' + (ch - 'a' + shift) % ALPHABET_SIZE));
            } else {
                result.append(ch); // Keep spaces, digits, punctuation unchanged
            }
        }
        return result.toString();
    }

    /**
     * Normalises shift to always be in range [0, 25].
     * Handles negative shifts gracefully.
     */
    private int normalizeShift(int shift) {
        return ((shift % ALPHABET_SIZE) + ALPHABET_SIZE) % ALPHABET_SIZE;
    }
}
