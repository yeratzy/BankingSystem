package model;

public abstract class DepositAccount extends Account {
    protected DepositAccount(String id, String owner, double balance) {
        super(id, owner, balance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be greater than zero.");
        if (amount > balance) throw new IllegalArgumentException("Not enough money in this account.");
        balance -= amount;
    }
}
