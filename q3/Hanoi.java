package q3;

import java.util.Scanner;

public class Hanoi {
  public static void solve(int n, char source, char helper, char destination) {
    // Base Case
    if (n == 1) {
      System.out.println("Move disk 1 from " + source + " to " + destination);
      return;
    }
    // Move n-1 disks from source to helper using destination as helper
    solve(n - 1, source, destination, helper);

    // Move the nth disk from source to destination
    System.out.println("Move disk " + n + " from " + source + " to " + destination);

    // Move n-1 disks from helper to destination using source as helper
    solve(n - 1, helper, source, destination);
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter number of disks: ");
    int n = sc.nextInt();
    solve(n, 'A', 'B', 'C');
    sc.close();
  }
}
