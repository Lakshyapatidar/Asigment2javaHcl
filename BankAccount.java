package acount;

class BankAccount implements Banking, Customer {
    private String name;
    private double balance;

    BankAccount(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Amount Deposited: " + amount);
    }

    public void withdraw(double amount) throws Exception {
        if (amount > balance)
            throw new Exception("Insufficient Balance");
        balance -= amount;
        System.out.println("Amount Withdrawn: " + amount);
    }

    public void showDetails() {
        System.out.println("Customer: " + name);
        System.out.println("Balance: " + balance);
    }

    public static void main(String[] args) {
        try {
            BankAccount b = new BankAccount("Laxman", 5000);
            b.deposit(2000);
            b.withdraw(3000);
            b.showDetails();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
