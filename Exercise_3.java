// Time Complexity: O(n), where n is the number of nodes in the linked list.
// Space Complexity: O(1), as we only use two pointers.

// Approach: Initialize slow and fast pointers to head. Move slow by one
// node and fast by two nodes in each iteration. When fast reaches the
// end of the linked list, slow will be pointing to the middle node.
// Print the value of the middle node.

class LinkedList {
    Node head;

    class Node {
        int data;
        Node next;

        Node(int d) {
            data = d;
            next = null;
        }
    }

    void printMiddle() {
        if (head == null) {
            return;
        }

        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        System.out.println("Middle element is " + slow.data);
    }

    public void push(int new_data) {
        Node new_node = new Node(new_data);
        new_node.next = head;
        head = new_node;
    }

    public void printList() {
        Node tnode = head;

        while (tnode != null) {
            System.out.print(tnode.data + "->");
            tnode = tnode.next;
        }

        System.out.println("NULL");
    }

    public static void main(String[] args) {
        LinkedList llist = new LinkedList();

        for (int i = 15; i > 0; i--) {
            llist.push(i);
            llist.printList();
            llist.printMiddle();
        }
    }
}
