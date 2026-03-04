// Main Portal Controller
public class HealthcarePortal {

    public static void main(String[] args) {

        Patient patient = new Patient("Darshna", 20, "Fever");
        Doctor doctor = new Doctor("Dr. Kumar", "General Medicine");

        Appointment appointment = new Appointment(patient, doctor);
        appointment.bookAppointment();

        patient.viewDetails();
        doctor.viewDetails();
    }
}

// Patient Module
class Patient {
    private String name;
    private int age;
    private String healthIssue;

    public Patient(String name, int age, String healthIssue) {
        this.name = name;
        this.age = age;
        this.healthIssue = healthIssue;
    }

    public void viewDetails() {
        System.out.println("Patient Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Health Issue: " + healthIssue);
    }

    public String getName() {
        return name;
    }
}

// Doctor Module
class Doctor {
    private String name;
    private String specialization;

    public Doctor(String name, String specialization) {
        this.name = name;
        this.specialization = specialization;
    }

    public void viewDetails() {
        System.out.println("Doctor Name: " + name);
        System.out.println("Specialization: " + specialization);
    }

    public String getName() {
        return name;
    }
}

// Appointment Module
class Appointment {
    private Patient patient;
    private Doctor doctor;

    public Appointment(Patient patient, Doctor doctor) {
        this.patient = patient;
        this.doctor = doctor;
    }

    public void bookAppointment() {
        System.out.println("Appointment booked successfully!");
        System.out.println("Patient: " + patient.getName());
        System.out.println("Doctor: " + doctor.getName());
    }
}