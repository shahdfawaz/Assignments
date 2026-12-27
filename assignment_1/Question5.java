package assignment_1;

public class Question5 {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // Question 5: Concatenate two linked lists
    public static Node concatenate(Node first, Node second) {

        if (first == null) {
            return second;
        }

        Node current = first;

        while (current.next != null) {
            current = current.next;
        }

        current.next = second;

        return first;
    }

    public static void printList(Node head) {

        Node current = head;

        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }

        System.out.println();
    }

    public static void main(String[] args) {

        Node first = new Node(10);
        first.next = new Node(20);
        first.next.next = new Node(30);

        Node second = new Node(40);
        second.next = new Node(50);

        Node result = concatenate(first, second);

        System.out.print("Concatenated List: ");
        printList(result);
    }
}