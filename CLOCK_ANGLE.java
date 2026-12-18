package CG_TIT_TRAINING;
import java.util.*;
public class CLOCK_ANGLE {
    public static void main(String[]args){
        Scanner sc= new Scanner(System.in);
        int hour=sc.nextInt();
        int minute=sc.nextInt();
        double h_angle =(hour%12)*30 + (minute*0.5);
        double m_angle=minute*6;
        double diff= Math.abs(h_angle-m_angle);
        if(diff>180)diff=360-diff;
        System.out.println(diff);
    }

}
