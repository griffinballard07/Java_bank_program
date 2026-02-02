public class Bank {
    private Person owner;
    private double balance;
    String password;
    String username;

    public Bank(Person owner, String password, String username, double initDeposit) {
        this.owner = owner;
        this.password = password;
        this.username = username;
        this.balance = initDeposit;
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.printf("You deposited %.2f dollars. Your balance is: $%.2f%n", amount, balance);
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.printf("You withdrew %.2f dollars. Your balance is: $%.2f%n", amount, balance);
        } else {
            System.out.println("Insufficient Funds");
        }
    }

    public void printInfo() {
        System.out.printf("Account Holder: " + owner.first + " " + owner.last + "\n" + "Balance: %.2f\n", balance);
    }
}