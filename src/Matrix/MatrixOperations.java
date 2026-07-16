import java.util.Scanner;

public class MatrixOperations {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Matrix 1 dimensions
        System.out.print("Enter rows of Matrix 1: ");
        int r1 = sc.nextInt();

        System.out.print("Enter columns of Matrix 1: ");
        int c1 = sc.nextInt();

        // Matrix 2 dimensions
        System.out.print("Enter rows of Matrix 2: ");
        int r2 = sc.nextInt();

        System.out.print("Enter columns of Matrix 2: ");
        int c2 = sc.nextInt();

        int[][] matrix1 = new int[r1][c1];
        int[][] matrix2 = new int[r2][c2];

        // Input Matrix 1
        System.out.println("Enter Matrix 1 elements:");
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c1; j++) {
                matrix1[i][j] = sc.nextInt();
            }
        }

        // Input Matrix 2
        System.out.println("Enter Matrix 2 elements:");
        for (int i = 0; i < r2; i++) {
            for (int j = 0; j < c2; j++) {
                matrix2[i][j] = sc.nextInt();
            }
        }

        // Matrix Addition
        if (r1 == r2 && c1 == c2) {
            System.out.println("\nMatrix Addition:");
            int[][] sum = new int[r1][c1];

            for (int i = 0; i < r1; i++) {
                for (int j = 0; j < c1; j++) {
                    sum[i][j] = matrix1[i][j] + matrix2[i][j];
                    System.out.print(sum[i][j] + " ");
                }
                System.out.println();
            }
        } else {
            System.out.println("\nMatrix Addition is not possible.");
        }

        // Matrix Multiplication
        if (c1 == r2) {
            System.out.println("\nMatrix Multiplication:");

            int[][] product = new int[r1][c2];

            for (int i = 0; i < r1; i++) {
                for (int j = 0; j < c2; j++) {
                    product[i][j] = 0;
                    for (int k = 0; k < c1; k++) {
                        product[i][j] += matrix1[i][k] * matrix2[k][j];
                    }
                }
            }

            for (int i = 0; i < r1; i++) {
                for (int j = 0; j < c2; j++) {
                    System.out.print(product[i][j] + " ");
                }
                System.out.println();
            }
        } else {
            System.out.println("\nMatrix Multiplication is not possible.");
        }

        sc.close();
    }
}