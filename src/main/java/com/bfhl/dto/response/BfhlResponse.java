package com.bfhl.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BfhlResponse {

    private boolean isSuccess;

    private String requestId;

    private List<String> oddNumbers;

    private List<String> evenNumbers;

    private List<String> alphabets;

    private List<String> specialCharacters;

    private String sum;

    private String largestNumber;

    private String smallestNumber;

    private int alphabetCount;

    private int numberCount;

    private int specialCharacterCount;

    private int uniqueElementCount;

    private List<String> sortedNumbers;

    private int vowelCount;

    private Map<String, Integer> alphabetFrequency;

    private boolean containsDuplicates;

    private String longestAlphabeticValue;

    private String shortestAlphabeticValue;

    private long processingTimeMs;

    private SummaryResponse summary;
}