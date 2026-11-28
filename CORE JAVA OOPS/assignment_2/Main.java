import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int accountType = sc.nextInt();
        int accountNumber = sc.nextInt();
        double balance = sc.nextDouble();

        BankAccount account;
        if (accountType == 1) {
            double interestRate = sc.nextDouble();
            account = new SavingsAccount(accountNumber, balance, interestRate);
        } else {
            double overdraftLimit = sc.nextDouble();
            account = new CurrentAccount(accountNumber, balance, overdraftLimit);
        }

        System.out.printf("%.2f%n", account.calculateFinalBalance());
        sc.close();
    }
}
