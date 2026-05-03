import java.util.Scanner;

class Account {
    private double balance = 0;

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited successfully.");
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn successfully.");
        } else {
            System.out.println("Insufficient balance.");
        }
    }

    public void checkBalance() {
        System.out.println("Balance: " + balance);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Account acc = new Account();

        while (true) {
            System.out.println("\n1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1 -> {
                    System.out.print("Amount: ");
                    acc.deposit(scanner.nextDouble());
                }
                case 2 -> {
                    System.out.print("Amount: ");
                    acc.withdraw(scanner.nextDouble());
                }
                case 3 -> acc.checkBalance();
                case 4 -> System.exit(0);
                default -> System.out.println("Invalid choice");
            }
        }
    }
}