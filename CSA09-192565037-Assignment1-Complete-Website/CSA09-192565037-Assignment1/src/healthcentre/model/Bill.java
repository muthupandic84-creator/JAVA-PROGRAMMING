package healthcentre.model;

public class Bill implements Payable {
    private final Patient patient;
    private final Doctor doctor;
    private final long amountPaise;
    private boolean paid;

    public Bill(Patient patient, Doctor doctor, boolean teleConsultation) {
        this.patient = patient;
        this.doctor = doctor;
        long fee = doctor.getConsultationFeePaise();
        if (teleConsultation) fee = Math.round(fee * 0.90); // 10% tele-consult discount
        if (patient.isSubsidyEligible()) fee = Math.round(fee * 0.50); // 50% subsidy
        if (!Payable.isValidAmount(fee)) throw new IllegalArgumentException("Invalid bill amount");
        this.amountPaise = fee;
    }
    @Override public long calculateAmountPaise() { return amountPaise; }
    public void markPaid() { paid = true; }
    public boolean isPaid() { return paid; }
    public Patient getPatient() { return patient; }
    public Doctor getDoctor() { return doctor; }
}
