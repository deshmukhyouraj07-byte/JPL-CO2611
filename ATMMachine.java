import java.util.Scanner;

class InsufficientBalanceException extends Exception {
    InsufficientBalanceException(String message) {
        super(message);
    }
}

class Account {
    private String name;
    private double balance;
    static int userCount;

    static {
        userCount = 0;
    }

    Account(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

    void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }
        balance = balance + amount;
        System.out.println("Deposited: " + amount);
    }

    void withdraw(double amount) throws InsufficientBalanceException {
        if (amount > balance) {
            throw new InsufficientBalanceException("Insufficient balance");
        }
        balance = balance - amount;
        System.out.println("Withdrawn: " + amount);
    }

    void checkBalance() {
        System.out.println(name + ", your balance is " + balance);
    }

    static void addUser() {
        userCount++;
    }

    static void showUserCount() {
        System.out.println("Number of users who used ATM: " + userCount);
    }
}

public class ATMMachine {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char next;
        do {
            System.out.print("Enter your name: ");
            String name = sc.next();
            System.out.print("Enter opening balance: ");
            double opening = sc.nextDouble();
            Account acc = new Account(name, opening);
            int choice;
            do {
                System.out.println("1. Deposit");
                System.out.println("2. Withdraw");
                System.out.println("3. Balance Inquiry");
                System.out.println("4. Exit");
                System.out.print("Enter your choice: ");
                choice = sc.nextInt();
                try {
                    if (choice == 1) {
                        System.out.print("Enter amount: ");
                        acc.deposit(sc.nextDouble());
                    } else if (choice == 2) {
                        System.out.print("Enter amount: ");
                        acc.withdraw(sc.nextDouble());
                    } else if (choice == 3) {
                        acc.checkBalance();
                    } else if (choice != 4) {
                        System.out.println("Invalid choice");
                    }
                } catch (InsufficientBalanceException e) {
                    System.out.println("Checked exception: " + e.getMessage());
                } catch (IllegalArgumentException e) {
                    System.out.println("Unchecked exception: " + e.getMessage());
                }
            } while (choice != 4);
            Account.addUser();
            System.out.print("Next user (y/n): ");
            next = sc.next().charAt(0);
        } while (next == 'y' || next == 'Y');
        Account.showUserCount();
    }
}
