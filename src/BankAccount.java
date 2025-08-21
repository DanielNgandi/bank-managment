public class BankAccount {
    private String owner;
    private double balance;

    public BankAccount(String owner, double balance) {
        this.owner = owner;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println(owner + " deposited " + amount + ". New balance: " + balance);
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println(owner + " withdrew " + amount + ". New balance: " + balance);
        } else {
            System.out.println("Insufficient funds.");
        }
    }

    public void checkBalance() {
        System.out.println(owner + "'s balance: " + balance);
    }

    public void transferTo(BankAccount other, double amount) {
        if (amount <= balance) {
            this.withdraw(amount);
            other.deposit(amount);
            System.out.println("Transferred " + amount + " to " + other.owner);
        } else {
            System.out.println("Insufficient funds for transfer.");
        }
    }
}
