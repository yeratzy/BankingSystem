package model;

public final class AccountFactory {
    private AccountFactory() { }

    public static Account fromFileLine(String line) {
        String[] p = line.split("\\|", -1);
        if (p.length < 5) throw new IllegalArgumentException("Invalid account row: " + line);

        String type = p[0];
        String id = p[1];
        String owner = p[2];
        double balance = Double.parseDouble(p[3]);

        switch (type) {
            case "SAVINGS": return new SavingsAccount(id, owner, balance);
            case "CHECKING": return new CheckingAccount(id, owner, balance);
            case "CREDIT":
                return new CreditAccount(id, owner, balance, Double.parseDouble(p[4]));
            default: throw new IllegalArgumentException("Unknown account type: " + type);
        }
    }
}
