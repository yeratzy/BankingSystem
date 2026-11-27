package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;

public class Transaction {
    private final String id;
    private final String type;
    private final String fromAccount;
    private final String toAccount;
    private final double amount;
    private final LocalDateTime dateTime;

    public Transaction(String id, String type, String fromAccount, String toAccount,
                       double amount, LocalDateTime dateTime) {
        this.id = id;
        this.type = type;
        this.fromAccount = fromAccount == null ? "-" : fromAccount;
        this.toAccount = toAccount == null ? "-" : toAccount;
        this.amount = amount;
        this.dateTime = dateTime;
    }

    public String getId() { return id; }
    public String getType() { return type; }
    public String getFromAccount() { return fromAccount; }
    public String getToAccount() { return toAccount; }
    public double getAmount() { return amount; }
    public LocalDateTime getDateTime() { return dateTime; }

    public String toFileLine() {
        return id + "|" + type + "|" + fromAccount + "|" + toAccount + "|" + amount + "|" + dateTime;
    }

    public static Transaction fromFileLine(String line) {
        String[] p = line.split("\\|", -1);
        if (p.length != 6) throw new IllegalArgumentException("Invalid transaction row: " + line);
        return new Transaction(p[0], p[1], p[2], p[3],
                Double.parseDouble(p[4]), LocalDateTime.parse(p[5]));
    }

    @Override
    public String toString() {
        return String.format("%s | %s | from=%s | to=%s | amount=%.2f | %s",
                id, type, fromAccount, toAccount, amount, dateTime);
    }
}
