package com.qualifier.bfhl.service;

import com.qualifier.bfhl.dto.BfhlRequest;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Service layer for BFHL API business logic
 * Handles fibonacci, prime, lcm, hcf, and AI operations
 * NO LOMBOK - Manual Constructor
 */
@Service
public class BfhlService {

    private static final String GEMINI_API_KEY = "AIzaSyDiZ7NW7dtbuzOGP2YTXEWa6v0wPUKDYX8";
    private static final String GEMINI_API_URL = "https://generativelanguage.googleapis.com/v1beta/models/gemini-1.5-flash:generateContent?key="
            + GEMINI_API_KEY;

    private final RestClient restClient;

    // Manual Constructor
    public BfhlService(RestClient restClient) {
        this.restClient = restClient;
    }

    /**
     * Process BFHL request based on the input type
     */
    public Object processRequest(BfhlRequest request) {
        if (request.getFibonacci() != null) {
            return generateFibonacci(request.getFibonacci());
        } else if (request.getPrime() != null) {
            return filterPrimes(request.getPrime());
        } else if (request.getLcm() != null) {
            return calculateLCM(request.getLcm());
        } else if (request.getHcf() != null) {
            return calculateHCF(request.getHcf());
        } else if (request.getAI() != null) {
            return callGeminiAPI(request.getAI());
        } else {
            throw new IllegalArgumentException("Invalid request: No valid operation provided");
        }
    }

    /**
     * Generate first N fibonacci numbers
     */
    private List<Long> generateFibonacci(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("Fibonacci count must be positive");
        }

        List<Long> fibonacci = new ArrayList<>();
        long a = 0, b = 1;

        for (int i = 0; i < n; i++) {
            fibonacci.add(a);
            long temp = a + b;
            a = b;
            b = temp;
        }

        return fibonacci;
    }

    /**
     * Filter prime numbers from array
     */
    private List<Integer> filterPrimes(int[] numbers) {
        return Arrays.stream(numbers)
                .filter(this::isPrime)
                .boxed()
                .collect(Collectors.toList());
    }

    /**
     * Check if a number is prime
     */
    private boolean isPrime(int n) {
        if (n <= 1)
            return false;
        if (n <= 3)
            return true;
        if (n % 2 == 0 || n % 3 == 0)
            return false;

        for (int i = 5; i * i <= n; i += 6) {
            if (n % i == 0 || n % (i + 2) == 0) {
                return false;
            }
        }
        return true;
    }

    /**
     * Calculate LCM of array
     */
    private long calculateLCM(int[] numbers) {
        if (numbers == null || numbers.length == 0) {
            throw new IllegalArgumentException("Array cannot be empty");
        }

        long lcm = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            lcm = lcm(lcm, numbers[i]);
        }
        return lcm;
    }

    /**
     * Calculate LCM of two numbers
     */
    private long lcm(long a, long b) {
        return Math.abs(a * b) / gcd(a, b);
    }

    /**
     * Calculate HCF (GCD) of array
     */
    private long calculateHCF(int[] numbers) {
        if (numbers == null || numbers.length == 0) {
            throw new IllegalArgumentException("Array cannot be empty");
        }

        long hcf = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            hcf = gcd(hcf, numbers[i]);
        }
        return hcf;
    }

    /**
     * Calculate GCD of two numbers using Euclidean algorithm
     */
    private long gcd(long a, long b) {
        a = Math.abs(a);
        b = Math.abs(b);
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    /**
     * Call Google Gemini API to answer the prompt in one word
     */
    private String callGeminiAPI(String prompt) {
        try {
            // Prepare request body for Gemini API
            Map<String, Object> requestBody = new HashMap<>();
            List<Map<String, Object>> contents = new ArrayList<>();
            Map<String, Object> content = new HashMap<>();
            List<Map<String, String>> parts = new ArrayList<>();
            Map<String, String> part = new HashMap<>();

            part.put("text", prompt + " (Answer in one word only)");
            parts.add(part);
            content.put("parts", parts);
            contents.add(content);
            requestBody.put("contents", contents);

            // Make API call
            Map<String, Object> response = restClient.post()
                    .uri(GEMINI_API_URL)
                    .header("Content-Type", "application/json")
                    .body(requestBody)
                    .retrieve()
                    .body(Map.class);

            // Extract the text from response
            if (response != null && response.containsKey("candidates")) {
                List<Map<String, Object>> candidates = (List<Map<String, Object>>) response.get("candidates");
                if (!candidates.isEmpty()) {
                    Map<String, Object> candidate = candidates.get(0);
                    Map<String, Object> contentResponse = (Map<String, Object>) candidate.get("content");
                    List<Map<String, String>> partsResponse = (List<Map<String, String>>) contentResponse.get("parts");
                    if (!partsResponse.isEmpty()) {
                        return partsResponse.get(0).get("text").trim();
                    }
                }
            }

            throw new RuntimeException("Failed to get response from Gemini API");
        } catch (Exception e) {
            throw new RuntimeException("Error calling Gemini API: " + e.getMessage(), e);
        }
    }
}
