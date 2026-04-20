import java.util.*;

public class FinSafeApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the account holder name:");
        String name = sc.nextLine();
        System.out.println("Enter opening balance:");
        double balance = Double.parseDouble(sc.nextLine());
        Account acc = new Account(name, balance);
        Transaction t = new Transaction(acc);
        System.out.println("\nWelcome " + acc.getHolderName());
        while (true) {
            System.out.println("\n1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. View Balance");
            System.out.println("4. Statement");
            System.out.println("5. Exit");
            System.out.print("Choose: ");
            String opt = sc.nextLine();

            switch (opt) {
                case "1":
                    System.out.print("Enter amount to deposit: ");
                    double depAmt = Double.parseDouble(sc.nextLine());
                    try {
                        t.deposit(depAmt);
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case "2":
                    System.out.print("Enter amount to withdraw:");
                    double wAmt = Double.parseDouble(sc.nextLine());
                    try {
                        t.withdraw(wAmt);
                    } catch (IllegalArgumentException | InsufficientFundsException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case "3":
                    System.out.println("Current Balance: " + acc.getBalance());
                    break;
                case "4":
                    t.printSatement();
                    break;
                case "5":
                    System.out.println("Thank you for using FinSafeApp.BYEE");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid option. Please choose again.");
                    break;
            }
        }
    }

}
