package CG_TIT_TRAINING;

import java.util.Scanner;

public class WaterSupplyMeter_BILL {

    public static void calculateBill(int usage) {
        double usageCharge = 0;

        if (usage <= 20) {
            usageCharge = usage * 15;
        } else if (usage <= 50) {
            usageCharge = (20 * 15) + ((usage - 20) * 28);
        } else {
            usageCharge = (20 * 15) + (30 * 28) + ((usage - 50) * 42);
        }

        if (usage < 15) {
            double rebate = 100;
            double total = Math.max(0, usageCharge - rebate);
            System.out.println("Usage Charge: Rs " + usageCharge + " | Rebate: Rs " + rebate + " | Total: Rs " + total);
        } else if (usage > 60) {
            double levy = usageCharge * 0.12;
            double total = usageCharge + levy;
            System.out.println("Usage Charge: Rs " + usageCharge + " | Levy (12%): Rs " + levy + " | Total: Rs " + total);
        } else {
            System.out.println("Usage Charge: Rs " + usageCharge + " | Total: Rs " + usageCharge);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int usage = sc.nextInt();
        calculateBill(usage);
    }
}
