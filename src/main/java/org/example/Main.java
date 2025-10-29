package org.example;

import java.util.*;
import java.util.regex.*;
public class Main {
    public static void main(String[] args) {
        String num="1,2,3,4";
        System.out.print(add(num));
    }

    // Method to add numbers from a string
    public static int add(String numbers) {
        if (numbers == null || numbers.isEmpty()) {
            return 0; // Requirement 1: Return 0 for an empty string
        }

        String delimiter = ","; // Default delimiters: comma and newline
        String nums = numbers;

        // Handle custom delimiter syntax
        if (numbers.startsWith("//")) {
            Matcher m = Pattern.compile("//(.)(.*)").matcher(numbers);
            if (m.matches()) {
                delimiter = Pattern.quote(m.group(1)); // Extract custom delimiter
                nums = m.group(2); // Extract numbers after delimiter declaration
            }
        }

        // Split numbers using the specified delimiters
        String[] tokens = nums.split(delimiter);
        List<Integer> negatives = new ArrayList<>();
        int sum = 0;

        for (String token : tokens) {
            if (token.trim().isEmpty()) continue; // Skip empty tokens
            int num = Integer.parseInt(token.trim());
            if (num < 0) {
                negatives.add(num); // Collect negative numbers
            }
            sum += num; // Add positive numbers to the sum
        }

        // Throw exception if there are negative numbers
        if (!negatives.isEmpty()) {
            throw new IllegalArgumentException(
                    "negative numbers not allowed " + negatives.toString().replaceAll("[\\[\\] ]", "")
            );
        }

        return sum; // Return the calculated sum
    }
}