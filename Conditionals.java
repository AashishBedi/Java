import java.util.*;

public class Conditionals {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter button: ");
        int button = sc.nextInt();

        switch (button) {
            case 1:
                System.out.println("Hello");
                break;
            case 2:
                System.out.println("Namaste");
                break;
            case 3:
                System.out.println("Bonjour");
                break;
            default:
                System.out.println("Invalid button");
        }
        /*
         * System.out.print("Enter age: ");
         * int age = sc.nextInt();
         * 
         * if (age <3){
         * System.out.println("Infant");
         * }
         * else if(age >3 && age<13){
         * System.out.println("Child");
         * }
         * else if(age>13 && age<18){
         * System.out.println("Teenager");
         * }
         * else{
         * System.out.println("Adult");
         * }
         */
        sc.close();
    }
}
