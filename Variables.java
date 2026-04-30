import java.util.*;

public class Variables {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Base
        int a = sc.nextInt(); 
        int b = sc.nextInt(); 
        int sum = a + b; 
        System.out.println(sum);

        // Integer
        System.out.print("Enter integer: ");
        int intVal = sc.nextInt();

        // Float
        System.out.print("Enter float: ");
        float floatVal = sc.nextFloat();

        // Double
        System.out.print("Enter double: ");
        double doubleVal = sc.nextDouble();

        // Long
        System.out.print("Enter long: ");
        long longVal = sc.nextLong();

        // Short
        System.out.print("Enter short: ");
        short shortVal = sc.nextShort();

        // Byte
        System.out.print("Enter byte: ");
        byte byteVal = sc.nextByte();

        // Boolean
        System.out.print("Enter boolean (true/false): ");
        boolean boolVal = sc.nextBoolean();

        // Character
        System.out.print("Enter character: ");
        char charVal = sc.next().charAt(0);

        // String (single word)
        System.out.print("Enter single word: ");
        String word = sc.next();

        // String (full line)
        sc.nextLine(); // consume leftover newline
        System.out.print("Enter full sentence: ");
        String line = sc.nextLine();

        // OUTPUT SECTION
        System.out.println("\n--- Output ---");
        System.out.println("Integer: " + intVal);
        System.out.println("Float: " + floatVal);
        System.out.println("Double: " + doubleVal);
        System.out.println("Long: " + longVal);
        System.out.println("Short: " + shortVal);
        System.out.println("Byte: " + byteVal);
        System.out.println("Boolean: " + boolVal);
        System.out.println("Character: " + charVal);
        System.out.println("Word: " + word);
        System.out.println("Sentence: " + line);

        sc.close();
    }
}