import java.util.Scanner;

public class ATM {
    private static final int PIN = 1234;
    private static int balance = 0;

    // Deposit method
    public static void deposit(int amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful.");
        } else {
            System.out.println("Invalid amount! Try again.");
        }
    }

    // Withdraw method
    public static void withdraw(int amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount! Try again.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance!");
        } else {
            balance -= amount;
            System.out.println("Withdrawal successful.");
        }
    }

    // Check balance method
    public static void checkBalance() {
        System.out.println("Your balance is: " + balance);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // PIN Verification with 3 attempts
        boolean loggedIn = false;
        for (int i = 3; i > 0; i--) {
            System.out.print("Enter PIN: ");
            int enteredPin = sc.nextInt();

            if (enteredPin == PIN) {
                System.out.println("Login successful!\n");
                loggedIn = true;
                break;
            } else {
                if (i - 1 > 0) {
                    System.out.println("Wrong PIN! Attempts left: " + (i - 1));
                } else {
                    System.out.println("Account locked due to 3 wrong attempts!");
                }
            }
        }

        // If login successful, show ATM menu
        if (loggedIn) {
            while (true) {
                System.out.println("\n==== ATM Menu ====");
                System.out.println("1) Deposit");
                System.out.println("2) Withdraw");
                System.out.println("3) Check Balance");
                System.out.println("4) Exit");
                System.out.print("Choice: ");

                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        System.out.print("Enter amount to deposit: ");
                        int depAmount = sc.nextInt();
                        deposit(depAmount);
                        continue;

                    case 2:
                        System.out.print("Enter amount to withdraw: ");
                        int withAmount = sc.nextInt();
                        withdraw(withAmount);
                        continue;

                    case 3:
                        checkBalance();
                        continue;

                    case 4:
                        System.out.println("Thank you for using the ATM. Goodbye!");
                        break;

                    default:
                        System.out.println("Invalid option! Try again.");
                        continue;
                }
                break;
            }
        }

        sc.close();
    }
}

