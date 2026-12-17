
package hospital;

import java.util.ArrayList;

public class HospitalService {

    private ArrayList<Patient> patients = new ArrayList<>();
    private ArrayList<Doctor> doctors = new ArrayList<>();
    private ArrayList<Appointment> appointments = new ArrayList<>();

    private int appointmentCounter = 1001;

    public HospitalService() {

        doctors.add(new Doctor(1, "Dr. Arun", "Cardiologist"));
        doctors.add(new Doctor(2, "Dr. Priya", "Dermatologist"));
        doctors.add(new Doctor(3, "Dr. Ravi", "Neurologist"));
    }

    public void registerPatient(Patient patient) {

        if (!patient.isValid()) {
            System.out.println("Invalid Patient Details!");
            System.out.println("Check ID, Name, Age, Gender and Phone Number.");
            return;
        }

        for (Patient p : patients) {
            if (p.getPatientId() == patient.getPatientId()) {
                System.out.println("Patient ID already exists!");
                return;
            }
        }

        patients.add(patient);
        System.out.println("Patient Registered Successfully!");
    }

    public void displayDoctors() {

        System.out.println("\n===== AVAILABLE DOCTORS =====");

        for (Doctor doctor : doctors) {
            doctor.displayDoctor();
        }
    }

    public void bookAppointment(int patientId, int doctorId,
                                String date, String time) {

        // Validate appointment date and time
        if (!Appointment.isValidDateTime(date, time)) {
            System.out.println("Invalid Date or Time!");
            return;
        }

        Patient selectedPatient = null;
        Doctor selectedDoctor = null;

        for (Patient p : patients) {
            if (p.getPatientId() == patientId) {
                selectedPatient = p;
                break;
            }
        }

        for (Doctor d : doctors) {
            if (d.getDoctorId() == doctorId) {
                selectedDoctor = d;
                break;
            }
        }

        if (selectedPatient == null) {
            System.out.println("Patient Not Found!");
            return;
        }

        if (selectedDoctor == null) {
            System.out.println("Doctor Not Found!");
            return;
        }

        // Check doctor availability
        for (Appointment a : appointments) {

            if (a.getDoctor().getDoctorId() == doctorId &&
                a.getDate().equalsIgnoreCase(date) &&
                a.getTime().equalsIgnoreCase(time)) {

                System.out.println("Doctor is already booked at this time!");
                return;
            }
        }

        Appointment appointment = new Appointment(
                appointmentCounter++, selectedPatient,
                selectedDoctor, date, time);

        appointments.add(appointment);

        System.out.println("Appointment Booked Successfully!");
        appointment.displayAppointment();
    }

    public void viewAppointments() {

        if (appointments.isEmpty()) {
            System.out.println("No Appointments Found!");
            return;
        }

        for (Appointment appointment : appointments) {
            appointment.displayAppointment();
        }
    }

    public void cancelAppointment(int appointmentId) {

        for (Appointment a : appointments) {
            if (a.getAppointmentId() == appointmentId) {
                appointments.remove(a);
                System.out.println("Appointment Cancelled Successfully!");
                return;
            }
        }

        System.out.println("Appointment Not Found!");
    }
}
