package com.wesleyarjunun.passwordgenerator;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PasswordGenerator {
    private static final SecureRandom RANDOM = new SecureRandom();
    private static final String LOWER = "abcdefghijklmnopqrstuvwxyz";
    private static final String UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String NUMBERS = "0123456789";
    private static final String SYMBOLS = "!@#$%^&*()-_=+[]{};:,.?/";
    private static final String AMBIGUOUS = "Il1O0";

    public String generate(int length, boolean lower, boolean upper,
                           boolean numbers, boolean symbols, boolean excludeAmbiguous) {
        if (length < 8 || length > 64) {
            throw new IllegalArgumentException("Password length must be between 8 and 64.");
        }

        List<String> groups = new ArrayList<>();
        if (lower) groups.add(filter(LOWER, excludeAmbiguous));
        if (upper) groups.add(filter(UPPER, excludeAmbiguous));
        if (numbers) groups.add(filter(NUMBERS, excludeAmbiguous));
        if (symbols) groups.add(SYMBOLS);

        if (groups.isEmpty()) throw new IllegalArgumentException("Select at least one character type.");

        StringBuilder pool = new StringBuilder();
        List<Character> result = new ArrayList<>();
        for (String group : groups) {
            if (group.isEmpty()) throw new IllegalArgumentException("No usable characters in a selected category.");
            pool.append(group);
            result.add(group.charAt(RANDOM.nextInt(group.length())));
        }
        while (result.size() < length) {
            result.add(pool.charAt(RANDOM.nextInt(pool.length())));
        }
        Collections.shuffle(result, RANDOM);

        StringBuilder password = new StringBuilder(length);
        for (char character : result) password.append(character);
        return password.toString();
    }

    private String filter(String source, boolean excludeAmbiguous) {
        if (!excludeAmbiguous) return source;
        StringBuilder filtered = new StringBuilder();
        for (char c : source.toCharArray()) {
            if (AMBIGUOUS.indexOf(c) < 0) filtered.append(c);
        }
        return filtered.toString();
    }
}
