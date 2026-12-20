import java.util.Stack;

public class ReverseLinkedListUsingStack {
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head;

    public void add(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
    }

    // Reverse linked list using a Stack
    public void reverseUsingStack() {
        if (head == null || head.next == null) {
            return;
        }

        Stack<Node> stack = new Stack<>();
        Node current = head;

        // Step 1: Push all nodes onto the stack
        while (current != null) {
            stack.push(current);
            current = current.next;
        }

        // Step 2: Pop nodes to rebuild links in reverse order
        head = stack.pop();
        current = head;
        while (!stack.isEmpty()) {
            current.next = stack.pop();
            current = current.next;
        }
        current.next = null;
    }

    public void display() {
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        ReverseLinkedListUsingStack list = new ReverseLinkedListUsingStack();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);

        System.out.print("Original List: ");
        list.display();

        list.reverseUsingStack();

        System.out.print("Reversed List: ");
        list.display();
    }
}
