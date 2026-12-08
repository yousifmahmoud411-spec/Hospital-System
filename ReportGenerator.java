package shms;

import java.util.List;

public class ReportGenerator {
    private ReportGenerator() { }

    public static void generateSystemReport(List<Patient> patients, List<Doctor> doctors) {
        System.out.println("========== System Report ==========");
        System.out.println("Total patients: " + patients.size());
        System.out.println("Total doctors: " + doctors.size());

        int appointments = 0;
        for (Patient patient : patients) {
            appointments += patient.getAppointments().size();
        }
        System.out.println("Total appointments: " + appointments);

        System.out.println("Doctors by specialization:");
        if (doctors.isEmpty()) {
            System.out.println("No doctors registered.");
        } else {
            for (Doctor doctor : doctors) {
                System.out.println("- " + doctor.getSpecialization()
                    + ": Dr. " + doctor.getName());
            }
        }
        System.out.println("===================================");
    }
}
