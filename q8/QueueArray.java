package q8;

import java.util.Scanner;

class Queue {
  int front = 0, rear = -1, size = 0, max = 5;
  int[] q = new int[max];

  void insert(int x) {
    if (size == max) {
      System.out.println("Queue Overflow");
    } else {
      rear = (rear + 1) % max;
      q[rear] = x;
      size++;
      System.out.println(x + " inserted");
    }
  }

  void delete() {
    if (size == 0) {
      System.out.println("Queue Underflow");
    } else {
      System.out.println(q[front] + " deleted");
      front = (front + 1) % max;
      size--;
    }
  }

  void display() {
    if (size == 0) {
      System.out.println("Queue is empty");
    } else {
      System.out.print("Queue: ");
      for (int i = 0; i < size; i++) {
        System.out.print(q[(front + i) % max] + " ");
      }
      System.out.println();
    }
  }
}

public class QueueArray {
  public static void main(String[] args) {
    Queue qu = new Queue();
    Scanner sc = new Scanner(System.in);
    int choice;
    do {
      System.out.println("\n1. Insert\n2. Delete\n3. Display\n4. Exit");
      choice = sc.nextInt();
      switch (choice) {
        case 1:
          qu.insert(sc.nextInt());
          break;
        case 2:
          qu.delete();
          break;
        case 3:
          qu.display();
          break;
      }
    } while (choice != 4);
    sc.close();
  }
}
