package com.bfhl.util;

import java.util.Map;

public final class AlphabetUtil {

    private AlphabetUtil() {
    }

    public static String normalize(
            String value
    ) {

        return value.toUpperCase();
    }

    public static int countVowels(
            String value
    ) {

        int count = 0;

        String upper =
                value.toUpperCase();

        for (char c : upper.toCharArray()) {

            if (Constants.VOWELS.contains(c)) {
                count++;
            }
        }

        return count;
    }

    public static void updateFrequency(
            String value,
            Map<String, Integer> frequencyMap
    ) {

        String upper =
                value.toUpperCase();

        for (char c : upper.toCharArray()) {

            frequencyMap.merge(
                    String.valueOf(c),
                    1,
                    Integer::sum
            );
        }
    }
}