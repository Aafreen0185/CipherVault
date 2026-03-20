# 🔐 CipherVault

A Java-based **Classical Cryptography Toolkit** implementing Caesar Cipher, Vigenère Cipher, and file encryption — built to demonstrate core cybersecurity and OOP concepts.

> Complements certifications in **Cisco Cybersecurity Essentials**, **Introduction to Cybersecurity**, and **CCNA: Introduction to Networks**.

---

## 🚀 Features

- 🔡 **Caesar Cipher** — encrypt & decrypt text with a numeric shift key
- 🔑 **Vigenère Cipher** — polyalphabetic encryption using a keyword
- 💥 **Brute Force Attack** — crack any Caesar-encrypted message by trying all 25 shifts
- 📄 **File Encryption** — encrypt/decrypt entire `.txt` files using either cipher
- 📖 **Cipher Info** — built-in explainer on how each cipher works historically

---

## 🏗️ Project Structure

```
CipherVault/
├── src/
│   └── com/ciphervault/
│       ├── Main.java            # CLI entry point and menu
│       ├── CaesarCipher.java    # Caesar cipher + brute force
│       ├── VigenereCipher.java  # Vigenère polyalphabetic cipher
│       └── FileEncryptor.java   # File I/O encryption/decryption
├── data/
│   └── (sample .txt files for file encryption demo)
└── README.md
```

---

## 🧠 Concepts Demonstrated

| Concept | Where Used |
|---|---|
| OOP (Classes, Encapsulation) | All cipher classes |
| Functional Interface | `FileEncryptor.java` — `TextTransformer` |
| File I/O (`Files`, `Paths`) | `FileEncryptor.java` |
| String & Character Manipulation | `CaesarCipher`, `VigenereCipher` |
| Input Validation & Exception Handling | `Main.java` throughout |
| Modular Design | Separate class per cipher |

---

## ▶️ How to Run

### Prerequisites
- Java 11 or higher

```bash
# Clone the repo
git clone https://github.com/Aafreen0185/CipherVault.git
cd CipherVault

# Compile
javac -d out src/com/ciphervault/*.java

# Run
java -cp out com.ciphervault.Main
```

---

## 🖥️ Sample Output

```
  ╔══════════════════════════════════════════╗
  ║        🔐 CIPHERVAULT v1.0               ║
  ║   Classical Cryptography Toolkit in Java ║
  ╚══════════════════════════════════════════╝

  Caesar Cipher — Encrypt
  Enter plaintext : Hello World
  Enter shift key : 3
  ✔ Encrypted: Khoor Zruog

  Caesar Cipher — Brute Force Attack
  Shift    Decrypted Text
  ────────────────────────────────────────────
  1        Jgnnq Yqtnf
  2        Ifmmp Xpsme
  3        Hello World   ← readable!
  ...
```

---

## 🔐 Cipher Comparison

| Feature | Caesar Cipher | Vigenère Cipher |
|---|---|---|
| Key Type | Single number (1-25) | Keyword (any word) |
| Strength | Weak — only 25 keys | Stronger — polyalphabetic |
| Brute Forceable | Yes (25 attempts) | Much harder |
| Historical Use | Julius Caesar, 58 BC | Diplomatic communications, 16th century |

---

## 👩‍💻 Author

**Aafreen Sheriff M**  
B.E. Computer Science Engineering — Chennai Institute of Technology and Applied Research  
[LinkedIn](https://www.linkedin.com/in/aafreen-sheriff-m-206317291) • [GitHub](https://github.com/Aafreen0185)

---

## 📄 License

MIT License
