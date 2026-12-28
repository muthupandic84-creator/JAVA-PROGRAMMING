package healthcentre.model;

public class AppointmentPatient extends Patient {
    public AppointmentPatient(String id, String name, int age, boolean subsidy) {
        super(id, name, age, subsidy);
    }
    @Override public int calculatePriority() { return getAge() >= 60 ? 3 : 2; }
    @Override public String getCategory() { return "Appointment"; }
}
