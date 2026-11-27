# Secure Password Generator

A Java 17 desktop application that generates random passwords locally using `java.security.SecureRandom`.

## Features
- Password lengths from 8 to 64 characters
- Select lowercase, uppercase, numbers and symbols
- Option to exclude visually ambiguous characters (`I`, `l`, `1`, `O`, `0`)
- Guarantees at least one character from every selected category
- Copy generated password to clipboard
- Simple strength estimate
- Passwords are not saved, logged or transmitted

## Requirements
- Java 17 or later
- Apache Maven

## Run
```bash
mvn clean package
mvn exec:java
```

## Security note
The application generates passwords locally and does not store or transmit them. The strength label is a rough estimate, not a security guarantee. Use unique passwords and store them in a reputable password manager.

## Technology
Java 17, Swing, SecureRandom, Maven.
