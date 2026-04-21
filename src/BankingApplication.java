import java.util.Scanner;



class BankAccount {
    private double balance;

    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }


    public double getBalance() {
        return balance;
    }


    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Successfully deposited: R" + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }


    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
        } else if (amount > balance) {
            System.out.println("Error: Insufficient funds. Your balance is: R" + balance);
        } else {
            balance -= amount;
            System.out.println("Successfully withdrew: R" + amount);
        }
    }
}

public class BankingApplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BankAccount userAccount = new BankAccount(500.00); // Starting balance
        boolean running = true;

        System.out.println("Welcome to the Obakeng Console Bank");

        while (running) {
            System.out.println("\n1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Current Balance: R" + userAccount.getBalance());
                    break;
                case 2:
                    System.out.print("Enter deposit amount: ");
                    double dAmount = scanner.nextDouble();
                    userAccount.deposit(dAmount);
                    break;
                case 3:
                    System.out.print("Enter withdrawal amount: ");
                    double wAmount = scanner.nextDouble();
                    userAccount.withdraw(wAmount);
                    break;
                case 4:
                    running = false;
                    System.out.println("Thank you for using our banking services.");
                    break;
                default:
                    System.out.println("Invalid selection. Try again.");
            }
        }
        scanner.close();
    }
}