import java.util.*;

public class Transaction {
    private Account acc;
    // history=last 5 transactions
    private List<String> history = new ArrayList<>();

    public Transaction(Account acc) {
        this.acc = acc;
    }

    public void deposit(double amt) {
        if (amt <= 0) {
            throw new IllegalArgumentException("amount should be greater than 0");
        }
        acc.addMoney(amt);
        addTransaction("Deposited: " + amt);
        System.out.println("Money added successfully to your account");
    }

    public void withdraw(double amt) throws InsufficientFundsException {
        if (amt <= 0)
            throw new IllegalArgumentException("amount should be greater than 0");
        if (amt > acc.getBalance())
            throw new InsufficientFundsException("amount is more then the balance");
        acc.deductMoney(amt);
        addTransaction("Withdrawn: " + amt);
        System.out.println("Money withdrawn successfully from your account");
    }

    public void printSatement() {
        if (history.isEmpty()) {
            System.out.println("No transactions yet");
            return;
        }
        System.out.println("History of last " + history.size() + " transactions:");
        for (String i : history) {
            System.out.println(i);
        }
    }

    private void addTransaction(String data) {
        if (history.size() == 5) {
            history.remove(0);
        }
        history.add(data);
    }
}
