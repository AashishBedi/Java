import java.util.*;

class Loops{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int n = sc.nextInt();
        /* 
        // For loop
        for(int i = 1; i<=n; i++){
            System.out.println(i);
        }

        //while loop
        int i = 1;
        while(i<=n){
            System.out.println(i);
            i++;
        }

        //do while loop
        int i = 1;
        do{
            System.out.println(i);
            i++;
        }while(i<=n);

        //print sum of first n natural numbers
        int sum = 0;
        for(int i = 1; i<=n; i++){
            sum += i;
        }
        System.out.println("Sum of first " + n + " natural numbers is " + sum);
        */

        //print table of n
        for (int i=0; i<=10; i++){
            System.out.println(n + " * " + i + " = " + n*i);
        }
        sc.close();
    }
}