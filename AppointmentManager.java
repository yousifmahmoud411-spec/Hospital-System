package shms;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class AppointmentManager {
    private final ArrayList<Appointment> appointments = new ArrayList<>();

    public void addAppointment(Appointment appointment) {
        if (appointment != null) appointments.add(appointment);
    }

    public List<Appointment> getAppointments() {
        return Collections.unmodifiableList(appointments);
    }

    public void displayAllAppointments() {
        System.out.println("============ Appointments ============");
        if (appointments.isEmpty()) {
            System.out.println("No appointments found.");
        } else {
            for (Appointment appointment : appointments) {
                appointment.displayInfo();
                System.out.println("--------------------------------------");
            }
        }
    }
}
