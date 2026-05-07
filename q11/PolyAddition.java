package q11;

class Node {
    int coeff, exp;
    Node next;
    Node(int c, int e) { coeff = c; exp = e; next = null; }
}

public class PolyAddition {
    static Node add(Node p1, Node p2) {
        Node dummy = new Node(0, 0);
        Node curr = dummy;
        while (p1 != null && p2 != null) {
            if (p1.exp > p2.exp) {
                curr.next = new Node(p1.coeff, p1.exp);
                p1 = p1.next;
            } else if (p1.exp < p2.exp) {
                curr.next = new Node(p2.coeff, p2.exp);
                p2 = p2.next;
            } else {
                curr.next = new Node(p1.coeff + p2.coeff, p1.exp);
                p1 = p1.next; p2 = p2.next;
            }
            curr = curr.next;
        }
        while (p1 != null) { curr.next = new Node(p1.coeff, p1.exp); p1 = p1.next; curr = curr.next; }
        while (p2 != null) { curr.next = new Node(p2.coeff, p2.exp); p2 = p2.next; curr = curr.next; }
        return dummy.next;
    }

    static void display(Node p) {
        while (p != null) {
            System.out.print(p.coeff + "x^" + p.exp + (p.next != null ? " + " : ""));
            p = p.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Node p1 = new Node(5, 2); p1.next = new Node(4, 1);
        Node p2 = new Node(6, 2); p2.next = new Node(3, 0);
        System.out.print("P1: "); display(p1);
        System.out.print("P2: "); display(p2);
        System.out.print("Sum: "); display(add(p1, p2));
    }
}
