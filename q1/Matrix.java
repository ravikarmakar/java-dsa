import java.util.Scanner;

public class Matrix {

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    // Input for Matrix A
    System.out.println("Enter rows and columns for Matrix A:");
    int r1 = sc.nextInt();
    int c1 = sc.nextInt();
    int[][] A = new int[r1][c1];
    System.out.println("Enter elements of Matrix A:");
    for (int i = 0; i < r1; i++) {
      for (int j = 0; j < c1; j++) {
        A[i][j] = sc.nextInt();
      }
    }

    // Input for Matrix B
    System.out.println("Enter rows and columns for Matrix B:");
    int r2 = sc.nextInt();
    int c2 = sc.nextInt();
    int[][] B = new int[r2][c2];
    System.out.println("Enter elements of Matrix B:");
    for (int i = 0; i < r2; i++) {
      for (int j = 0; j < c2; j++) {
        B[i][j] = sc.nextInt();
      }
    }

    // 1. Addition
    if (r1 == r2 && c1 == c2) {
      int[][] sum = new int[r1][c1];
      for (int i = 0; i < r1; i++) {
        for (int j = 0; j < c1; j++) {
          sum[i][j] = A[i][j] + B[i][j];
        }
      }
      System.out.println("\nAddition Result:");
      display(sum);
    } else {
      System.out.println("\nAddition not possible (Dimensions mismatch).");
    }

    // 2. Subtraction
    if (r1 == r2 && c1 == c2) {
      int[][] diff = new int[r1][c1];
      for (int i = 0; i < r1; i++) {
        for (int j = 0; j < c1; j++) {
          diff[i][j] = A[i][j] - B[i][j];
        }
      }
      System.out.println("\nSubtraction Result:");
      display(diff);
    } else {
      System.out.println("\nSubtraction not possible (Dimensions mismatch).");
    }

    // 3. Multiplication
    if (c1 == r2) {
      int[][] prod = new int[r1][c2];
      for (int i = 0; i < r1; i++) {
        for (int j = 0; j < c2; j++) {
          for (int k = 0; k < c1; k++) {
            prod[i][j] += A[i][k] * B[k][j];
          }
        }
      }
      System.out.println("\nMultiplication Result:");
      display(prod);
    } else {
      System.out.println("\nMultiplication not possible (Columns of A != Rows of B).");
    }

    sc.close();
  }

  // Helper method to display a matrix
  public static void display(int[][] matrix) {
    for (int[] row : matrix) {
      for (int element : row) {
        System.out.print(element + " ");
      }
      System.out.println();
    }
  }
}
