package hierachicalinheritance;

public class Main {
    public static void main(String[] args) {

        SavingsAccount s = new SavingsAccount();
        s.bankName();
        s.interest();

        CurrentAccount c = new CurrentAccount();
        c.bankName();
        c.overdraft();
    }
}
