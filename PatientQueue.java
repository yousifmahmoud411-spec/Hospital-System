package shms;

import java.util.PriorityQueue;
import java.util.Comparator;

public class PatientQueue {
    // Highest illness priority is served first. Earlier insertion breaks ties.
    private static class QueueEntry {
        private final Patient patient;
        private final long order;
        QueueEntry(Patient patient, long order) {
            this.patient = patient;
            this.order = order;
        }
    }

    private long nextOrder = 0;
    private final PriorityQueue<QueueEntry> queue = new PriorityQueue<>(
        Comparator.<QueueEntry>comparingInt(e -> e.patient.getIllnessPriority())
                  .reversed()
                  .thenComparingLong(e -> e.order)
    );

    public void enqueue(Patient patient) {
        if (patient != null) queue.offer(new QueueEntry(patient, nextOrder++));
    }

    public Patient dequeue() {
        QueueEntry entry = queue.poll();
        return entry == null ? null : entry.patient;
    }

    public Patient peek() {
        QueueEntry entry = queue.peek();
        return entry == null ? null : entry.patient;
    }

    public boolean isEmpty() { return queue.isEmpty(); }
    public int size() { return queue.size(); }

    public void displayQueue() {
        if (queue.isEmpty()) {
            System.out.println("Patient queue is empty.");
            return;
        }
        PriorityQueue<QueueEntry> copy = new PriorityQueue<>(queue);
        System.out.println("Patients by priority:");
        while (!copy.isEmpty()) {
            QueueEntry entry = copy.poll();
            System.out.println(entry.patient.getName()
                + " | Priority: " + entry.patient.getIllnessPriority());
        }
    }
}
