package com.srushti.bfhl_api.service;

import com.srushti.bfhl_api.dto.SummaryDTO;
import com.srushti.bfhl_api.dto.RequestDTO;
import com.srushti.bfhl_api.dto.ResponseDTO;
import org.springframework.stereotype.Service;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@Service
public class BFHLServiceImpl implements BFHLService {

    @Override
    public ResponseDTO process(RequestDTO request, String requestId) {

        ResponseDTO response = new ResponseDTO();

        response.setSuccess(true);
        response.setRequestId(requestId);

        List<String> oddNumbers = new ArrayList<>();
        List<String> evenNumbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specialCharacters = new ArrayList<>();
        Map<String, Integer> alphabetFrequency = new HashMap<>();

        double sum = 0;
        int alphabetCount = 0;
        int numberCount = 0;
        int specialCharacterCount = 0;
        int vowelCount = 0;
        String longestAlphabeticValue = "";
        String shortestAlphabeticValue = null;

        Double largest = null;
        Double smallest = null;

        boolean containsDuplicates = false;
        List<Double> allNumbers = new ArrayList<>();

        Set<String> uniqueData = new LinkedHashSet<>();
        long startTime = System.currentTimeMillis();

        // First pass: Check for duplicates
        for (String item : request.getData()) {
            if (item == null || item.trim().isEmpty()) {
                continue;
            }

            item = item.trim();

            if (!uniqueData.add(item)) {
                containsDuplicates = true;
            }
        }

        // Second pass: Process unique data
        for (String item : uniqueData) {

            if (item.matches("-?\\d+(\\.\\d+)?")) {
                // Handle pure numbers (including decimals)
                double num = Double.parseDouble(item);
                allNumbers.add(num);

                numberCount++;
                sum += num;

                if (largest == null || num > largest) {
                    largest = num;
                }

                if (smallest == null || num < smallest) {
                    smallest = num;
                }

                // Check if it's a whole number for odd/even classification
                if (num == Math.floor(num)) {
                    if (((long) num) % 2 == 0) {
                        evenNumbers.add(
                            num == Math.floor(num)
                                ? String.valueOf((long) num)
                                : String.valueOf(num)
                        );
                    } else {
                        oddNumbers.add(
                            num == Math.floor(num)
                                ? String.valueOf((long) num)
                                : String.valueOf(num)
                        );
                    }
                }
            } else if (item.matches("[a-zA-Z]+")) {
                // Handle pure alphabetic strings
                alphabetCount += item.length();
                alphabets.add(item.toUpperCase());
                
                if (item.length() > longestAlphabeticValue.length()) {
                    longestAlphabeticValue = item;
                }

                if (shortestAlphabeticValue == null || 
                    item.length() < shortestAlphabeticValue.length()) {
                    shortestAlphabeticValue = item;
                }

                for (char c : item.toUpperCase().toCharArray()) {
                    String key = String.valueOf(c);
                    alphabetFrequency.put(
                        key,
                        alphabetFrequency.getOrDefault(key, 0) + 1
                    );
                }

                for (char c : item.toUpperCase().toCharArray()) {
                    if ("AEIOU".indexOf(c) >= 0) {
                        vowelCount++;
                    }
                }
            } else {
                // Handle mixed alphanumeric and special characters
                boolean hasLetter = item.matches(".*[a-zA-Z].*");
                boolean hasNumber = item.matches(".*\\d.*");

                if (hasLetter && hasNumber) {
                    String letters = item.replaceAll("[^a-zA-Z]", "");
                    String numbers = item.replaceAll("[^0-9]", "");

                    if (!letters.isEmpty()) {
                        alphabets.add(letters.toUpperCase());
                        
                        if (letters.length() > longestAlphabeticValue.length()) {
                            longestAlphabeticValue = letters;
                        }

                        if (shortestAlphabeticValue == null ||
                            letters.length() < shortestAlphabeticValue.length()) {
                            shortestAlphabeticValue = letters;
                        }

                        for (char c : letters.toUpperCase().toCharArray()) {
                            String key = String.valueOf(c);
                            alphabetFrequency.put(
                                key,
                                alphabetFrequency.getOrDefault(key, 0) + 1
                            );
                        }

                        alphabetCount += letters.length();

                        for (char c : letters.toUpperCase().toCharArray()) {
                            if ("AEIOU".indexOf(c) >= 0) {
                                vowelCount++;
                            }
                        }
                    }

                    if (!numbers.isEmpty()) {
                        double num = Double.parseDouble(numbers);
                        allNumbers.add(num);

                        numberCount++;
                        sum += num;

                        if (largest == null || num > largest) {
                            largest = num;
                        }

                        if (smallest == null || num < smallest) {
                            smallest = num;
                        }

                        // Check if it's a whole number for odd/even classification
                        if (num == Math.floor(num)) {
                            if (((long) num) % 2 == 0) {
                                evenNumbers.add(
                                    num == Math.floor(num)
                                        ? String.valueOf((long) num)
                                        : String.valueOf(num)
                                );
                            } else {
                                oddNumbers.add(
                                    num == Math.floor(num)
                                        ? String.valueOf((long) num)
                                        : String.valueOf(num)
                                );
                            }
                        }
                    }
                } else {
                    // Handle pure special characters
                    specialCharacterCount++;
                    specialCharacters.add(item);
                }
            }
        }

        // Set all response fields
        response.setOddNumbers(oddNumbers);
        response.setEvenNumbers(evenNumbers);
        response.setAlphabets(alphabets);
        response.setSpecialCharacters(specialCharacters);

        response.setSum(String.valueOf(sum));

        response.setAlphabetCount(alphabetCount);
        response.setNumberCount(numberCount);
        response.setSpecialCharacterCount(specialCharacterCount);

        response.setLargestNumber(
            largest == null ? "" : String.valueOf(largest)
        );

        response.setSmallestNumber(
            smallest == null ? "" : String.valueOf(smallest)
        );

        response.setContainsDuplicates(containsDuplicates);
        response.setUniqueElementCount(uniqueData.size());
        response.setVowelCount(vowelCount);

        long endTime = System.currentTimeMillis();
        response.setProcessingTimeMs(endTime - startTime);

        // Sort all numbers (works with Double)
        Collections.sort(allNumbers);

        List<String> sortedNumbers = new ArrayList<>();
        for (Double num : allNumbers) {
            sortedNumbers.add(
                num == Math.floor(num)
                    ? String.valueOf((long) Math.round(num))
                    : String.valueOf(num)
            );
        }

        response.setSortedNumbers(sortedNumbers);
        response.setAlphabetFrequency(alphabetFrequency);

        // Set longest and shortest alphabetic values
        response.setLongestAlphabeticValue(longestAlphabeticValue);
        response.setShortestAlphabeticValue(shortestAlphabeticValue);

        // Create and set summary
        SummaryDTO summary = new SummaryDTO();
        summary.setTotalElementsReceived(request.getData().size());
        summary.setValidElementsProcessed(uniqueData.size());
        summary.setInvalidElementsIgnored(
            request.getData().size() - uniqueData.size()
        );
        response.setSummary(summary);

        return response;
    }
}