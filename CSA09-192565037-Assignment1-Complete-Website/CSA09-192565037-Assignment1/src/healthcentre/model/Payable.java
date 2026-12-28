package healthcentre.model;

public interface Payable {
    long calculateAmountPaise();
    default String paymentDescription() { return "Consultation payment"; }
    static boolean isValidAmount(long amountPaise) { return amountPaise >= 0; }
}
