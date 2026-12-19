package CG_TIT_TRAINING;

import java.util.Scanner;

public class SlabCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double income = sc.nextDouble();

        double remainingIncome = income;
        double tax = 0;

        // Slab 4: 12 Lakh above (15%)
        if (remainingIncome > 1200000) {
            tax += (remainingIncome - 1200000) * 0.15;
            remainingIncome = 1200000;
        }

        // Slab 3: 7 Lakh  to 12 Lakh (10%)
        if (remainingIncome > 700000) {
            tax += (remainingIncome - 700000) * 0.10;
            remainingIncome = 700000;
        }

        // Slab 2: 3 Lakh to  7 Lakh (5%)
        if (remainingIncome > 300000) {
            tax += (remainingIncome - 300000) * 0.05;
        }


        double cess = tax * 0.04;
        double totalTax = tax + cess;
        double netIncome = income - totalTax;

        System.out.println("Base Tax : Rs" + tax);
        System.out.println("Cess (4%) : Rs" + cess);
        System.out.println("Total Tax : Rs" +  totalTax);
        System.out.println("Net Take-Home : Rs "+ netIncome);

    }
}
