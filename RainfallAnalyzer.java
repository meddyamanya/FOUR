package com.naro;

import java.util.Random;

public class RainfallAnalyzer {

    public static void main(String[] args) {
        int numDays = 30;
        double[] dailyRainfall = new double[numDays];
        Random random = new Random();

        // (i) Generates 30 random daily rainfall readings between 0 and 60 mm.
        System.out.println("Daily Rainfall Readings (mm):");
        for (int i = 0; i < numDays; i++) {
            dailyRainfall[i] = random.nextDouble() * 60; // 0 to 60 mm
            System.out.printf("Day %2d: %.2f mm\n", (i + 1), dailyRainfall[i]);
        }

        // (ii) Computes and displays the total and the average monthly rainfall.
        double totalRainfall = 0;
        for (double rainfall : dailyRainfall) {
            totalRainfall += rainfall;
        }
        double averageRainfall = totalRainfall / numDays;

        System.out.printf("\nTotal Monthly Rainfall: %.2f mm\n", totalRainfall);
        System.out.printf("Average Daily Rainfall: %.2f mm\n", averageRainfall);

        // (iii) Counts and reports the number of “wet days” (rainfall greater than 30 mm).
        int wetDays = 0;
        for (double rainfall : dailyRainfall) {
            if (rainfall > 30) {
                wetDays++;
            }
        }
        System.out.printf("Number of Wet Days (> 30 mm): %d\n", wetDays);

        // (iv) Uses an if-else-if structure to classify the month
        System.out.print("Month Classification: ");
        if (totalRainfall <= 300) {
            System.out.println("Dry");
        } else if (totalRainfall > 300 && totalRainfall < 600) {
            System.out.println("Normal");
        } else { // totalRainfall >= 600
            System.out.println("Flood-risk");
        }
    }
}
