package assignment_1;

public class Question7 {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // Question 7: Search for an element and return its position
    public static int search(Node head, int value) {

        Node current = head;
        int position = 0;

        while (current != null) {

            if (current.data == value) {
                return position;
            }

            current = current.next;
            position++;
        }

        return -1;
    }

    public static void main(String[] args) {

        Node head = new Node(10);
        head.next = new Node(20);
        head.next.next = new Node(30);
        head.next.next.next = new Node(40);

        int result = search(head, 30);

        System.out.println("Element position: " + result);
    }
}
