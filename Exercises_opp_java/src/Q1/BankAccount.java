/*
Explain the difference between a class and an object.
- A class is a blueprint or template used to create objects.
- An object is an instance of a class.
- For example, BankAccount is a class, while a specific bank account is an object.
Example of a class and an object:
class BankAccount ... This is a class.
account1 = new BankAccount("12345", "John. Doe", 1000.0); ... This is an object of the BankAccount class.
*/
public class BankAccount {

    String accountNumber;
    String ownerName;
    double balance;

    public BankAccount(String accountNumber, String ownerName, double balance) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
        } else {
            System.out.println("Insufficient funds");
        }
    }

    public void printDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Owner Name: " + ownerName);
        System.out.println("Balance: " + balance);
    }
}
