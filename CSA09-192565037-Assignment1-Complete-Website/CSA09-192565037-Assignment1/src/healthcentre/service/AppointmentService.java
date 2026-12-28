package healthcentre.service;

import healthcentre.model.*;
import java.util.ArrayList;
import java.util.List;

public class AppointmentService {
    private final List<Appointment> appointments = new ArrayList<>();

    public Appointment allocate(Patient patient, Doctor doctor, String slot, boolean tele) {
        for (Appointment a : appointments) {
            if (a.getDoctor().getDoctorId().equals(doctor.getDoctorId()) && a.getDateTime().equals(slot))
                throw new IllegalStateException("Doctor already has an appointment at this slot");
        }
        if (!doctor.reserve(slot)) return null;
        Appointment appointment = new Appointment(patient, doctor, slot, tele);
        appointments.add(appointment);
        return appointment;
    }
    public List<Appointment> getAppointments() { return new ArrayList<>(appointments); }
}
