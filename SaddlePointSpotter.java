package CG_TIT_TRAINING;

import java.util.Scanner;

public class SaddlePointSpotter {

    public static void findSaddlePoint(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        boolean found = false;

        for (int i = 0; i < rows; i++) {
            int rowMin = grid[i][0];
            int colIndex = 0;

            for (int j = 1; j < cols; j++) {
                if (grid[i][j] < rowMin) {
                    rowMin = grid[i][j];
                    colIndex = j;
                }
            }

            boolean isColMax = true;
            for (int k = 0; k < rows; k++) {
                if (grid[k][colIndex] > rowMin) {
                    isColMax = false;
                    break;
                }
            }

            if (isColMax) {
                System.out.println("Saddle Point: " + rowMin + " at (Row " + (i + 1) + ", Col " + (colIndex + 1) + ")");
                found = true;
            }
        }

        if (!found) {
            System.out.println("No Saddle Point Found");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rows = sc.nextInt();
        int cols = sc.nextInt();

        int[][] grid = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                grid[i][j] = sc.nextInt();
            }
        }

        findSaddlePoint(grid);
    }
}
