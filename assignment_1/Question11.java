package assignment_1;

public class Question11 {

    static class Node {
        int data;
        Node prev;
        Node next;

        Node(int data) {
            this.data = data;
            this.prev = null;
            this.next = null;
        }
    }

    // Question 11: Traverse a doubly linked list in reverse
    public static void reverseTraverse(Node head) {

        if (head == null) {
            return;
        }

        Node current = head;

        while (current.next != null) {
            current = current.next;
        }

        System.out.print("Reverse List: ");

        while (current != null) {
            System.out.print(current.data + " ");
            current = current.prev;
        }

        System.out.println();
    }

    public static void main(String[] args) {

        Node first = new Node(10);
        Node second = new Node(20);
        Node third = new Node(30);
        Node fourth = new Node(40);

        first.next = second;

        second.prev = first;
        second.next = third;

        third.prev = second;
        third.next = fourth;

        fourth.prev = third;

        reverseTraverse(first);
    }
}
