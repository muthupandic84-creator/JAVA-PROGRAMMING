package healthcentre.app;

import healthcentre.model.*;
import healthcentre.service.*;
import java.util.Arrays;

public class HealthCentreApp {
    public static void main(String[] args) {
        Doctor doctor = new Doctor("D01", "Dr. Meena", "General Medicine", 50000,
                Arrays.asList("2026-12-24 09:00", "2026-12-24 09:30"));
        Patient walkIn = new WalkInPatient("P101", "Arun", 32, false);
        Patient senior = new AppointmentPatient("P102", "Lakshmi", 67, true);
        Patient emergency = new EmergencyPatient("P103", "Ravi", 45, false);

        AppointmentService appointmentService = new AppointmentService();
        Appointment appointment = appointmentService.allocate(senior, doctor,
                "2026-12-24 09:00", true);

        QueueService queue = new QueueService();
        queue.add(walkIn);
        queue.add(senior);
        queue.add(emergency);

        System.out.println("Community Health-Centre System");
        System.out.println("Appointment allocated: " + (appointment != null));
        System.out.println("Appointment number: " + appointment.getAppointmentNumber());
        System.out.println("Next patient: " + queue.nextPatient().getName());

        Bill bill = new Bill(senior, doctor, true);
        System.out.printf("Bill amount: Rs. %.2f%n", bill.calculateAmountPaise() / 100.0);
        bill.markPaid();
        System.out.println("Payment status: " + (bill.isPaid() ? "PAID" : "PENDING"));
        System.out.println("Remaining queue: " + queue.size());
    }
}
