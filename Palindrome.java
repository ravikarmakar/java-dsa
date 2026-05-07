import java.util.Scanner;

public class Palindrome {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter your String: ");

    String str = sc.nextLine();

    // Using Build-In Method --
    // String reversed = new StringBuilder(str).reverse().toString();
    // if (str.equals(reversed)) {
    // System.out.println("Given String is a Palindrome");
    // } else {
    // System.out.println("Given String is not a Palindrome");
    // }

    // Using While Loop --
    int left = 0;
    int right = str.length() - 1;
    boolean isPlaindrome = true;

    while (left <= right) {
      if (str.charAt(left) != str.charAt(right)) {
        isPlaindrome = false;
        break;
      }
      left++;
      right--;
    }

    if (isPlaindrome) {
      System.out.println("Given String is a Palindrome");
    } else {
      System.out.println("Given String is not a Palindrome");
    }

    sc.close();
  }

}