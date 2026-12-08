Smart Healthcare Management System (reconstructed)

This is a reconstructed, compilable version of the missing supporting files.
It is based on the HospitalSystem.java files you uploaded and the project
requirements discussed earlier. These are NOT recovered copies of the
original missing source files.

Project structure:
shms/
  Main.java
  Person.java
  Patient.java
  Doctor.java
  Appointment.java
  AppointmentManager.java
  PatientQueue.java
  SystemLogger.java
  ReportGenerator.java
  ConsoleMenu.java

Add your uploaded HospitalSystem.java (the version containing `package shms;`)
to the same `shms` folder.

Compile from the directory containing the `shms` folder:
  javac shms/*.java

Run:
  java shms.Main

Priority rule:
A larger illness-priority number is treated as more urgent. Patients with
equal priority are served in insertion order.

Specializations must match the text entered for the doctor and appointment
(e.g. "Dentistry", "Internal Medicine", "Chest").
