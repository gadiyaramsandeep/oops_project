package polymorphism;

class BankAccount {
    private String accountNumber;
    private double balance;

    public BankAccount(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // Deposit with one parameter
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    // Deposit with two parameters (bonus deposit)
    public void deposit(double amount, double bonus) {
        balance += (amount + bonus);
        System.out.println("Deposited: " + amount + " + bonus: " + bonus);
    }

    public void showBalance() {
        System.out.println("Balance: " + balance);
    }
}

