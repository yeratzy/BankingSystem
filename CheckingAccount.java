package model;

public class CheckingAccount extends DepositAccount {
    public CheckingAccount(String id, String owner, double balance) {
        super(id, owner, balance);
    }

    @Override
    public String getType() { return "CHECKING"; }
}
