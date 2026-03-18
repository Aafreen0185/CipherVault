package com.ciphervault;

/**
 * Vigenère Cipher — a polyalphabetic cipher using a keyword.
 * Each letter in the plaintext is shifted by a different amount
 * based on the corresponding letter in the repeating keyword.
 *
 * Example: "HELLO" with key "KEY" → "RIJVS"
 *   H + K(10) = R
 *   E + E(4)  = I
 *   L + Y(24) = J
 *   L + K(10) = V
 *   O + E(4)  = S
 *
 * Much stronger than Caesar Cipher — resistant to simple frequency analysis.
 */
public class VigenereCipher {

    private static final int ALPHABET_SIZE = 26;

    /**
     * Encrypts plaintext using the Vigenère Cipher.
     * The keyword repeats to match the length of the plaintext.
     */
    public String encrypt(String plaintext, String keyword) {
        keyword = sanitizeKeyword(keyword);
        if (keyword.isEmpty()) {
            System.out.println("  [Error] Keyword must contain at least one letter.");
            return plaintext;
        }
        return transform(plaintext, keyword, true);
    }

    /**
     * Decrypts ciphertext using the Vigenère Cipher.
     */
    public String decrypt(String ciphertext, String keyword) {
        keyword = sanitizeKeyword(keyword);
        if (keyword.isEmpty()) {
            System.out.println("  [Error] Keyword must contain at least one letter.");
            return ciphertext;
        }
        return transform(ciphertext, keyword, false);
    }

    // ─── PRIVATE HELPERS ────────────────────────────────────────────────────

    /**
     * Core transformation for both encrypt and decrypt.
     * Only alphabetic characters are shifted; others pass through unchanged.
     * The keyword index only advances for alphabetic characters.
     */
    private String transform(String text, String keyword, boolean encrypt) {
        StringBuilder result = new StringBuilder();
        int keyIndex = 0;

        for (char ch : text.toCharArray()) {
            if (Character.isLetter(ch)) {
                int shift = keyword.charAt(keyIndex % keyword.length()) - 'A';
                if (!encrypt) shift = (ALPHABET_SIZE - shift) % ALPHABET_SIZE;

                if (Character.isUpperCase(ch)) {
                    result.append((char) ('A' + (ch - 'A' + shift) % ALPHABET_SIZE));
                } else {
                    result.append((char) ('a' + (ch - 'a' + shift) % ALPHABET_SIZE));
                }
                keyIndex++;
            } else {
                result.append(ch);
            }
        }
        return result.toString();
    }

    /**
     * Strips non-letter characters from keyword and converts to uppercase.
     */
    private String sanitizeKeyword(String keyword) {
        return keyword.toUpperCase().replaceAll("[^A-Z]", "");
    }
}
