package q5;

import java.util.Scanner;

class Stack {
  private int max;
  private int top;
  private int[] a;

  Stack(int size) {
    max = size;
    top = -1;
    a = new int[max];
  }

  boolean isEmpty() {
    return (top < 0);
  }

  boolean isFull() {
    return (top >= (max - 1));
  }

  boolean push(int x) {
    if (isFull()) {
      System.out.println("Stack Overflow! Cannot push " + x);
      return false;
    } else {
      a[++top] = x;
      System.out.println(x + " pushed into stack");
      return true;
    }
  }

  int pop() {
    if (isEmpty()) {
      System.out.println("Stack Underflow! Cannot pop");
      return -1;
    } else {
      return a[top--];
    }
  }

  int peek() {
    if (isEmpty()) {
      System.out.println("Stack is empty");
      return -1;
    } else {
      return a[top];
    }
  }

  void display() {
    if (isEmpty()) {
      System.out.println("Stack is empty");
    } else {
      System.out.print("Stack elements: ");
      for (int i = top; i >= 0; i--) {
        System.out.print(a[i] + " ");
      }
      System.out.println();
    }
  }
}

public class StackArray {
  public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter stack size: ");
    int size = sc.nextInt();
    Stack s = new Stack(size);

    int choice;
    do {
      System.out.println("\n--- Stack Operations ---");
      System.out.println("1. Push");
      System.out.println("2. Pop");
      System.out.println("3. Peek");
      System.out.println("4. Display");
      System.out.println("5. Exit");
      System.out.print("Enter choice: ");

      if (!sc.hasNextInt()) {
        System.out.println("Invalid input. Please enter a number.");
        sc.next(); // clear invalid input
        choice = 0;
        continue;
      }

      choice = sc.nextInt();
      switch (choice) {
        case 1:
          System.out.print("Enter value to push: ");
          if (sc.hasNextInt()) {
            s.push(sc.nextInt());
          } else {
            System.out.println("Invalid input. Please enter an integer.");
            sc.next();
          }
          break;
        case 2:
          int popped = s.pop();
          if (popped != -1) {
            System.out.println(popped + " popped from stack");
          }
          break;
        case 3:
          int topVal = s.peek();
          if (topVal != -1) {
            System.out.println("Top element is: " + topVal);
          }
          break;
        case 4:
          s.display();
          break;
        case 5:
          System.out.println("Exiting...");
          break;
        default:
          System.out.println("Invalid choice! Please try again.");
      }
    } while (choice != 5);
    sc.close();
  }
}
