package abstraction;

abstract class Bank {
    String bankName;
    Bank(String name) {
        this.bankName = name;
    }
    abstract void showBankCode();
    void displayBankName() {
        System.out.println("Bank Name: " + bankName);
    }
}