package healthcentre.model;

public class WalkInPatient extends Patient {
    public WalkInPatient(String id, String name, int age, boolean subsidy) {
        super(id, name, age, subsidy);
    }
    @Override public int calculatePriority() { return getAge() >= 60 ? 2 : 1; }
    @Override public String getCategory() { return "Walk-in"; }
}
