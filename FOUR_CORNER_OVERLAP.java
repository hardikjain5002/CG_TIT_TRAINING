package CG_TIT_TRAINING;
import java.util.*;
public class FOUR_CORNER_OVERLAP {
    static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        int x1=sc.nextInt();
        int y1=sc.nextInt();
        int x2=sc.nextInt();
        int y2=sc.nextInt();
        int x3=sc.nextInt();
        int y3=sc.nextInt();
        int x4=sc.nextInt();
        int y4=sc.nextInt();
        int width=Math.min(x2,x4)-Math.max(x1,x3);
        int heigth=Math.min(y2,y4)-Math.max(y1,y3);

        if(width>0&& heigth>0) System.out.println("yes");

        else System.out.println("NO");
        System.out.println(width*heigth);
}}
