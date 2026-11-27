package model;

public abstract class Account {
    private final String id;
    private final String owner;
    protected double balance;

    protected Account(String id, String owner, double balance) {
        if (id == null || id.trim().isEmpty()) throw new IllegalArgumentException("Account ID cannot be empty.");
        if (owner == null || owner.trim().isEmpty()) throw new IllegalArgumentException("Owner cannot be empty.");
        if (balance < 0) throw new IllegalArgumentException("Initial balance cannot be negative.");
        this.id = id;
        this.owner = owner;
        this.balance = balance;
    }

    public String getId() { return id; }
    public String getOwner() { return owner; }
    public double getBalance() { return balance; }

    public void deposit(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be greater than zero.");
        balance += amount;
    }

    public abstract void withdraw(double amount);
    public abstract String getType();

    public String toFileLine() {
        return getType() + "|" + id + "|" + owner.replace("|", "/") + "|" + balance + "|" + extraFileField();
    }

    protected String extraFileField() { return ""; }

    @Override
    public String toString() {
        return String.format("%-10s | %-12s | %-18s | Balance: %.2f", getType(), id, owner, balance);
    }
}
