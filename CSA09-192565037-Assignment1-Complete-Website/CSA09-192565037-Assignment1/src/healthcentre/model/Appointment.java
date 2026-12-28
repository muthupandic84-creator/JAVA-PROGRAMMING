package healthcentre.model;

public class Appointment {
    private static int nextAppointmentNumber = 1;
    private final int appointmentNumber;
    private final Patient patient;
    private final Doctor doctor;
    private final String dateTime;
    private final boolean teleConsultation;

    public Appointment(Patient patient, Doctor doctor, String dateTime) {
        this(patient, doctor, dateTime, false);
    }
    public Appointment(Patient patient, Doctor doctor, String dateTime, boolean teleConsultation) {
        if (patient == null || doctor == null || dateTime == null || dateTime.trim().isEmpty())
            throw new IllegalArgumentException("Appointment details are required");
        this.appointmentNumber = nextAppointmentNumber++;
        this.patient = patient;
        this.doctor = doctor;
        this.dateTime = dateTime;
        this.teleConsultation = teleConsultation;
    }
    public int getAppointmentNumber() { return appointmentNumber; }
    public Patient getPatient() { return patient; }
    public Doctor getDoctor() { return doctor; }
    public String getDateTime() { return dateTime; }
    public boolean isTeleConsultation() { return teleConsultation; }
}
