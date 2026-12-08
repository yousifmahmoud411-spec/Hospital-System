package shms;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Patient extends Person {
    private String illness;
    // Higher number means higher priority.
    private int illnessPriority;
    private final ArrayList<Appointment> appointments = new ArrayList<>();

    public Patient(String id, String name, int age, String gender, String phone,
                   String illness, int illnessPriority) {
        super(id, name, age, gender, phone);
        this.illness = illness;
        this.illnessPriority = illnessPriority;
    }

    public String getIllness() { return illness; }
    public int getIllnessPriority() { return illnessPriority; }
    public void setIllness(String illness) { this.illness = illness; }
    public void setIllnessPriority(int priority) { this.illnessPriority = priority; }

    public void bookAppointment(Appointment appointment) {
        if (appointment != null) appointments.add(appointment);
    }

    public List<Appointment> getAppointments() {
        return Collections.unmodifiableList(appointments);
    }

    @Override
    public void displayInfo() {
        System.out.println("Patient ID: " + getId());
        System.out.println("Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Gender: " + getGender());
        System.out.println("Phone: " + getPhone());
        System.out.println("Illness: " + illness);
        System.out.println("Illness priority: " + illnessPriority);
        System.out.println("Appointments: " + appointments.size());
    }
}
