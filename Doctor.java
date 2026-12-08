package shms;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Doctor extends Person {
    private String specialization;
    private final ArrayList<Patient> patients = new ArrayList<>();

    public Doctor(String id, String name, int age, String gender, String phone,
                  String specialization) {
        super(id, name, age, gender, phone);
        this.specialization = specialization;
    }

    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }

    public void addPatient(Patient patient) {
        if (patient != null && !patients.contains(patient)) patients.add(patient);
    }

    public List<Patient> getPatients() {
        return Collections.unmodifiableList(patients);
    }

    @Override
    public void displayInfo() {
        System.out.println("Doctor ID: " + getId());
        System.out.println("Name: Dr. " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Gender: " + getGender());
        System.out.println("Phone: " + getPhone());
        System.out.println("Specialization: " + specialization);
        System.out.println("Patients: " + patients.size());
    }
}
