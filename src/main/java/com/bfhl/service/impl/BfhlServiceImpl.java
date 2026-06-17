package com.bfhl.service.impl;

import com.bfhl.dto.request.BfhlRequest;
import com.bfhl.dto.response.BfhlResponse;
import com.bfhl.dto.response.SummaryResponse;
import com.bfhl.service.BfhlService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Slf4j
@Service
public class BfhlServiceImpl implements BfhlService {

    private static final Pattern NUMBER_PATTERN =
            Pattern.compile("-?\\d+(\\.\\d+)?");

    private static final Pattern LETTER_PATTERN =
            Pattern.compile("[A-Za-z]+");

    private static final Set<Character> VOWELS =
            Set.of('A', 'E', 'I', 'O', 'U');

    @Override
    public BfhlResponse processRequest(
            BfhlRequest request,
            String requestId
    ) {

        long startTime = System.currentTimeMillis();

        List<String> oddNumbers = new ArrayList<>();
        List<String> evenNumbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specialCharacters = new ArrayList<>();
        List<BigDecimal> numericValues = new ArrayList<>();

        Map<String, Integer> alphabetFrequency =
                new LinkedHashMap<>();

        Set<String> uniqueValues = new LinkedHashSet<>();

        boolean containsDuplicates = false;

        int alphabetCount = 0;
        int numberCount = 0;
        int specialCharacterCount = 0;
        int vowelCount = 0;
        int invalidCount = 0;

        String longestAlphabeticValue = "";
        String shortestAlphabeticValue = null;

        BigDecimal sum = BigDecimal.ZERO;
        BigDecimal largest = null;
        BigDecimal smallest = null;

        int totalReceived = request.getData().size();

        for (String raw : request.getData()) {

            if (raw == null || raw.trim().isEmpty()) {
                invalidCount++;
                continue;
            }

            String value = raw.trim();

            if (!uniqueValues.add(value)) {
                containsDuplicates = true;
                continue;
            }

            boolean processed = false;

            /*
             * PURE NUMBER
             */
            if (NUMBER_PATTERN.matcher(value).matches()) {

                BigDecimal number =
                        new BigDecimal(value);

                numericValues.add(number);

                sum = sum.add(number);

                if (largest == null ||
                        number.compareTo(largest) > 0) {
                    largest = number;
                }

                if (smallest == null ||
                        number.compareTo(smallest) < 0) {
                    smallest = number;
                }

                numberCount++;

                if (number.scale() <= 0) {

                    if (number.remainder(
                            BigDecimal.valueOf(2))
                            .compareTo(BigDecimal.ZERO) == 0) {

                        evenNumbers.add(
                                number.stripTrailingZeros()
                                        .toPlainString()
                        );

                    } else {

                        oddNumbers.add(
                                number.stripTrailingZeros()
                                        .toPlainString()
                        );
                    }
                }

                processed = true;
            }

            /*
             * ALPHANUMERIC
             */
            else if (value.matches(".*[A-Za-z].*")
                    && value.matches(".*\\d.*")) {

                Matcher letterMatcher =
                        LETTER_PATTERN.matcher(value);

                StringBuilder alphaBuilder =
                        new StringBuilder();

                while (letterMatcher.find()) {
                    alphaBuilder.append(
                            letterMatcher.group()
                    );
                }

                String letters =
                        alphaBuilder.toString()
                                .toUpperCase();

                if (!letters.isEmpty()) {

                    alphabets.add(letters);

                    alphabetCount += letters.length();

                    if (longestAlphabeticValue.isEmpty()
                            || letters.length()
                            > longestAlphabeticValue.length()) {

                        longestAlphabeticValue = letters;
                    }

                    if (shortestAlphabeticValue == null
                            || letters.length()
                            < shortestAlphabeticValue.length()) {

                        shortestAlphabeticValue = letters;
                    }

                    for (char c : letters.toCharArray()) {

                        alphabetFrequency.merge(
                                String.valueOf(c),
                                1,
                                Integer::sum
                        );

                        if (VOWELS.contains(c)) {
                            vowelCount++;
                        }
                    }
                }

                String numericPart =
                        value.replaceAll("[^0-9-]", "");

                if (!numericPart.isBlank()) {

                    BigDecimal number =
                            new BigDecimal(numericPart);

                    numericValues.add(number);

                    sum = sum.add(number);

                    if (largest == null
                            || number.compareTo(largest) > 0) {
                        largest = number;
                    }

                    if (smallest == null
                            || number.compareTo(smallest) < 0) {
                        smallest = number;
                    }

                    numberCount++;
                }

                processed = true;
            }

            /*
             * ALPHABETIC
             */
            else if (value.matches("[A-Za-z]+")) {

                String alpha =
                        value.toUpperCase();

                alphabets.add(alpha);

                alphabetCount += alpha.length();

                if (longestAlphabeticValue.isEmpty()
                        || alpha.length()
                        > longestAlphabeticValue.length()) {

                    longestAlphabeticValue = alpha;
                }

                if (shortestAlphabeticValue == null
                        || alpha.length()
                        < shortestAlphabeticValue.length()) {

                    shortestAlphabeticValue = alpha;
                }

                for (char c : alpha.toCharArray()) {

                    alphabetFrequency.merge(
                            String.valueOf(c),
                            1,
                            Integer::sum
                    );

                    if (VOWELS.contains(c)) {
                        vowelCount++;
                    }
                }

                processed = true;
            }

            /*
             * SPECIAL CHARACTER
             */
            else {

                specialCharacters.add(value);

                specialCharacterCount++;

                processed = true;
            }

            if (!processed) {
                invalidCount++;
            }
        }

        List<String> sortedNumbers =
                numericValues.stream()
                        .sorted()
                        .map(BigDecimal::stripTrailingZeros)
                        .map(BigDecimal::toPlainString)
                        .toList();

        SummaryResponse summary =
                SummaryResponse.builder()
                        .totalElementsReceived(totalReceived)
                        .validElementsProcessed(
                                totalReceived - invalidCount
                        )
                        .invalidElementsIgnored(invalidCount)
                        .build();

        long processingTime =
                System.currentTimeMillis() - startTime;

        return BfhlResponse.builder()
                .isSuccess(true)
                .requestId(requestId)
                .oddNumbers(oddNumbers)
                .evenNumbers(evenNumbers)
                .alphabets(alphabets)
                .specialCharacters(specialCharacters)
                .sum(sum.stripTrailingZeros()
                        .toPlainString())
                .largestNumber(
                        largest == null
                                ? "0"
                                : largest.stripTrailingZeros()
                                .toPlainString()
                )
                .smallestNumber(
                        smallest == null
                                ? "0"
                                : smallest.stripTrailingZeros()
                                .toPlainString()
                )
                .alphabetCount(alphabetCount)
                .numberCount(numberCount)
                .specialCharacterCount(
                        specialCharacterCount
                )
                .uniqueElementCount(
                        uniqueValues.size()
                )
                .sortedNumbers(sortedNumbers)
                .vowelCount(vowelCount)
                .alphabetFrequency(
                        alphabetFrequency
                )
                .containsDuplicates(
                        containsDuplicates
                )
                .longestAlphabeticValue(
                        longestAlphabeticValue
                )
                .shortestAlphabeticValue(
                        shortestAlphabeticValue == null
                                ? ""
                                : shortestAlphabeticValue
                )
                .processingTimeMs(processingTime)
                .summary(summary)
                .build();
    }
}