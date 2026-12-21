package CG_TIT_TRAINING;

import java.util.Scanner;

public class AccessRightsChecker {

    public static void checkPermissions(int code) {
         int VIEW = 1;
         int EDIT = 2;
         int DELETE = 4;


        String canView = ((code & VIEW) != 0) ? "Yes" : "No";
        String canEdit = ((code & EDIT) != 0) ? "Yes" : "No";
        String canDelete = ((code & DELETE) != 0) ? "Yes" : "No";

        System.out.println(
                code +" "+ canView +" "+  canEdit +" "+  canDelete);
    }

   static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int code = sc.nextInt();
        checkPermissions(code);

    }
}
