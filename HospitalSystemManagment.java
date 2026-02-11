package myLearnig;

import java.util.*;

/* ========= PARENT CLASS ========= */
abstract class Appointment {

    private int appointmentId;
    private String patientName;
    private double consultationFee;

    public Appointment(int appointmentId, String patientName, double consultationFee) {
        this.appointmentId = appointmentId;
        this.patientName = patientName;
        this.consultationFee = consultationFee;
    }

    public int getAppointmentId() {
        return appointmentId;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    public abstract double diagnosticCharge();

    public double calculateGST() {
        return (consultationFee + diagnosticCharge()) * 0.18;
    }

    public double calculateTotalBill() {
        return consultationFee + diagnosticCharge() + calculateGST();
    }

    public void display() {
        System.out.println("Appointment ID : " + appointmentId);
        System.out.println("Patient Name : " + patientName);
        System.out.println("Total Bill : ₹" + calculateTotalBill());
    }
}

/* ========= CHILD CLASSES ========= */

class GeneralDoctor extends Appointment {

    public GeneralDoctor(int id, String name) {
        super(id, name, 500);
    }

    public double diagnosticCharge() {
        return 200;
    }
}

class SpecialistDoctor extends Appointment {

    public SpecialistDoctor(int id, String name) {
        super(id, name, 1000);
    }

    public double diagnosticCharge() {
        return 500;
    }
}

class SurgeonDoctor extends Appointment {

    public SurgeonDoctor(int id, String name) {
        super(id, name, 2000);
    }

    public double diagnosticCharge() {
        return 1000;
    }
}

/* ========= MAIN CLASS ========= */

public class HospitalSystemManagment {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Appointment[] appointments = new Appointment[10];
        int count = 0;

        while (true) {

            System.out.println("\n===== HOSPITAL MENU =====");
            System.out.println("1. Book Appointment");
            System.out.println("2. Cancel Appointment");
            System.out.println("3. Display Appointments");
            System.out.println("4. Generate Total Bill");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    if (count == appointments.length) {
                        System.out.println("Appointment limit reached!");
                        break;
                    }

                    System.out.print("Enter Appointment ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Patient Name: ");
                    String name = sc.nextLine();

                    System.out.println("Select Doctor Type:");
                    System.out.println("1. General");
                    System.out.println("2. Specialist");
                    System.out.println("3. Surgeon");

                    int type = sc.nextInt();
                    Appointment app = null;

                    if (type == 1)
                        app = new GeneralDoctor(id, name);
                    else if (type == 2)
                        app = new SpecialistDoctor(id, name);
                    else if (type == 3)
                        app = new SurgeonDoctor(id, name);
                    else {
                        System.out.println("Invalid doctor type!");
                        break;
                    }

                    appointments[count++] = app;
                    System.out.println("Appointment booked successfully!");
                    break;

                case 2:

                    System.out.print("Enter Appointment ID to cancel: ");
                    int cid = sc.nextInt();
                    boolean removed = false;

                    for (int i = 0; i < count; i++) {
                        if (appointments[i].getAppointmentId() == cid) {

                            for (int j = i; j < count - 1; j++) {
                                appointments[j] = appointments[j + 1];
                            }

                            appointments[--count] = null;
                            removed = true;
                            System.out.println("Appointment cancelled!");
                            break;
                        }
                    }

                    if (!removed)
                        System.out.println("Appointment not found!");
                    break;

                case 3:

                    if (count == 0) {
                        System.out.println("No appointments available.");
                        break;
                    }

                    for (int i = 0; i < count; i++) {
                        System.out.println("---------------------");
                        appointments[i].display();
                    }
                    break;

                case 4:

                    double total = 0;

                    for (int i = 0; i < count; i++) {
                        total += appointments[i].calculateTotalBill();
                    }

                    System.out.println("Total Hospital Bill: ₹" + total);
                    break;

                case 5:
                    System.out.println("Thank you for using Hospital System!");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}