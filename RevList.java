
public class RevList {
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    Node head;
    public void reverseList() {
       if(head == null || head.next == null) {
           return;
       }


       Node prevNode = head;
       Node currNode = head.next;
       while(currNode != null) {
           Node nextNode = currNode.next;
           currNode.next = prevNode;
           prevNode = currNode;
           currNode = nextNode;
       }
       head.next = null;
       head = prevNode;
   }

    public void addFirst(int data) {
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
    }

    public void printList() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

   public static void main(String[] args){
    RevList list = new RevList();
    list.addFirst(3);
    list.addFirst(2);
    list.addFirst(1);

    System.out.println("Original List:");
    list.printList();

    list.reverseList();

    System.out.println("Reversed List:");
    list.printList();
}

}
