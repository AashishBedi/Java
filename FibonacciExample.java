public class FibonacciExample {
    public static void printFibonacci(int count) {
        int n1 = 0, n2 = 1;
        System.out.print("Fibonacci Series (" + count + " terms): " + n1 + " " + n2);

        for (int i = 2; i < count; i++) {
            int n3 = n1 + n2;
            System.out.print(" " + n3);
            n1 = n2;
            n2 = n3;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int terms = 10;
        printFibonacci(terms);
    }
}