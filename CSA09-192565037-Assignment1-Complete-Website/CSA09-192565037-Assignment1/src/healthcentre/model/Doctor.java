package healthcentre.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Doctor {
    private final String doctorId;
    private final String name;
    private final String specialisation;
    private final long consultationFeePaise;
    private final List<String> availableSlots;

    public Doctor(String doctorId, String name, String specialisation, long feePaise, List<String> slots) {
        if (doctorId == null || doctorId.trim().isEmpty()) throw new IllegalArgumentException("Blank doctor ID");
        if (feePaise < 0) throw new IllegalArgumentException("Fee cannot be negative");
        this.doctorId = doctorId;
        this.name = name;
        this.specialisation = specialisation;
        this.consultationFeePaise = feePaise;
        this.availableSlots = new ArrayList<>(slots);
    }
    public String getDoctorId() { return doctorId; }
    public String getName() { return name; }
    public String getSpecialisation() { return specialisation; }
    public long getConsultationFeePaise() { return consultationFeePaise; }
    public List<String> getAvailableSlots() { return Collections.unmodifiableList(availableSlots); }
    public boolean reserve(String slot) { return availableSlots.remove(slot); }
}
