public class Patient extends Person implements Billable {
    private String diagnosis;
    private double outstandingBalance;

    public Patient() {
        super();
        this.diagnosis = "Not assigned";
        this.outstandingBalance = 0;
    }

    public Patient(String name, int age, String diagnosis, double outstandingBalance) {
        super(name, age);

        if (isValidText(diagnosis)) {
            this.diagnosis = diagnosis;
        } else {
            this.diagnosis = "Not assigned";
        }

        if (isValidAmount(outstandingBalance)) {
            this.outstandingBalance = outstandingBalance;
        } else {
            this.outstandingBalance = 0;
        }
    }

    private boolean isValidText(String text) {
        return text != null && !text.trim().isEmpty();
    }

    private boolean isValidAmount(double amount) {
        return Double.isFinite(amount) && amount >= 0;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public double getOutstandingBalance() {
        return outstandingBalance;
    }

    public boolean addCharge(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            return false;
        }

        double newBalance = outstandingBalance + amount;

        if (!Double.isFinite(newBalance)) {
            return false;
        }

        outstandingBalance = newBalance;
        return true;
    }

    public boolean payBill(double amount) {
        if (!Double.isFinite(amount) || amount <= 0 ||
                amount > outstandingBalance) {
            return false;
        }

        outstandingBalance -= amount;
        return true;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Diagnosis: " + diagnosis);
        System.out.println("Balance: " + outstandingBalance);
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Diagnosis: " + diagnosis +
                ", Balance: " + outstandingBalance;
    }

    public void showPatientId() {
        System.out.println("Patient ID: " + id);
    }
    String getPatientSummary() {
        return "Patient: " + getName()
                + ", Diagnosis: " + diagnosis;
    }
}
