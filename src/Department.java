public class Department {
    private String departmentName;
    private Doctor[] doctors;

    public Department(String departmentName, Doctor[] doctors) {
        this.departmentName = departmentName;
        this.doctors = doctors;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public Doctor[] getDoctors() {
        return doctors;
    }

    public void displayDepartment() {
        System.out.println("Department: " + departmentName);

        System.out.println("Doctors:");

        for (Doctor doctor : doctors) {
            doctor.displayInfo();
            System.out.println("       ");
        }
    }
}
