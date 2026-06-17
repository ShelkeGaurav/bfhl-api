package com.bfhl.util;

import java.util.Set;

public final class Constants {

    private Constants() {
    }

    public static final Set<Character> VOWELS =
            Set.of(
                    'A',
                    'E',
                    'I',
                    'O',
                    'U'
            );

    public static final String ZERO = "0";

    public static final int MAX_PAYLOAD_SIZE = 100000;

    public static final int ASYNC_THRESHOLD = 10000;
}