package healthcentre.service;

import healthcentre.model.Patient;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class QueueService {
    private final List<Patient> waiting = new ArrayList<>();
    public void add(Patient patient) { waiting.add(patient); }
    public Patient nextPatient() {
        if (waiting.isEmpty()) return null;
        waiting.sort(Comparator.comparingInt(Patient::calculatePriority).reversed());
        return waiting.remove(0);
    }
    public int size() { return waiting.size(); }
}
