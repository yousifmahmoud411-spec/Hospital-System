package shms;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Appointment {
    private static int nextId = 1;
    private final int appointmentId;
    private final Patient patient;
    private final Doctor doctor;
    private final Date appointmentDate;

    public Appointment(Patient patient, Doctor doctor, Date appointmentDate) {
        if (patient == null || doctor == null || appointmentDate == null) {
            throw new IllegalArgumentException("Patient, doctor and date are required.");
        }
        this.appointmentId = nextId++;
        this.patient = patient;
        this.doctor = doctor;
        this.appointmentDate = new Date(appointmentDate.getTime());
    }

    public int getAppointmentId() { return appointmentId; }
    public Patient getPatient() { return patient; }
    public Doctor getDoctor() { return doctor; }
    public Date getAppointmentDate() { return new Date(appointmentDate.getTime()); }

    public void displayInfo() {
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        System.out.println("Appointment ID: " + appointmentId);
        System.out.println("Patient: " + patient.getName());
        System.out.println("Doctor: Dr. " + doctor.getName());
        System.out.println("Specialization: " + doctor.getSpecialization());
        System.out.println("Date: " + format.format(appointmentDate));
    }
}
