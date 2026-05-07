package q9;

class Node {
  int data;
  Node next;

  Node(int d) {
    data = d;
    next = null;
  }
}

public class SinglyLinkedList {
  Node head = null;

  void insert(int data) {
    Node newNode = new Node(data);
    if (head == null)
      head = newNode;
    else {
      Node temp = head;
      while (temp.next != null)
        temp = temp.next;
      temp.next = newNode;
    }
  }

  void delete(int key) {
    Node temp = head, prev = null;
    if (temp != null && temp.data == key) {
      head = temp.next;
      return;
    }
    while (temp != null && temp.data != key) {
      prev = temp;
      temp = temp.next;
    }
    if (temp == null)
      return;
    prev.next = temp.next;
  }

  void display() {
    Node temp = head;
    while (temp != null) {
      System.out.print(temp.data + " -> ");
      temp = temp.next;
    }
    System.out.println("NULL");
  }

  public static void main(String[] args) {
    SinglyLinkedList list = new SinglyLinkedList();
    list.insert(10);
    list.insert(20);
    list.insert(30);
    list.display();
    list.delete(20);
    list.display();
  }
}
