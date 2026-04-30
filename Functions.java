import java.util.*;
class Functions{

    public static float convertToFahrenheit(float c){
        float result = ((c*9/5) + 32);
        return result;
        
    }

    public static int factorial(int n){
        if (n < 0) {
            throw new IllegalArgumentException("Number must be non-negative");
        }
        else if(n == 0 || n == 1){
            return 1;
        }
        else{
            return (n*factorial(n-1));
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter num: ");
        int num = sc.nextInt();
        int fact = factorial(num);
        System.out.println(fact);

        sc.close();
        /* 
        System.out.print("Enter celsius: ");
        float celsius = sc.nextFloat();
        sc.close();
        System.out.print("Result temperature in Fahrenheit: ");
        float res = convertToFahrenheit(celsius);
        System.out.println(res);
        */
    }
}