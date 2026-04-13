package com.knapsack;


public class KnapsackSolver {

   
    public static int solve(int[] weights, int[] values, int capacity, int n) {

        // dp[i][w] = max importance using first i items with capacity w
        int[][] dp = new int[n + 1][capacity + 1];

        // Fill the DP table row by row
        for (int i = 1; i <= n; i++) {
            for (int w = 0; w <= capacity; w++) {

                // Option 1: Don't include item i
                dp[i][w] = dp[i - 1][w];

                // Option 2: Include item i (only if it fits)
                if (weights[i - 1] <= w) {
                    int withItem = dp[i - 1][w - weights[i - 1]] + values[i - 1];
                    if (withItem > dp[i][w]) {
                        dp[i][w] = withItem;  // Take the better option
                    }
                }
            }
        }

        // The answer is in the bottom-right cell
        return dp[n][capacity];
    }

    
    public static boolean[] getSelectedItems(int[] weights, int[] values,
                                              int capacity, int n) {

        int[][] dp = new int[n + 1][capacity + 1];

        // Rebuild DP table (same as solve())
        for (int i = 1; i <= n; i++) {
            for (int w = 0; w <= capacity; w++) {
                dp[i][w] = dp[i - 1][w];
                if (weights[i - 1] <= w) {
                    int withItem = dp[i - 1][w - weights[i - 1]] + values[i - 1];
                    if (withItem > dp[i][w]) {
                        dp[i][w] = withItem;
                    }
                }
            }
        }

        // Traceback: start from dp[n][capacity] and go upwards
        boolean[] selected = new boolean[n];
        int w = capacity;

        for (int i = n; i >= 1; i--) {
            // If value changed from the row above, item i was included
            if (dp[i][w] != dp[i - 1][w]) {
                selected[i - 1] = true;    // Mark item as selected
                w -= weights[i - 1];        // Reduce remaining capacity
            }
        }

        return selected;
    }

    // -------------------------------------------------------
    // main() - demo with hardcoded 12 books
    // -------------------------------------------------------
    public static void main(String[] args) {

        // 12 Books: weights in kg, values = importance score
        String[] bookNames = {
            "Mathematics",    "Physics",     "Chemistry",   "Biology",
            "History",        "Geography",   "English",     "Computer Science",
            "Economics",      "Philosophy",  "Psychology",  "Literature"
        };

        int[] weights = { 2, 3, 1, 4, 2, 3, 1, 5, 2, 3, 2, 4 };
        int[] values  = { 8, 9, 5, 7, 6, 8, 4, 10, 7, 6, 5, 9 };

        int capacity = 10;  // Bag capacity in kg
        int n = weights.length;

        System.out.println("==============================================");
        System.out.println("   0/1 Knapsack Problem Solver - 12 Books   ");
        System.out.println("==============================================");
        System.out.println("Bag Capacity : " + capacity + " kg");
        System.out.println("Total Books  : " + n);
        System.out.println();

        // Print all books
        System.out.printf("%-5s %-20s %-12s %-12s%n",
                          "No.", "Book Name", "Weight(kg)", "Importance");
        System.out.println("----------------------------------------------");
        for (int i = 0; i < n; i++) {
            System.out.printf("%-5d %-20s %-12d %-12d%n",
                              (i + 1), bookNames[i], weights[i], values[i]);
        }
        System.out.println();

        // Solve the problem
        int maxImportance = solve(weights, values, capacity, n);
        boolean[] selected = getSelectedItems(weights, values, capacity, n);

        // Print results
        System.out.println("==============================================");
        System.out.println("              OPTIMAL SOLUTION               ");
        System.out.println("==============================================");
        System.out.println("Maximum Importance : " + maxImportance);
        System.out.println();
        System.out.println("Selected Books:");
        System.out.printf("%-5s %-20s %-12s %-12s%n",
                          "No.", "Book Name", "Weight(kg)", "Importance");
        System.out.println("----------------------------------------------");

        int totalWeight = 0;
        int totalValue  = 0;
        for (int i = 0; i < n; i++) {
            if (selected[i]) {
                System.out.printf("%-5d %-20s %-12d %-12d%n",
                                  (i + 1), bookNames[i], weights[i], values[i]);
                totalWeight += weights[i];
                totalValue  += values[i];
            }
        }

        System.out.println("----------------------------------------------");
        System.out.printf("%-5s %-20s %-12d %-12d%n",
                          "", "TOTAL", totalWeight, totalValue);
        System.out.println("==============================================");
    }
}
