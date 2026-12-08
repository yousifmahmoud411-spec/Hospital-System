package shms;

public class Main {
    public static void main(String[] args) {
        HospitalSystem hospital = new HospitalSystem();

        // Sample doctors; you can remove these and add doctors from the menu.
        hospital.addDoctor(new Doctor("D001", "Ahmed", 40, "Male",
            "01000000001", "Dentistry"));
        hospital.addDoctor(new Doctor("D002", "Mona", 38, "Female",
            "01000000002", "Internal Medicine"));
        hospital.addDoctor(new Doctor("D003", "Omar", 45, "Male",
            "01000000003", "Chest"));

        new ConsoleMenu(hospital).start();
    }
}
