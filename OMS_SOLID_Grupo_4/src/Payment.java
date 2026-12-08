public abstract class Payment {
    // For a positive amount, returns the amount collected now, between zero and the total.
    // Immediate payment collects the full amount; deferred payment collects zero.
    public abstract long pay(long amountCents);
}
