package Arrays;
import java.util.*;
import java.util.Arrays;

class OneDarray{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of the array: ");
        int size = sc.nextInt();

        int[] marks = new int[size];
        System.out.println("Enter array elements below: ");
        for(int i=0; i<size; i++){
            System.out.print("Enter " + i + " element= ");
            marks[i] = sc.nextInt();
        }
        
        System.out.print("Marks: ");
        for(int i=0; i<size; i++){
            System.out.print(marks[i] + " ");
        }
        System.out.println();

        Arrays.sort(marks);
        System.out.println("Sorted array is: " + java.util.Arrays.toString(marks));

        sc.close();
    }
}