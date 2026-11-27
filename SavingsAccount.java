package model;

import service.InterestBearing;
import service.InterestStrategy;
import service.SimpleInterestStrategy;

public class SavingsAccount extends DepositAccount implements InterestBearing {
    private final InterestStrategy interestStrategy;

    public SavingsAccount(String id, String owner, double balance) {
        this(id, owner, balance, new SimpleInterestStrategy(0.03));
    }

    public SavingsAccount(String id, String owner, double balance, InterestStrategy strategy) {
        super(id, owner, balance);
        this.interestStrategy = strategy;
    }

    @Override
    public void applyInterest() {
        balance += interestStrategy.calculate(balance);
    }

    @Override
    public String getType() { return "SAVINGS"; }
}
