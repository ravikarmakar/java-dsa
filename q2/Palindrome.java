// package q2;

import java.util.Scanner;

// public class Palindrome {
// public static void main(String[] args) {
// Scanner sc = new Scanner(System.in);

// System.out.print("Enter a string: ");
// String str = sc.nextLine();

// String reversed = new StringBuilder(str).reverse().toString();

// if (str.equals(reversed)) {
// System.out.println("Given string is a Palindrome");
// } else {
// System.out.println("Given string is not a Palindrome");
// }

// sc.close();
// }
// }

// ------------------ Using While Loop ------------------

public class Palindrome {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.println("Enter a String:");
    String str = sc.nextLine();

    // Palindrome check using a while loop
    int left = 0;
    int right = str.length() - 1;
    boolean isPalindrome = true;

    while (left < right) {
      if (str.charAt(left) != str.charAt(right)) {
        isPalindrome = false;
        break;
      }
      left++;
      right--;
    }

    if (isPalindrome) {
      System.out.println("The string is a Palindrome.");
    } else {
      System.out.println("The string is NOT a Palindrome.");
    }

    sc.close();
  }
}
