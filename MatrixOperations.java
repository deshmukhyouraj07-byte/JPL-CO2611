import java.util.Scanner;

public class MatrixOperations {
    static Scanner sc = new Scanner(System.in);

    static int[][] readMatrix(int r, int c) {
        int[][] m = new int[r][c];
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                System.out.print("Enter element [" + i + "][" + j + "]: ");
                m[i][j] = sc.nextInt();
            }
        }
        return m;
    }

    static void showMatrix(int[][] m) {
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                System.out.print(m[i][j] + "\t");
            }
            System.out.println();
        }
    }

    static int[][] addMatrix(int[][] a, int[][] b) {
        int[][] sum = new int[a.length][a[0].length];
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[0].length; j++) {
                sum[i][j] = a[i][j] + b[i][j];
            }
        }
        return sum;
    }

    static int[][] multiplyMatrix(int[][] a, int[][] b) {
        int[][] prod = new int[a.length][b[0].length];
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < b[0].length; j++) {
                for (int k = 0; k < b.length; k++) {
                    prod[i][j] = prod[i][j] + a[i][k] * b[k][j];
                }
            }
        }
        return prod;
    }

    public static void main(String[] args) {
        System.out.println("1. Addition");
        System.out.println("2. Multiplication");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        System.out.print("Enter rows of first matrix: ");
        int r1 = sc.nextInt();
        System.out.print("Enter columns of first matrix: ");
        int c1 = sc.nextInt();
        System.out.print("Enter rows of second matrix: ");
        int r2 = sc.nextInt();
        System.out.print("Enter columns of second matrix: ");
        int c2 = sc.nextInt();

        if (choice == 1 && (r1 != r2 || c1 != c2)) {
            System.out.println("Addition not possible");
            return;
        }
        if (choice == 2 && c1 != r2) {
            System.out.println("Multiplication not possible");
            return;
        }

        System.out.println("Enter first matrix");
        int[][] a = readMatrix(r1, c1);
        System.out.println("Enter second matrix");
        int[][] b = readMatrix(r2, c2);

        System.out.println("First matrix:");
        showMatrix(a);
        System.out.println("Second matrix:");
        showMatrix(b);

        if (choice == 1) {
            System.out.println("Sum of matrices:");
            showMatrix(addMatrix(a, b));
        } else if (choice == 2) {
            System.out.println("Product of matrices:");
            showMatrix(multiplyMatrix(a, b));
        } else {
            System.out.println("Invalid choice");
        }
    }
}
