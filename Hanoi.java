import java.util.Scanner;

public class Hanoi {
  public static void towerOfHanoi(int n, String src, String helper, String dist) {
    if (n == 1) {
      System.out.println("Move disk " + n + " from " + src + " to " + dist);
      return;
    }
    towerOfHanoi(n - 1, src, dist, helper);
    System.out.println("Move disk " + n + " from " + src + " to " + dist);
    towerOfHanoi(n - 1, helper, src, dist);
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter the number of disks: ");
    int n = sc.nextInt();

    // Calling recursive function
    towerOfHanoi(n, "S", "H", "D");

    sc.close();
  }
}
