package com.yurii.pavlenko;

/**
 * Task 15: String manipulation.
 * Cleaning up user input and changing case.
 */

public class Task_15_App {
    public static void main(String[] args) {
        // Initializing with leading and trailing spaces
        String cityName = "  Minsk  ";

        // 1. Length before trimming
        System.out.println("Length before trim: " + cityName.length());

        // 2. Trimming and checking length again
        String trimmedCity = cityName.trim();
        System.out.println("Length after trim: " + trimmedCity.length());

        // 3. Changing case
        System.out.println("Upper case: " + trimmedCity.toUpperCase());
        System.out.println("Lower case: " + trimmedCity.toLowerCase());
    }
}