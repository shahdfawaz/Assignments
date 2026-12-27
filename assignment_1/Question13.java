package assignment_1;

public class Question13 {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // Question 13: Insert a node at a specific position
    public static Node insert(Node head, int value, int position) {

        if (position < 0) {
            throw new IndexOutOfBoundsException("Invalid position");
        }

        Node newNode = new Node(value);

        if (head == null) {

            if (position != 0) {
                throw new IndexOutOfBoundsException("Invalid position");
            }

            newNode.next = newNode;
            return newNode;
        }

        if (position == 0) {

            Node last = head;

            while (last.next != head) {
                last = last.next;
            }

            newNode.next = head;
            last.next = newNode;

            return newNode;
        }

        Node current = head;

        for (int i = 0; i < position - 1; i++) {

            if (current.next == head) {
                throw new IndexOutOfBoundsException("Invalid position");
            }

            current = current.next;
        }

        newNode.next = current.next;
        current.next = newNode;

        return head;
    }

    public static void printList(Node head) {

        if (head == null) {
            return;
        }

        Node current = head;

        do {
            System.out.print(current.data + " ");
            current = current.next;
        } while (current != head);

        System.out.println();
    }

    public static void main(String[] args) {

        Node head = new Node(10);
        head.next = new Node(20);
        head.next.next = new Node(30);
        head.next.next.next = head;

        head = insert(head, 15, 1);

        System.out.print("Circular List: ");
        printList(head);
    }
}
