import java.util.Scanner;

class Company {
    int shares;

    Company(int shares) {
        this.shares = shares;
    }

    synchronized void buyShares(String buyer, int quantity) {
        if (quantity <= shares) {
            System.out.println(buyer + " wants " + quantity + " shares");
            shares = shares - quantity;
            System.out.println(buyer + " bought " + quantity + " shares. Remaining: " + shares);
        } else {
            System.out.println(buyer + " wants " + quantity + " shares but only " + shares + " available");
        }
    }
}

class Buyer extends Thread {
    Company company;
    int quantity;

    Buyer(String name, Company company, int quantity) {
        super(name);
        this.company = company;
        this.quantity = quantity;
    }

    public void run() {
        company.buyShares(getName(), quantity);
    }
}

public class ShareMarket {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter total shares available: ");
        int total = sc.nextInt();
        Company company = new Company(total);

        System.out.print("Enter number of buyers: ");
        int n = sc.nextInt();
        Buyer[] buyers = new Buyer[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter shares buyer " + (i + 1) + " wants: ");
            int qty = sc.nextInt();
            buyers[i] = new Buyer("Buyer" + (i + 1), company, qty);
        }

        for (int i = 0; i < n; i++) {
            buyers[i].start();
        }

        try {
            for (int i = 0; i < n; i++) {
                buyers[i].join();
            }
        } catch (InterruptedException e) {
            System.out.println("Interrupted");
        }

        System.out.println("Shares left with company: " + company.shares);
    }
}
