package Arrays;
import java.util.*;
public class TwoDArray {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int rows, cols;
        System.out.print("Enter rows: ");
        rows = sc.nextInt();

        System.out.print("Enter cols: ");
        cols = sc.nextInt();

        int val;
        System.out.print("Enter val: ");
        val = sc.nextInt();

        int[][] matrix = new int[rows][cols];
        System.out.println("Enter elements of the matrix ");
        for(int i=0; i<rows; i++){
            for(int j = 0; j<cols; j++){
                matrix[i][j] = sc.nextInt();
            }
        }
        System.out.println();
        /* 
        System.out.println("Matrix elements are: ");
        for(int i=0; i<rows; i++){
            for(int j=0; j<cols; j++){
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
        */

        boolean isFound = false;
       for(int i=0; i<rows; i++){
            for(int j=0; j<cols; j++){
                if(matrix[i][j] == val){
                    System.out.println("Value found at: (" + i + ", " + j + ")");
                    isFound = true;
                }
            }
        }
        if(!isFound){
            System.out.println("Element not present in the matrix");
        }

        sc.close();
    }
}
