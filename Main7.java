
import java.util.ArrayList;

class Person {
    protected int id;
    protected String name;

    Person(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

class Doctor extends Person {
    String specialization;

    Doctor(int id, String name, String specialization) {
        super(id, name);
        this.specialization = specialization;
    }
}

class Patient extends Person {
    int age;

    Patient(int id, String name, int age) {
        super(id, name);
        this.age = age;
    }
}

class Appointment {
    private Doctor doctor;
    private Patient patient;
    private String date;
    private double consultationFee;

    Appointment(Doctor doctor, Patient patient,
                String date, double consultationFee) {
        this.doctor = doctor;
        this.patient = patient;
        this.date = date;
        this.consultationFee = consultationFee;
    }

    void displayAppointment() {
        System.out.println("Doctor: " + doctor.name);
        System.out.println("Patient: " + patient.name);
        System.out.println("Date: " + date);
        System.out.println("Consultation Fee: Rs. " +
                           consultationFee);
    }

    String getDate() {
        return date;
    }
}

class Hospital {
    ArrayList<Appointment> appointments = new ArrayList<>();

    void bookAppointment(Appointment appointment) {
        for (Appointment a : appointments) {
            if (a.getDate().equals(appointment.getDate())) {
                System.out.println("Appointment slot unavailable!");
                return;
            }
        }

        appointments.add(appointment);
        System.out.println("Appointment booked successfully!");
    }

    void displayAppointments() {
        for (Appointment a : appointments) {
            a.displayAppointment();
            System.out.println("----------------");
        }
    }
}

public class Main7 {
    public static void main(String[] args) {

        Doctor d1 = new Doctor(1, "Dr. Kumar", "Cardiology");
        Patient p1 = new Patient(101, "Rahul", 25);
        Patient p2 = new Patient(102, "Priya", 22);

        Hospital hospital = new Hospital();

        Appointment a1 = new Appointment(
            d1, p1, "2026-12-10 10:00", 500
        );

        Appointment a2 = new Appointment(
            d1, p2, "2026-12-10 10:00", 500
        );

        hospital.bookAppointment(a1);
        hospital.bookAppointment(a2);

        System.out.println("\nAppointment Details:");
        hospital.displayAppointments();
    }
}
