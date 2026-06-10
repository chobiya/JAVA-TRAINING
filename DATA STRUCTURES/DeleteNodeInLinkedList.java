import java.util.*;

class Node {
    int val;
    Node next;

    Node(int val) {
        this.val = val;
        this.next = null;
    }
}

public class DeleteNodeInLinkedList {

    static void deleteNode(Node node) {
        node.val = node.next.val;
        node.next = node.next.next;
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

        int deleteValue = sc.nextInt();

        Node temp = head;

        while (temp != null) {
            if (temp.val == deleteValue) {
                deleteNode(temp);
                break;
            }
            temp = temp.next;
        }

        display(head);

        sc.close();
    }
}