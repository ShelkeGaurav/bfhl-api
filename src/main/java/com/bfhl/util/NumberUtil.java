package com.bfhl.util;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;

public final class NumberUtil {

    private NumberUtil() {
    }

    public static boolean isNumber(String value) {

        return value.matches(
                "-?\\d+(\\.\\d+)?"
        );
    }

    public static boolean isInteger(BigDecimal number) {

        return number.scale() <= 0;
    }

    public static boolean isEven(BigDecimal number) {

        return number.remainder(
                BigDecimal.valueOf(2)
        ).compareTo(BigDecimal.ZERO) == 0;
    }

    public static String toString(BigDecimal number) {

        return number
                .stripTrailingZeros()
                .toPlainString();
    }

    public static BigDecimal max(
            List<BigDecimal> values
    ) {

        return values.stream()
                .max(Comparator.naturalOrder())
                .orElse(null);
    }

    public static BigDecimal min(
            List<BigDecimal> values
    ) {

        return values.stream()
                .min(Comparator.naturalOrder())
                .orElse(null);
    }
}