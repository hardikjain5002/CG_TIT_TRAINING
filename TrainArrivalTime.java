package CG_TIT_TRAINING;

import java.util.Scanner;

public class TrainArrivalTime {

    public static void calculateArrival(int depHour, int depMin, int duration) {
        int totalMinutes = (depHour * 60 + depMin) + duration;

        int daysAhead = totalMinutes / 1440;
        int remainingMinutes = totalMinutes % 1440;

        int arrivalHour = remainingMinutes / 60;
        int arrivalMin = remainingMinutes % 60;

        String hh = (arrivalHour < 10 ? "0" : "") + arrivalHour;
        String mm = (arrivalMin < 10 ? "0" : "") + arrivalMin;

        System.out.println("Arrival Time: " + hh + ":" + mm + " (+" + daysAhead + " day)");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int depHour = sc.nextInt();
        int depMin = sc.nextInt();
        int duration = sc.nextInt();

        calculateArrival(depHour, depMin, duration);
    }
}
