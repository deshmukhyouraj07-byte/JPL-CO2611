import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char again;
        do {
            System.out.print("Enter first number: ");
            double a = sc.nextDouble();
            System.out.print("Enter second number: ");
            double b = sc.nextDouble();
            System.out.println("1. Add");
            System.out.println("2. Subtract");
            System.out.println("3. Multiply");
            System.out.println("4. Divide");
            System.out.println("5. Modulus");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("Result = " + (a + b));
                    break;
                case 2:
                    System.out.println("Result = " + (a - b));
                    break;
                case 3:
                    System.out.println("Result = " + (a * b));
                    break;
                case 4:
                    if (b == 0) {
                        System.out.println("Cannot divide by zero");
                    } else {
                        System.out.println("Result = " + (a / b));
                    }
                    break;
                case 5:
                    if (b == 0) {
                        System.out.println("Cannot divide by zero");
                    } else {
                        System.out.println("Result = " + (a % b));
                    }
                    break;
                default:
                    System.out.println("Invalid choice");
            }
            System.out.print("Do you want to continue (y/n): ");
            again = sc.next().charAt(0);
        } while (again == 'y' || again == 'Y');
        System.out.println("Thank you");
    }
}
