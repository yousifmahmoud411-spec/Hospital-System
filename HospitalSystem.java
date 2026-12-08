package shms;

import java.util.ArrayList;
import java.util.Date;
import java.util.Random;

// Main class that connects all parts of the system.
public class HospitalSystem {
    private ArrayList<Patient> patients;
    private ArrayList<Doctor> doctors;
    private AppointmentManager appointmentManager;
    private PatientQueue patientQueue;
    private SystemLogger logger;

    public HospitalSystem() {
        patients = new ArrayList<>();
        doctors = new ArrayList<>();
        appointmentManager = new AppointmentManager();
        patientQueue = new PatientQueue();
        logger = SystemLogger.getInstance();
        System.out.println("Smart Healthcare Management System (SHMS) initialized!");
        logger.log("System started.");
    }

    public ArrayList<Patient> getPatients() { return patients; }
    public ArrayList<Doctor> getDoctors() { return doctors; }
    public AppointmentManager getAppointmentManager() { return appointmentManager; }
    public PatientQueue getPatientQueue() { return patientQueue; }

    public void addPatient(Patient patient) {
        if (patient == null) return;
        patients.add(patient);
        patientQueue.enqueue(patient);
        logger.log("Patient added: " + patient.getName());
    }

    public void addDoctor(Doctor doctor) {
        if (doctor == null) return;
        doctors.add(doctor);
        logger.log("Doctor added: " + doctor.getName());
    }

    public ArrayList<Doctor> getDoctorsBySpecialization(String specialization) {
        ArrayList<Doctor> result = new ArrayList<>();
        for (Doctor doctor : doctors) {
            if (doctor.getSpecialization().equalsIgnoreCase(specialization)) {
                result.add(doctor);
            }
        }
        return result;
    }

    public Doctor assignDoctorBySpecialization(String specialization) {
        ArrayList<Doctor> specialized = getDoctorsBySpecialization(specialization);
        if (specialized.isEmpty()) {
            System.out.println("No doctors available with specialization: " + specialization);
            return null;
        }
        Random random = new Random();
        Doctor assignedDoctor = specialized.get(random.nextInt(specialized.size()));
        System.out.println("Randomly assigned: Dr. " + assignedDoctor.getName()
                + " (" + assignedDoctor.getSpecialization() + ")");
        return assignedDoctor;
    }

    public Doctor assignRandomDoctor() {
        if (doctors.isEmpty()) {
            System.out.println("No doctors available in the system!");
            return null;
        }
        Random random = new Random();
        Doctor assignedDoctor = doctors.get(random.nextInt(doctors.size()));
        System.out.println("Randomly assigned: Dr. " + assignedDoctor.getName()
                + " (" + assignedDoctor.getSpecialization() + ")");
        return assignedDoctor;
    }

    public Appointment createAppointment(Patient patient) {
        Doctor doctor = assignRandomDoctor();
        return createAppointmentForDoctor(patient, doctor);
    }

    public Appointment createAppointment(Patient patient, String specialization) {
        Doctor doctor = assignDoctorBySpecialization(specialization);
        return createAppointmentForDoctor(patient, doctor);
    }

    private Appointment createAppointmentForDoctor(Patient patient, Doctor doctor) {
        if (patient == null || doctor == null) return null;
        Appointment appointment = new Appointment(patient, doctor, new Date());
        patient.bookAppointment(appointment);
        doctor.addPatient(patient);
        appointmentManager.addAppointment(appointment);
        logger.log("Appointment created: " + patient.getName() + " with Dr. " + doctor.getName());
        return appointment;
    }

    public void displayAllPatients() {
        System.out.println("============ All Patients ============");
        if (patients.isEmpty()) System.out.println("No patients in the system.");
        else for (Patient patient : patients) { patient.displayInfo(); System.out.println(); }
        System.out.println("======================================");
    }

    public void displayAllDoctors() {
        System.out.println("============ All Doctors ============");
        if (doctors.isEmpty()) System.out.println("No doctors in the system.");
        else for (Doctor doctor : doctors) { doctor.displayInfo(); System.out.println(); }
        System.out.println("=====================================");
    }

    public void displaySystemStats() {
        ReportGenerator.generateSystemReport(patients, doctors);
    }
}
