import java.util.*;

public class Strings {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        // 1. Basic Input & Output (Using sc.nextLine() for full sentences)
        System.out.println("--- Basic Input ---");
        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine();
        System.out.println("You entered: " + sentence);
        System.out.println("Length of input: " + sentence.length());

        // 2. Comparison Logic
        System.out.println("\n--- Comparison ---");
        String s1 = "Tony";
        String s2 = "Tony";
        if(s1.equals(s2)) {
            System.out.println("Strings are equal using .equals()");
        }

        // 3. Homework 1: Cumulative Length
        System.out.println("\n--- Homework 1: Cumulative Length ---");
        System.out.print("Enter array size: ");
        int size = sc.nextInt();
        String array[] = new String[size];
        int totLength = 0;
        for(int i=0; i<size; i++) {
            array[i] = sc.next();
            totLength += array[i].length();
        }
        System.out.println("Cumulative length: " + totLength);

        // 4. Homework 2: Replace 'e' with 'i'
        System.out.println("\n--- Homework 2: Character Replacement ---");
        System.out.print("Enter a string with 'e': ");
        String str = sc.next();
        String result = "";
        for(int i=0; i<str.length(); i++) {
            if(str.charAt(i) == 'e') {
                result += 'i';
            } else {
                result += str.charAt(i);
            }
        }
        System.out.println("Result: " + result);

        // 5. Homework 3: Username from Email
        System.out.println("\n--- Homework 3: Email Trimming ---");
        System.out.print("Enter your email: ");
        String email = sc.next();
        String userName = "";
        for(int i=0; i<email.length(); i++) {
            if(email.charAt(i) == '@') {
                break;
            } else {
                userName += email.charAt(i);
            }
        }
        System.out.println("Username: " + userName);

        sc.close();
    }
}