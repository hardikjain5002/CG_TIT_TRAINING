package CG_TIT_TRAINING;

import java.util.*;

public class SmartThermostatProblem {

    public static String ModeSelector(char season, int temp) {
        String mode = "";

        switch (season) {
            case 'S' -> {
                if (temp > 28) {
                    mode = "High Cool";
                } else if (temp >= 23 && temp <= 28) {
                    mode = "Eco Cool";
                } else{
                    mode = "Fan Only";
                }
            }
            case 'W' -> {
                if (temp < 16) {
                    mode = "High Heat";
                } else if (temp >= 16 && temp <= 22) {
                    mode = "Eco Heat";
                } else {
                    mode = "Fan Only";
                }
            }
            default -> mode = "Invalid Season";
        }

        if (season == 'S') {
            System.out.println("Summer");
        } else if (season == 'W') {
            System.out.println("Winter");
        }

        return mode;
    }

    public static void main(String args[]) {
        char c = 'S';
        int temp = 26;
        System.out.println(ModeSelector(c, temp));
    }
}
