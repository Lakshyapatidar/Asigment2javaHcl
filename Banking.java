package acount;
interface Banking {
    void deposit(double amount);
    void withdraw(double amount) throws Exception;
}

interface Customer {
    void showDetails();
}