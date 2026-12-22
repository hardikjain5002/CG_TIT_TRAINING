package CG_TIT_TRAINING;

import java.util.Scanner;

public class ExactChangeCoin {

    public static int ExactChangeCoin(int rs) {
        int[] denominations = {500, 200, 100, 50, 20, 10, 5, 2, 1};
        int remaining = rs;
        int totalNotesAndCoins = 0;
        boolean first = true;

        for (int note : denominations) {
            int count = remaining / note;
            if (count > 0) {
                if (!first) {
                    System.out.print(" | ");
                }
                System.out.print(note + "x" + count);
                first = false;
                remaining %= note;
                totalNotesAndCoins += count;
            }
        }
        System.out.println();
        return totalNotesAndCoins;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int paid = sc.nextInt();
        int ticketFare = sc.nextInt();

        int changeOwed = paid - ticketFare;
        System.out.println("Change Owed: Rs " + changeOwed);
        ExactChangeCoin(changeOwed);
    }
}
