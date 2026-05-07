package q10;

class Node {
    int data;
    Node prev, next;
    Node(int d) { data = d; }
}

public class DoublyLinkedList {
    Node head = null;

    void insert(int data) {
        Node newNode = new Node(data);
        if (head == null) head = newNode;
        else {
            Node temp = head;
            while (temp.next != null) temp = temp.next;
            temp.next = newNode;
            newNode.prev = temp;
        }
    }

    void traverse() {
        Node temp = head, last = null;
        System.out.print("Forward: ");
        while (temp != null) {
            System.out.print(temp.data + " ");
            last = temp;
            temp = temp.next;
        }
        System.out.print("\nBackward: ");
        while (last != null) {
            System.out.print(last.data + " ");
            last = last.prev;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        DoublyLinkedList dll = new DoublyLinkedList();
        dll.insert(1);
        dll.insert(2);
        dll.insert(3);
        dll.traverse();
    }
}
