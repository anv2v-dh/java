package week6;

/** Parent class for people in hospital. */
class Person {
    private String personID, name, gender, address, contactDetails;
    private int age;

    public Person(String personID, String name, int age, String gender, String address, String contactDetails) {
        this.personID = personID; this.name = name; this.age = age;
        this.gender = gender; this.address = address; this.contactDetails = contactDetails;
    }

    /** Displays personal details. */
    public void viewPersonalDetails() {
        System.out.println(personID + " | " + name + " | " + age + " | " + gender + " | " + address + " | " + contactDetails);
    }
    public String getName() { return name; }
}

/** Child class representing a patient. */
class Patient extends Person {
    private String patientID;

    public Patient(String personID, String name, int age, String gender, String address, String contactDetails, String patientID) {
        super(personID, name, age, gender, address, contactDetails);
        this.patientID = patientID;
    }

    /** Books appointment with doctor. */
    public void bookAppointment(Doctor doc, Appointment app) {
        System.out.println(getName() + " booked " + app.getAppointmentID() + " with Dr. " + doc.getName());
    }
}

/** Child class representing a doctor. */
class Doctor extends Person {
    private String doctorID, department;

    public Doctor(String personID, String name, int age, String gender, String address, String contactDetails, String doctorID, String department) {
        super(personID, name, age, gender, address, contactDetails);
        this.doctorID = doctorID; this.department = department;
    }

    /** Shows patient details. */
    public void seePatientDetails(Patient p) { p.viewPersonalDetails(); }

    /** Prescribes treatment to patient. */
    public void prescribeTreatment(Patient p, Treatment t) {
        System.out.println("Dr. " + getName() + " prescribed " + t.getType() + " to " + p.getName());
    }
}

/** Represents a patient-doctor appointment. */
class Appointment {
    private String appointmentID, appointmentDate, appointmentTime;
    private Patient patient;
    private Doctor doctor;

    public Appointment(String appointmentID, String appointmentDate, String appointmentTime, Patient patient, Doctor doctor) {
        this.appointmentID = appointmentID; this.appointmentDate = appointmentDate;
        this.appointmentTime = appointmentTime; this.patient = patient; this.doctor = doctor;
    }

    public String getAppointmentID() { return appointmentID; }
    /** Reschedules appointment. */
    public void rescheduleAppointment(String date, String time) { this.appointmentDate = date; this.appointmentTime = time; }
    /** Cancels appointment. */
    public void cancelAppointment() { System.out.println("Cancelled: " + appointmentID); }
    /** Shows appointment info. */
    public void viewAppointmentDetails() {
        System.out.println(appointmentID + " | " + appointmentDate + " " + appointmentTime + " | " + patient.getName() + " | " + doctor.getName());
    }
}

/** Represents a prescribed treatment. */
class Treatment {
    private String treatmentID, type, description;

    public Treatment(String treatmentID, String type, String description) {
        this.treatmentID = treatmentID; this.type = type; this.description = description;
    }

    public String getType() { return type; }
    /** Updates description. */
    public void updateDescription(String desc) { this.description = desc; }
    /** Displays treatment details. */
    public void viewTreatmentDetails() { System.out.println(treatmentID + " | " + type + " | " + description); }
}

/** Test runner for Hospital Management System. */
public class HospitalSystem {
    public static void main(String[] args) {
        Patient p = new Patient("P1", "Arnav", 20, "M", "KTM", "9800", "PAT1");
        Doctor d = new Doctor("D1", "Dr. Ram", 45, "M", "KTM", "9811", "DOC1", "Cardio");
        Appointment a = new Appointment("A1", "2026-12-27", "10:00", p, d);
        Treatment t = new Treatment("T1", "Medication", "Paracetamol");

        p.bookAppointment(d, a);
        d.seePatientDetails(p);
        d.prescribeTreatment(p, t);
        a.viewAppointmentDetails();
        t.viewTreatmentDetails();
    }
}