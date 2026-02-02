import java.util.Scanner;
import java.util.Objects;

public class Main {
    public static void main(String[] Args) {
        start();
        }
    public static void print(String text) {
        System.out.print(text);
    }
    public static void start() {
        Scanner scanner = new Scanner(System.in);

        print("===Create New Bank Account===\n");

        print("First Name: ");
        String firstName = scanner.nextLine();

        print("Last Name: ");
        String lastName = scanner.nextLine();

        print("Username: ");
        String username = scanner.nextLine();

        print("Age: ");
        int age = scanner.nextInt();
        scanner.nextLine();
        Person p1 = new Person(firstName, lastName, age);
        if (p1.isAdult()) {
            print("Password: ");
            String password = scanner.nextLine();

            print("Initial Deposit: ");
            double initDeposit = scanner.nextDouble();
            scanner.nextLine();

            Bank account1 = new Bank(p1, password, username, initDeposit);
            login(account1, scanner);

        } else {
            print("You are not old enough to open a bank account.");
        }

    }
    public static void login(Bank account, Scanner scanner) {
        while (true) {
            print("=== BANK LOGIN ===\n");
            print("Username: ");
            String inUser = scanner.nextLine();
            print("Password: ");
            String inPass = scanner.nextLine();

            if (Objects.equals(inUser, account.username) && Objects.equals(inPass, account.password)) {
                menu(account, scanner);
                break;
            } else {
                print("Incorrect information. Try again.\n");
            }
        }
    }
    public static void menu(Bank account, Scanner scanner) {
        while (true) {
            print("=== BANK MENU ===\n");
            print("1) Deposit\n");
            print("2) Withdraw\n");
            print("3) Check Balance\n");
            print("4) Exit\n");
            print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                print("Deposit Amount: ");
                double amount = scanner.nextDouble();
                if (amount >= 0) {
                    account.deposit(amount);
                } else {
                    print("Please enter a non-negative value.");
                }
            } else if (choice == 2) {
                print("Withdraw Amount: ");
                double amount = scanner.nextDouble();
                if (amount >= 0) {
                    account.withdraw(amount);
                } else {
                    print("Please enter a non-negative value.");
                }
            } else if (choice == 3) {
                account.printInfo();
            } else if (choice == 4) {
                print("Goodbye!");
                break;
            } else {
                print("Invalid option. Please try again.");
            }
        }
    }
}

