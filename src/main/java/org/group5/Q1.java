package org.group5;

import java.util.Scanner;

public class Q1 {
    public static boolean isValidKeyword(String key) {
        if (key == null || key.isEmpty()) {
            return false;
        }
        // Check every character
        for (int i = 0; i < key.length(); i++) {
            char c = key.charAt(i);
            if (!Character.isLetter(c)) {
                return false;
            }
        }
        return true;
    }

    static String railEncrypt(String str, int rails) {
        if (rails == 1 || rails >= str.length()) {
            return str;
        }
        char[][] grid = new char[rails][str.length()];
        int row = 0;
        int dir = 1;
        for (int i = 0; i < str.length(); i++) {
            grid[row][i] = str.charAt(i);

            // Change direction if we hit the bottom or top rail
            if (row == rails - 1) {
                dir = -1;
            } else if (row == 0) {
                dir = 1;
            }
            row += dir;
        }
        StringBuilder encrypted = new StringBuilder();
        for (int r = 0; r < rails; r++) {
            for (int c = 0; c < str.length(); c++) {
                // Check if a character exists in this cell
                if (grid[r][c] != '\0') {
                    encrypted.append(grid[r][c]); //reading column by column instead
                }                                 //of according to the zigzag
            }
        }

        return encrypted.toString();
    }

    static String railDecrypt(String cipher, int rails) {
        if (rails == 1 || rails >= cipher.length()) {
            return cipher;
        }
        int len = cipher.length();
        char[][] grid = new char[rails][len];
        boolean[][] isFilled = new boolean[rails][len];
        int row = 0;
        int dir = 1;
        for (int i = 0; i < len; i++) {
            isFilled[row][i] = true;

            // Change direction FIRST
            if (row == rails - 1) dir = -1;
            else if (row == 0) dir = 1;

            row += dir;
        }
        int index = 0;
        for (int r = 0; r < rails; r++) {
            for (int c = 0; c < len; c++) {
                if (isFilled[r][c]) {
                    grid[r][c] = cipher.charAt(index);
                    index++;
                }
            }
        }

        StringBuilder decrypted = new StringBuilder();
        row = 0;
        dir = 1;
        for (int i = 0; i < len; i++) { //this is reading according to zigzag
            decrypted.append(grid[row][i]);

            if (row == rails - 1) {
                dir = -1;
            } else if (row == 0) {
                dir = 1;
            }

            row += dir; // Move after checking
        }

        return decrypted.toString();
    }

    public static String keywordShift(String str, String key) {
        if (str == null || str.isEmpty()) {
            return str;
        }

        StringBuilder shiftedStr = new StringBuilder();
        int keyLength = key.length();

        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);

            char keyChar = key.charAt(i % keyLength);

            // Convert the keyword letter to a numerical value (A/a = 1, B/b = 2, ..., Z/z = 26)
            // Character.toUpperCase ensures we handle both 'A' and 'a'
            int shiftValue = Character.toUpperCase(keyChar) - 'A' + 1;

            // Apply the shift based on character type
            if (c >= 'A' && c <= 'Z') {

                char shifted = (char) ('A' + (c - 'A' + shiftValue) % 26);
                shiftedStr.append(shifted);

            } else if (c >= 'a' && c <= 'z') {

                char shifted = (char) ('a' + (c - 'a' + shiftValue) % 26);
                shiftedStr.append(shifted);

            } else if (c >= '0' && c <= '9') {

                char shifted = (char) ('0' + (c - '0' + shiftValue) % 10);
                shiftedStr.append(shifted);

            } else {
                shiftedStr.append(c);
            }
        }

        return shiftedStr.toString();
    }

    public static String keywordUnshift(String str, String key) {
        if (str == null || str.isEmpty()) {
            return str;
        }

        StringBuilder UnshiftedStr = new StringBuilder();
        int keyLength = key.length();

        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);

            // Get the keyword character that aligns with the current message position
            char keyChar2 = key.charAt(i % keyLength);

            int shiftValue = Character.toUpperCase(keyChar2) - 'A' + 1;

            if (c >= 'A' && c <= 'Z') {

                char shifted = (char) ('A' + (c - 'A' - shiftValue + 26) % 26);
                UnshiftedStr.append(shifted);

            } else if (c >= 'a' && c <= 'z') {

                char shifted = (char) ('a' + (c - 'a' - shiftValue + 26) % 26);
                UnshiftedStr.append(shifted);

            } else if (c >= '0' && c <= '9') {

                char shifted = (char) ('0' + (c - '0' - shiftValue + 10) % 10);
                UnshiftedStr.append(shifted);

            } else {

                UnshiftedStr.append(c);
            }
        }
        return UnshiftedStr.toString();
    }

    static String encrypt(String message, String key, int rails) {
        {
            String shift = keywordShift(message.trim(), key.trim());
            String eshift = railEncrypt(shift, rails);
            return ("Encrypted: " + eshift);
        }
    }

    static String decrypt(String cipher, String key, int rails) {
        String unshift = railDecrypt(cipher.trim(), rails);
        String deshift = keywordUnshift(unshift, key.trim());
        return ("Decrypted: " + deshift);
    }


    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Mode: ");
        String mode = in.nextLine().toUpperCase();
        System.out.print("Message: ");
        String msg = in.nextLine();
        System.out.print("Keyword: ");
        String key = in.nextLine();

        System.out.print("number of rails: ");
        int rails = in.nextInt();
        in.nextLine();
        if (rails < 1) {
            System.out.println("Invalid number of rails.");
            in.close();
            return;
           
        }
        if (!isValidKeyword(key)) {
            System.out.println("Invalid keyword.");
            in.close();
            return;
        }
        switch (mode) {
            case "ENCRYPT" -> {
                String finshift = encrypt(msg.trim(), key.trim(), rails); //seven thousand trims,
                System.out.println(finshift);
            }
            case "DECRYPT" -> {
                String finunshift = decrypt(msg.trim(), key, rails); //learnt it the hard way
                System.out.println(finunshift);
            }
            default -> {
                System.out.println("Invalid mode");
            }
        }
in.close();
    }
}