package com.bfhl.util;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class InputParserUtil {

    private InputParserUtil() {
    }

    private static final Pattern LETTER_PATTERN =
            Pattern.compile("[A-Za-z]+");

    private static final Pattern DIGIT_PATTERN =
            Pattern.compile("\\d+");

    public static boolean isAlphabetic(
            String value
    ) {

        return value.matches("[A-Za-z]+");
    }

    public static boolean isAlphanumeric(
            String value
    ) {

        return value.matches(".*[A-Za-z].*")
                && value.matches(".*\\d.*");
    }

    public static String extractLetters(
            String value
    ) {

        Matcher matcher =
                LETTER_PATTERN.matcher(value);

        StringBuilder builder =
                new StringBuilder();

        while (matcher.find()) {

            builder.append(
                    matcher.group()
            );
        }

        return builder
                .toString()
                .toUpperCase();
    }

    public static String extractNumber(
            String value
    ) {

        Matcher matcher =
                DIGIT_PATTERN.matcher(value);

        StringBuilder builder =
                new StringBuilder();

        while (matcher.find()) {

            builder.append(
                    matcher.group()
            );
        }

        return builder.toString();
    }

    public static boolean isSpecialCharacter(
            String value
    ) {

        return !isAlphabetic(value)
                && !NumberUtil.isNumber(value)
                && !isAlphanumeric(value);
    }
}