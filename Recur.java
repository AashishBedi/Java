import java.util.*;

public class Recur{
    public static int power(int x, int n) {
        if (n == 0) {
            return 1;
        }
        if (x == 0) {
            return 0;
        }
        int xPownm1 = power(x, n - 1);
        int xPown = x * xPownm1;
        return xPown;
    }

    public static int Fibonacci(int n){
        if(n<=0){
            return 0;
        }
        else if(n == 1){
            return 1;
        }
        return Fibonacci(n-1) + Fibonacci(n-2);
    }

    public static void printFibonacciSeries(int n) {
        int a = 0, b = 1;
        for (int i = 0; i <= n; i++) {
            System.out.print(a + " ");
            int next = a + b;
            a = b;
            b = next;
        }
    }

    public static int factorial(int n){
        if(n == 0 || n == 1){
            return 1;
        }
        return n*factorial(n-1);
    }
    public static int SumOfN(int n){
        if(n<=0){
            return 0;
        }
        else{
            return n + SumOfN(n-1);
        }
    }

    public static void PrintNumbers(int n){
        if(n<=0){
            return;
        }
        else{
            PrintNumbers(n-1);
            System.out.println(n);
            
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        printFibonacciSeries(num);

        //System.out.println(res);
        sc.close();
    }
}