// SavingsAccount.java: an account that earns interest and must keep a minimum balance. It extends Account:
// it has everything Account has (the balance, deposit, withdraw, the history), and adds or changes a little.

public class SavingsAccount extends Account {
    public static final long MINIMUM = 100000;              // Rs 1000.00, in paise

    private final double ratePercent;                       // interest a year, such as 3.5 for 3.5%

    // TODO 4: the constructor. Its first line must be super(number, holder): it runs Account's constructor,
    // which sets the fields that are private to Account. Then keep ratePercent in the field.
    public SavingsAccount(String number, String holder, double ratePercent) {
        super(number, holder);
        this.ratePercent = ratePercent;
    }

    public double getRatePercent() {
        return ratePercent;
    }

    // A month's interest: the balance times the yearly rate, divided by 12, rounded to the nearest paisa.
    // Gives back the interest it added (0 when there is none).
    public long addMonthlyInterest() {
        // TODO 5: work out the interest with Math.round(getBalance() * ratePercent / 100 / 12). If it is more
        // than 0, add it with credit(interest, Transaction.INTEREST). Give back the interest either way.
        long interest = Math.round(getBalance() * ratePercent / 100 / 12);
        if (interest > 0) credit(interest, Transaction.INTEREST);
        return interest;
    }

    @Override
    public long minimumBalance() {
        return MINIMUM;
    }

    // TODO 6: a savings account must keep MINIMUM. Override minimumBalance() so that it gives back MINIMUM:
    // the same line as in Account, with @Override above it. Account's withdraw then uses this one for a
    // savings account, without any change to Account.

    @Override
    public String toString() {
        return super.toString() + String.format("  savings, %.1f%% a year", ratePercent);
    }
}
