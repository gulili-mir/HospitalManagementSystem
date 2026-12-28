public class Doctor extends Person {
    private String specialization;
    private double salary;

    public Doctor() {
        super();
        this.specialization = "Not assigned";
        this.salary = 0;
    }

    public Doctor(String name, int age,
                  String specialization, double salary) {
        super(name, age);

        if (isValidText(specialization)) {
            this.specialization = specialization;
        } else {
            this.specialization = "Not assigned";
        }

        if (isValidSalary(salary)) {
            this.salary = salary;
        } else {
            this.salary = 0;
        }
    }

    private boolean isValidText(String text) {
        return text != null && !text.trim().isEmpty();
    }

    private boolean isValidSalary(double salary) {
        return Double.isFinite(salary) && salary >= 0;
    }

    public String getSpecialization() {
        return specialization;
    }

    public double getSalary() {
        return salary;
    }

    public void setSpecialization(String specialization) {
        if (isValidText(specialization)) {
            this.specialization = specialization;
        }
    }

    public void setSalary(double salary) {
        if (isValidSalary(salary)) {
            this.salary = salary;
        }
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Specialization: " + specialization);
        System.out.println("Salary: " + salary);
    }

    @Override
    public String toString() {
        return super.toString()
                + ", Specialization: " + specialization
                + ", Salary: " + salary;
    }
}
