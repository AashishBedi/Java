import java.util.LinkedList;
import java.util.Collections;

public class Rev2 {
    public static void main(String[] args) {
        // Initialize the framework's LinkedList
        LinkedList<Integer> ll = new LinkedList<Integer>();

        // Add elements
        ll.add(1);
        ll.add(2);
        ll.add(3);

        System.out.println("Original: " + ll);

        // Use the Collections framework to reverse it
        Collections.reverse(ll);

        System.out.println("Reversed: " + ll);
    }
}