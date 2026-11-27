package model;

public class CreditAccount extends Account {
    private final double creditLimit;

    public CreditAccount(String id, String owner, double balance, double creditLimit) {
        super(id, owner, balance);
        if (creditLimit < 0) throw new IllegalArgumentException("Credit limit cannot be negative.");
        this.creditLimit = creditLimit;
    }

    public double getCreditLimit() { return creditLimit; }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be greater than zero.");
        if (balance - amount < -creditLimit) {
            throw new IllegalArgumentException("Credit limit exceeded.");
        }
        balance -= amount;
    }

    @Override
    public String getType() { return "CREDIT"; }

    @Override
    protected String extraFileField() { return String.valueOf(creditLimit); }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Credit limit: %.2f", creditLimit);
    }
}
