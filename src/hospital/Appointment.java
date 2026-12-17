
package hospital;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Appointment {

    private int appointmentId;
    private Patient patient;
    private Doctor doctor;
    private String date;
    private String time;

    public Appointment(int appointmentId, Patient patient,
                       Doctor doctor, String date, String time) {
        this.appointmentId = appointmentId;
        this.patient = patient;
        this.doctor = doctor;
        this.date = date;
        this.time = time;
    }

    public int getAppointmentId() {
        return appointmentId;
    }

    public Patient getPatient() {
        return patient;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public String getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }

    public void displayAppointment() {
        System.out.println("\n===== APPOINTMENT DETAILS =====");
        System.out.println("Appointment ID: " + appointmentId);
        System.out.println("Patient Name: " + patient.getName());
        System.out.println("Doctor Name: " + doctor.getDoctorName());
        System.out.println("Specialization: " + doctor.getSpecialization());
        System.out.println("Date: " + date);
        System.out.println("Time: " + time);
    }

    // Date and Time Validation
    public static boolean isValidDateTime(String date, String time) {

        try {
            DateTimeFormatter dateFormat =
                    DateTimeFormatter.ofPattern("dd-MM-uuuu");

            LocalDate appointmentDate =
                    LocalDate.parse(date, dateFormat);

            DateTimeFormatter timeFormat =
                    DateTimeFormatter.ofPattern("h:mm a");

            LocalTime.parse(time.toUpperCase(), timeFormat);

            return !appointmentDate.isBefore(LocalDate.now());

        } catch (Exception e) {
            return false;
        }
    }
}
