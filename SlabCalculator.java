package CG_TIT_TRAINING;

import java.util.Scanner;
public class SlabCalculator {
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);
        double income=sc.nextDouble();
        double tax=0;
        double cess;
        double totalTax;
        double netIncome;
        if(income>1200000){
            tax=20000+50000+(income-1200000)*0.15;
        }else if(income>700000){
            tax=20000+(income-700000)*0.10;
        }
        else if(income>300000){
            tax=(income-300000)*0.05;
        }
        cess=tax*0.04;
        totalTax=tax+cess;
        netIncome=income-totalTax;
        System.out.println(tax);
        System.out.println(cess);
        System.out.println(netIncome);
        sc.close();
    }
    
}
