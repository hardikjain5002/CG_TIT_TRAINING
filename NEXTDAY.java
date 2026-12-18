package CG_TIT_TRAINING;

import java.util.*;
public class NEXTDAY {
    public static void main(String[]args){
        Scanner sc= new Scanner(System.in);
        
        int day=sc.nextInt();
        int month=sc.nextInt(); 
        int year=sc.nextInt();
        int days=0;
        switch(month){
            case 1: case 3: case 5: case 7: case 8: case 10: case 12 :
                days=31;
                break;
            case 4: case 6: case 9: case 11: 
            days=30;
            break;  
           
            case 2: 
            if(year%400==0 ||(year % 4==0 && year % 100 !=0)){
                days=29;
            }else {
                days=28;
            }
            break;
        }

        if(day<days){
            day++;
        }
        else{
            day=1;
            if(month==12){
                month=1;
                year++;
            }else{
                month++;
            }
        }
        System.out.println(day +" "+ month +" "+  year);
        sc.close();
      }

    
}
