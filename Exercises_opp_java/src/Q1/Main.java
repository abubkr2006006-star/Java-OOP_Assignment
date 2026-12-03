public class Main {

    public static void main(String[] args) {

        BankAccount account = new BankAccount(
                "5607981", "Abubakar", 1000);

        account.withdraw(200);

        account.printDetails();
    }
}