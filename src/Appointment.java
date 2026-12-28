public class Appointment {
    private Patient patient;
    private Doctor doctor;
    private final AppointmentDetails details;

    public Appointment(Patient patient, Doctor doctor,
                       String date, String time, String room) {

        this.patient = patient;
        this.doctor = doctor;

        this.details = new AppointmentDetails(date, time, room);
    }

    public void displayAppointment() {
        System.out.println("===== APPOINTMENT =====");

        System.out.println("Patient:");
        patient.displayInfo();

        System.out.println("\nDoctor:");
        doctor.displayInfo();

        System.out.println("\nAppointment Details:");
        System.out.println(details);
    }

    public Patient getPatient() {
        return patient;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public AppointmentDetails getDetails() {
        return details;
    }
}
