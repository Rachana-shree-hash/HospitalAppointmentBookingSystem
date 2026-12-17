
package hospital;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        HospitalService service = new HospitalService();

        int choice;

        do {
            System.out.println("===== HOSPITAL APPOINTMENT BOOKING SYSTEM =====");
            System.out.println("1. Patient Registration");
            System.out.println("2. Doctor Details");
            System.out.println("3. Book Appointment");
            System.out.println("4. View Appointments");
            System.out.println("5. Cancel Appointment");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");

            if (sc.hasNextInt()) {
                choice = sc.nextInt();
                sc.nextLine();
            } else {
                System.out.println("Please enter a valid number!");
                sc.nextLine();
                choice = 0;
                continue;
            }

            switch (choice) {

                case 1:
                    System.out.print("Enter Patient ID: ");

                    if (!sc.hasNextInt()) {
                        System.out.println("Invalid Patient ID!");
                        sc.nextLine();
                        break;
                    }
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Patient Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age: ");

                    if (!sc.hasNextInt()) {
                        System.out.println("Invalid Age!");
                        sc.nextLine();
                        break;
                    }
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Gender: ");
                    String gender = sc.nextLine();

                    System.out.print("Enter Phone Number: ");
                    String phone = sc.nextLine();

                    Patient patient = new Patient(
                            id, name, age, gender, phone);

                    service.registerPatient(patient);
                    break;

                case 2:
                    service.displayDoctors();
                    break;

                case 3:
                    System.out.print("Enter Patient ID: ");

                    if (!sc.hasNextInt()) {
                        System.out.println("Invalid Patient ID!");
                        sc.nextLine();
                        break;
                    }
                    int patientId = sc.nextInt();

                    System.out.print("Enter Doctor ID: ");

                    if (!sc.hasNextInt()) {
                        System.out.println("Invalid Doctor ID!");
                        sc.nextLine();
                        break;
                    }
                    int doctorId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Appointment Date: ");
                    String date = sc.nextLine();

                    System.out.print("Enter Appointment Time: ");
                    String time = sc.nextLine();

                    service.bookAppointment(
                            patientId, doctorId, date, time);
                    break;

                case 4:
                    service.viewAppointments();
                    break;

                case 5:
                    System.out.print("Enter Appointment ID to cancel: ");

                    if (!sc.hasNextInt()) {
                        System.out.println("Invalid Appointment ID!");
                        sc.nextLine();
                        break;
                    }
                    int appointmentId = sc.nextInt();
                    sc.nextLine();

                    service.cancelAppointment(appointmentId);
                    break;

                case 6:
                    System.out.println("Thank you for using our system!");
                    break;

                default:
                    System.out.println("Invalid Choice! Try Again.");
            }

        } while (choice != 6);

        sc.close();
    }
}
