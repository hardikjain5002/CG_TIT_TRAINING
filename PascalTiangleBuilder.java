package CG_TIT_TRAINING;

import java.util.Scanner;

public class PascalTiangleBuilder {
    public static void printpascal(int rows){
        int [][] triangle=new int[rows][rows];
        for(int r=0;r<rows;r++){
            triangle[r][0]=1;
            triangle[r][r]=1;
            for(int c=1;c<r;c++) {
                triangle[r][c] = triangle[r - 1][c - 1] + triangle[r - 1][c];
            }
             for(int c=0;c<=r;c++){
                 System.out.println(triangle[r][c]);
                 if(c<r){
                     System.out.print(" ");
                 }
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rows = sc.nextInt();

        printpascal(rows);
}}
