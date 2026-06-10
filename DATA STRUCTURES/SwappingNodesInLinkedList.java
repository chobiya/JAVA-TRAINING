import java.util.*;

class Node {
    int val;
    Node next;

    Node(int val) {
        this.val = val;
        this.next = null;
    }
}

public class SwappingNodesInLinkedList {

    static Node swapNodes(Node head, int k) {

        Node first = head;

        // Find kth node from beginning
        for (int i = 1; i < k; i++) {
            first = first.next;
        }

        Node second = head;
        Node temp = first;

        // Find kth node from end
        while (temp.next != null) {
            temp = temp.next;
            second = second.next;
        }

        // Swap values
        int t = first.val;
        first.val = second.val;
        second.val = t;

        return head;
    }

    static void display(Node head) {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Node head = null;
        Node tail = null;

        for (int i = 0; i < n; i++) {
            int val = sc.nextInt();

            Node newNode = new Node(val);

            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                tail = newNode;
            }
        }

        int k = sc.nextInt();

        head = swapNodes(head, k);

        display(head);

        sc.close();
    }
}