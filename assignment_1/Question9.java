package assignment_1;

public class Question9 {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // Question 9: Remove a node at a specific position
    public static Node removeAtPosition(Node head, int position) {

        if (position < 0 || head == null) {
            throw new IndexOutOfBoundsException("Invalid position");
        }

        if (position == 0) {
            return head.next;
        }

        Node current = head;

        for (int i = 0; i < position - 1; i++) {

            if (current.next == null) {
                throw new IndexOutOfBoundsException("Invalid position");
            }

            current = current.next;
        }

        if (current.next == null) {
            throw new IndexOutOfBoundsException("Invalid position");
        }

        current.next = current.next.next;

        return head;
    }

    public static void printList(Node head) {

        while (head != null) {
            System.out.print(head.data + " ");
            head = head.next;
        }

        System.out.println();
    }

    public static void main(String[] args) {

        Node head = new Node(10);
        head.next = new Node(20);
        head.next.next = new Node(30);
        head.next.next.next = new Node(40);

        head = removeAtPosition(head, 1);

        System.out.print("List after deletion: ");
        printList(head);
    }
}
