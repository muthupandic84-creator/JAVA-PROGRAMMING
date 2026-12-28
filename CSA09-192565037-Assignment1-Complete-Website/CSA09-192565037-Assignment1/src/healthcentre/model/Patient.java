package healthcentre.model;

public abstract class Patient {
    private final String patientId;
    private final String name;
    private int age;
    private final boolean subsidyEligible;

    protected Patient(String patientId, String name, int age, boolean subsidyEligible) {
        if (patientId == null || patientId.trim().isEmpty())
            throw new IllegalArgumentException("Patient ID cannot be blank");
        if (name == null || name.trim().isEmpty())
            throw new IllegalArgumentException("Patient name cannot be blank");
        if (age < 0 || age > 120)
            throw new IllegalArgumentException("Age must be between 0 and 120");
        this.patientId = patientId.trim();
        this.name = name.trim();
        this.age = age;
        this.subsidyEligible = subsidyEligible;
    }

    public String getPatientId() { return patientId; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public boolean isSubsidyEligible() { return subsidyEligible; }

    public void updateAge(int age) {
        if (age < 0 || age > 120) throw new IllegalArgumentException("Invalid age");
        this.age = age;
    }

    public abstract int calculatePriority();
    public abstract String getCategory();
}
