package CG_TIT_TRAINING;

import java.util.Scanner;

public class ParcelPriorityAssigner {

    public static int calculateScore(boolean isFragile, boolean isPerishable, boolean isExpress, int distance) {
        int score = 0;
        score += isFragile ? 40 : 0;
        score += isPerishable ? 50 : 0;
        score += isExpress ? 30 : 0;
        score += (distance > 200) ? 20 : 0;
        return score;
    }

    public static String getPriorityTier(int score) {
        if (score >= 80) return "Tier-1 Urgent";
        if (score >= 40) return "Tier-2 Fast";
        return "Tier-3 Standard";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        boolean isFragile = sc.next().equalsIgnoreCase("Yes");
        boolean isPerishable = sc.next().equalsIgnoreCase("Yes");
        boolean isExpress = sc.next().equalsIgnoreCase("Yes");
        int distance = sc.nextInt();

        int score = calculateScore(isFragile, isPerishable, isExpress, distance);
        String tier = getPriorityTier(score);

        System.out.println("Priority Score: " + score + " | Tier: " + tier);
    }
}
