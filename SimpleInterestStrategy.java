package service;

public class SimpleInterestStrategy implements InterestStrategy {
    private final double rate;

    public SimpleInterestStrategy(double rate) {
        if (rate < 0) throw new IllegalArgumentException("Interest rate cannot be negative.");
        this.rate = rate;
    }

    @Override
    public double calculate(double balance) {
        return balance * rate;
    }
}
