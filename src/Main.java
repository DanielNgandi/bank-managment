public class Main {
    public static void main(String[] args) {
        BankAccount daniel = new BankAccount("daniel", 1000);
        BankAccount bob = new BankAccount("Bob", 500);

        daniel.deposit(200);
        daniel.withdraw(150);
        daniel.checkBalance();

        daniel.transferTo(bob, 300);
        bob.checkBalance();
    }
}
