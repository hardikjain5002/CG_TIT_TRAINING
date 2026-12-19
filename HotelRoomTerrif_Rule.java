package CG_TIT_TRAINING;
import java.util.*;

public class HotelRoomTerrif_Rule {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        char room = sc.next().charAt(0);
        int nights = sc.nextInt();
        String peakseason = sc.next();
        String weekend = sc.next();
        String breakfast = sc.next();

        double baseRate = 0;

        if (room == 'S') {
            baseRate = 2500;
        } else if (room == 'D') {
            baseRate = 4000;
        } else if (room == 'U') {
            baseRate = 7000;
        }

        double nRate = baseRate;

        if (peakseason.equals("Yes")) {
            nRate = nRate + (baseRate * 0.25);
        }

        if (weekend.equals("Yes")) {
            nRate = nRate + 500;
        }

        if (breakfast.equals("Yes")) {
            nRate = nRate + 350;
        }

        double totalBill = nRate * nights;

        System.out.println( nRate);
        System.out.println(nights + " " + totalBill);


    }
}

