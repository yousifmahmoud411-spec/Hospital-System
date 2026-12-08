package shms;

import java.util.Scanner;

public class ConsoleMenu {
    private final HospitalSystem hospital;
    private final Scanner scanner;

    public ConsoleMenu(HospitalSystem hospital) {
        this.hospital = hospital;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Choose: ");
            switch (choice) {
                case 1: addPatient(); break;
                case 2: addDoctor(); break;
                case 3: hospital.displayAllPatients(); break;
                case 4: hospital.displayAllDoctors(); break;
                case 5: createAppointment(); break;
                case 6: hospital.getAppointmentManager().displayAllAppointments(); break;
                case 7: hospital.getPatientQueue().displayQueue(); break;
                case 8: hospital.displaySystemStats(); break;
                case 0:
                    running = false;
                    System.out.println("Goodbye.");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private void printMenu() {
        System.out.println("\\n===== Smart Healthcare Management System =====");
        System.out.println("1. Add patient");
        System.out.println("2. Add doctor");
        System.out.println("3. Display all patients");
        System.out.println("4. Display all doctors");
        System.out.println("5. Create appointment");
        System.out.println("6. Display appointments");
        System.out.println("7. Display patient queue");
        System.out.println("8. Display system report");
        System.out.println("0. Exit");
    }

    private void addPatient() {
        System.out.println("--- Add Patient ---");
        String id = readText("ID: ");
        String name = readText("Name: ");
        int age = readInt("Age: ");
        String gender = readText("Gender: ");
        String phone = readText("Phone: ");
        String illness = readText("Illness: ");
        int priority = readInt("Illness priority (higher number = more urgent): ");

        hospital.addPatient(new Patient(id, name, age, gender, phone, illness, priority));
        System.out.println("Patient added.");
    }

    private void addDoctor() {
        System.out.println("--- Add Doctor ---");
        String id = readText("ID: ");
        String name = readText("Name: ");
        int age = readInt("Age: ");
        String gender = readText("Gender: ");
        String phone = readText("Phone: ");
        String specialization = readText("Specialization (Dentistry / Internal Medicine / Chest): ");

        hospital.addDoctor(new Doctor(id, name, age, gender, phone, specialization));
        System.out.println("Doctor added.");
    }

    private void createAppointment() {
        if (hospital.getPatients().isEmpty()) {
            System.out.println("Add a patient first.");
            return;
        }
        System.out.println("Patients:");
        for (int i = 0; i < hospital.getPatients().size(); i++) {
            Patient p = hospital.getPatients().get(i);
            System.out.println((i + 1) + ". " + p.getName() + " (" + p.getId() + ")");
        }
        int index = readInt("Patient number: ") - 1;
        if (index < 0 || index >= hospital.getPatients().size()) {
            System.out.println("Invalid patient number.");
            return;
        }
        String specialization = readText("Required specialization: ");
        Appointment appointment = hospital.createAppointment(
            hospital.getPatients().get(index), specialization);
        if (appointment != null) {
            System.out.println("Appointment created successfully.");
            appointment.displayInfo();
        }
    }

    private String readText(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException ex) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }
}
