//import java.util.*;

public class LL {
    Node head;
    private int size;

    LL(){
        this.size = 0;
    }

    class Node{
        String data;
        Node next;

        Node(String data){
            this.data = data;
            this.next = null;
            size++;
        }
    }
    

    public void addFirst(String data){
        Node newNode = new Node(data);
        if(head == null){
            head = newNode;
            return;
        }

        newNode.next = head;
        head = newNode;
    }

    public  void addLast(String data){
        Node newNode = new Node(data);
        if(head == null){
            head = newNode;
            return;
        }

        Node currNode = head;
        while(currNode.next != null){
            currNode = currNode.next;
        }

        currNode.next = newNode;
    }

    public void deleteFirst(){
        if(head == null){
            System.out.println("List is empty");
            return;
        }
        
        size--;
        head = head.next;
        
    }

    public void deleteLast(){
        if(head == null){
            System.out.println("Empty list");
            return;
        }
        
        size--;
        //In case only 1 node is there
        if(head.next == null){
            head = null;
            return;
        }

        Node secondLast = head;
        Node lastNode = head.next;
        while(lastNode.next != null){
            lastNode = lastNode.next;
            secondLast = secondLast.next;
        }

        secondLast.next = null;
    }

    public void printList(){
        if(head == null){
            System.out.println("list is empty");
            return;
        }
        Node currNode = head;
        while(currNode != null){
            System.out.print(currNode.data + " -> ");
            currNode = currNode.next;
        }
        System.out.println("NULL");
    }

    public int getSize(){
        return size;
    }

    public static void main(String[] args){
        LL list = new LL();
        list.addFirst("this");
        list.addFirst("hi");
        list.addFirst("there");

        list.printList();
        System.out.println(list.getSize());

        list.addLast("gem");
        list.addLast("damnn");
        list.addLast("good");
        list.printList();

        list.deleteFirst();
        list.deleteLast();
        list.printList();
        System.out.println(list.getSize());
    }
}
