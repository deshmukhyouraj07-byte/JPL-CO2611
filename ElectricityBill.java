import java.util.InputMismatchException;
import java.util.Scanner;

interface Tariff {
    double calculateBill(int units);
}

class Domestic implements Tariff {
    public double calculateBill(int units) {
        double bill;
        if (units <= 100) {
            bill = units * 3;
        } else if (units <= 200) {
            bill = 100 * 3 + (units - 100) * 5;
        } else {
            bill = 100 * 3 + 100 * 5 + (units - 200) * 7;
        }
        return bill;
    }
}

class Commercial implements Tariff {
    public double calculateBill(int units) {
        return 150 + units * 8;
    }
}

class InvalidUnitsException extends Exception {
    InvalidUnitsException(String message) {
        super(message);
    }
}

public class ElectricityBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter customer name: ");
        String name = sc.next();
        System.out.println("1. Domestic");
        System.out.println("2. Commercial");
        System.out.print("Enter customer type: ");
        int type = sc.nextInt();

        Tariff t;
        if (type == 1) {
            t = new Domestic();
        } else if (type == 2) {
            t = new Commercial();
        } else {
            System.out.println("Invalid customer type");
            return;
        }

        try {
            System.out.print("Enter units consumed: ");
            int units = sc.nextInt();
            if (units < 0) {
                throw new InvalidUnitsException("Units cannot be negative");
            }
            double bill = t.calculateBill(units);
            System.out.println("Customer: " + name);
            System.out.println("Units: " + units);
            System.out.println("Bill amount: " + bill);
        } catch (InvalidUnitsException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("Error: Please enter numbers only");
        }
    }
}
