// Practical 11: Encapsulation using Access Specifiers

class BankAccount {
    // private data members (hidden from outside)
    private String accountHolder;
    private double balance;

    // public getter and setter methods
    public void setAccountHolder(String accountHolder) {
        this.accountHolder = accountHolder;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public double getBalance() {
        return balance;
    }
}

public class P11_EncapsulationAccessSpecifiers {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount();
        acc.setAccountHolder("Vedang");
        acc.deposit(5000);

        System.out.println("Account Holder: " + acc.getAccountHolder());
        System.out.println("Balance: " + acc.getBalance());
    }
}
