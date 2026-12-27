package assignment_1;

public class Question15 {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // Question 15: Search for an element in a circular linked list
    public static int search(Node head, int value) {

        if (head == null) {
            return -1;
        }

        Node current = head;
        int position = 0;

        do {

            if (current.data == value) {
                return position;
            }

            current = current.next;
            position++;

        } while (current != head);

        return -1;
    }

    public static void main(String[] args) {

        Node head = new Node(10);
        head.next = new Node(20);
        head.next.next = new Node(30);
        head.next.next.next = head;

        int result = search(head, 30);

        System.out.println("Element position: " + result);
    }
}
