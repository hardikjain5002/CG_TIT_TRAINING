package CG_TIT_TRAINING;

import java.util.Scanner;

public class BestProfitStreak {

    public static int maxSubarraySum(int[] profits) {
        int currentSum = 0;
        int maxSum = Integer.MIN_VALUE;

        for (int profit : profits) {
            currentSum += profit;

            if (currentSum > maxSum) {
                maxSum = currentSum;
            }

            if (currentSum < 0) {
                currentSum = 0;
            }
        }

        return maxSum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] profits = new int[n];

        for (int i = 0; i < n; i++) {
            profits[i] = sc.nextInt();
        }

        System.out.println("Best Unbroken Streak Total: " + maxSubarraySum(profits));
    }
}
