public class Account {
    private String holderName;
    private double balance;

    public Account(String hname, double bal) {
        holderName = hname;
        balance = bal;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    public void addMoney(double amount) {
        balance += amount;
    }

    public void deductMoney(double amount) throws InsufficientFundsException {
        if (balance < amount) {
            throw new InsufficientFundsException("amount is more then the balance");
        }
    }

}
