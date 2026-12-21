package CG_TIT_TRAINING;

import java.util.Scanner;

public class UniversityScoreConverter {

    public static void evaluateStanding(int m1, int m2, int m3) {
        double percentage = (m1 + m2 + m3) / 3.0;
        double score = percentage / 10.0;
        int minMark = Math.min(m1, Math.min(m2, m3));

        String standing;
        if (minMark < 40 || score < 4.0) {
            standing = "Fail";
        } else if (score >= 8.5 && minMark >= 50) {
            standing = "First Division with Distinction";
        } else if (score >= 6.0) {
            standing = "First Division";
        } else {
            standing = "Pass";
        }

        System.out.println("Percentage: " + percentage + "% | Score: " + score + "/10 | Standing: " + standing);
    }

    public static void main(String[] args) {
        evaluateStanding(92, 88, 90);

        Scanner sc = new Scanner(System.in);
        int m1 = sc.nextInt();
        int m2 = sc.nextInt();
        int m3 = sc.nextInt();
        evaluateStanding(m1, m2, m3);
    }
}
