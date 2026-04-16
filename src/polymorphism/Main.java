package polymorphism;

class Main {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount("S123", 5000);
        acc.deposit(1000);           // calls first deposit
        acc.deposit(2000, 100);      // calls overloaded deposit
        acc.showBalance();
    }
}