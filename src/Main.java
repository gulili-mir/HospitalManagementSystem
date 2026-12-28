
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Patient p1 = new Patient("Gulnaz", 17, "Flu", 5000);
        Patient p2 = new Patient("Aikorkem", 18, "Cold", 3000);
        Patient p3 = new Patient();

        Patient[] patients = {p1, p2, p3};

        Doctor d1 = new Doctor("Diana", 28, "Cardiologist", 500000);
        Doctor d2 = new Doctor("Nazerke", 30, "Surgeon", 600000);
        Doctor d3 = new Doctor();

        Doctor[] doctors = {d1, d2, d3};

        Department dep1 = new Department(
                "Cardiology", new Doctor[]{d1, d3});

        Department dep2 = new Department(
                "Surgery", new Doctor[]{d2});

        Department[] departments = {dep1, dep2};

        Appointment a1 = new Appointment(
                p1, d1, "06.02.2028", "10:00", "Room 6");

        Appointment a2 = new Appointment(
                p2, d2, "16.02.2030", "09:00", "Room 1");

        Appointment a3 = new Appointment(
                p3, d3, "28.12.2026", "16:00", "Room 11");

        Appointment[] appointments = {a1, a2, a3};

        Person[] people = {p1, p2, p3, d1, d2, d3};

        System.out.println(" ");

        for (Person person : people) {
            person.displayInfo();
            System.out.println("-----");
        }

        int choice = -1;

        do {
            System.out.println("\n");
            System.out.println("1. Display patients");
            System.out.println("2. Display doctors");
            System.out.println("3. Display departments");
            System.out.println("4. Display appointments");
            System.out.println("5. Find person by ID");
            System.out.println("6. Add patient charge");
            System.out.println("7. Pay patient bill");
            System.out.println("8. Update doctor specialization");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            choice = readInt(sc);

            switch (choice) {

                case 1:
                    System.out.println("\n===== PATIENTS =====");

                    for (Patient p : patients) {
                        System.out.println(p);
                    }
                    break;

                case 2:
                    System.out.println("\n===== DOCTORS =====");

                    for (Doctor d : doctors) {
                        System.out.println(d);
                    }
                    break;

                case 3:
                    System.out.println();

                    for (Department dep : departments) {
                        dep.displayDepartment();
                    }
                    break;

                case 4:
                    System.out.println();

                    for (Appointment a : appointments) {
                        a.displayAppointment();
                    }
                    break;

                case 5:
                    System.out.print("Enter ID: ");
                    int id = readInt(sc);

                    boolean found = false;

                    for (Person person : people) {
                        if (person.getId() == id) {
                            person.displayInfo();
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Person not found!");
                    }
                    break;

                case 6:
                    System.out.print("Enter patient ID: ");
                    int patientId = readInt(sc);

                    Patient patient1 = findPatient(patients, patientId);

                    if (patient1 == null) {
                        System.out.println("Patient not found!");
                        break;
                    }

                    System.out.print("Enter charge amount: ");
                    double charge = readDouble(sc);

                    if (patient1.addCharge(charge)) {
                        System.out.println("Charge added successfully!");
                        System.out.println("New balance: "
                                + patient1.getOutstandingBalance());
                    } else {
                        System.out.println("Invalid charge amount!");
                    }
                    break;

                case 7:
                    System.out.print("Enter patient ID: ");
                    int payId = readInt(sc);

                    Patient patient2 = findPatient(patients, payId);

                    if (patient2 == null) {
                        System.out.println("Patient not found!");
                        break;
                    }

                    System.out.println("Current balance: "
                            + patient2.getOutstandingBalance());

                    System.out.print("Enter payment amount: ");
                    double payment = readDouble(sc);

                    if (patient2.payBill(payment)) {
                        System.out.println("Payment successful!");
                        System.out.println("Remaining balance: "
                                + patient2.getOutstandingBalance());
                    } else {
                        System.out.println("Payment rejected!");
                        System.out.println("Balance unchanged: "
                                + patient2.getOutstandingBalance());
                    }
                    break;

                case 8:
                    System.out.print("Enter doctor ID: ");
                    int doctorId = readInt(sc);

                    Doctor doctor = findDoctor(doctors, doctorId);

                    if (doctor == null) {
                        System.out.println("Doctor not found!");
                        break;
                    }

                    System.out.print("Enter new specialization: ");
                    String newSpecialization = sc.nextLine();

                    doctor.setSpecialization(newSpecialization);

                    if (doctor.getSpecialization().equals(newSpecialization)) {
                        System.out.println("Specialization updated!");
                    } else {
                        System.out.println("Invalid specialization!");
                    }
                    break;

                case 0:
                    System.out.println("Thank you! Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 0);

        sc.close();
    }

    public static Patient findPatient(Patient[] patients, int id) {
        for (Patient p : patients) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    public static Doctor findDoctor(Doctor[] doctors, int id) {
        for (Doctor d : doctors) {
            if (d.getId() == id) {
                return d;
            }
        }
        return null;
    }

    public static int readInt(Scanner sc) {
        while (true) {
            String input = sc.nextLine();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.print("enter a valid integer: ");
            }
        }
    }

    public static double readDouble(Scanner sc) {
        while (true) {
            String input = sc.nextLine();

            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }
}
