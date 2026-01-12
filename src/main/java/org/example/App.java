package org.example;

import org.apache.commons.lang3.StringUtils;

public class App {
    public static void main(String[] args) {
        String result = compute("abbbcdddd");
        System.out.println(result);
    }

    public static String compute(String input) {
        if (StringUtils.isBlank(input)) {
            return StringUtils.EMPTY;
        }

        return compute(input.toCharArray());
    }

    public static String compute(char[] inputChars) {
        if (inputChars == null || inputChars.length == 0) {
            return StringUtils.EMPTY;
        }

        StringBuilder stringBuilder = new StringBuilder();
        int counter = 1;
        char tempChar = inputChars[0];
        for (int i = 1; i < inputChars.length; i++) {
            char currentChar = inputChars[i];
            if (tempChar == currentChar) {
                counter++;
            } else {
                stringBuilder.append(tempChar).append(counter);
                tempChar = currentChar;
                counter = 1;
            }
        }

        stringBuilder.append(tempChar).append(counter);
        return stringBuilder.toString();
    }
}
