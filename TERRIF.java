package CG_TIT_TRAINING;

import java.util.*;

public class TERRIF {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        char zone = sc.next().charAt(0);
        double weight = sc.nextDouble();
        String hazardous = sc.next();
        String priority = sc.next();

        int rate = 0;

        switch (Character.toUpperCase(zone)) {
            case 'N': rate = 12; break;
            case 'S': rate = 15; break;
            case 'E': rate = 18; break;
            case 'W': rate = 14; break;
            default:
                System.out.println("Invalid Zone");
                sc.close();
                return;
        }

        double base = weight * rate;

        double heavy = 0;
        if (weight > 50) {
            heavy = base * 0.10;
        }

        double hazardFee = 0;
        if (hazardous.equalsIgnoreCase("Yes")) {
            hazardFee = 500;
        }

        double total = base + heavy + hazardFee;

        if (priority.equalsIgnoreCase("Yes")) {
            total = total * 1.25;
        }

        System.out.println("Zone Base Charge  : Rs " + base);
        System.out.println("Heavy Fee (10%)   : Rs " + heavy);
        System.out.println("Hazard Escort Fee : Rs " + hazardFee);
        System.out.println("Priority Total    : Rs " + total);

        sc.close();
    }
}