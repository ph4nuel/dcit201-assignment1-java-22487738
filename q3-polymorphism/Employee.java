/*
 * Name: Phanuel Adote Yannick Akpabie
 * Student ID: 22487738
 * Question 3: Polymorphism (Staff Payroll)
 */
public class Employee {
    private final String name;
    private final String staffId;
    private final double monthlySalary;

    public Employee(String name, String staffId, double monthlySalary) {
        this.name = name;
        this.staffId = staffId;
        this.monthlySalary = monthlySalary;
    }

    public String getName() {
        return name;
    }

    public String getStaffId() {
        return staffId;
    }

    public double calculatePay() {
        return monthlySalary;
    }

    public String getRole() {
        return "Salaried";
    }

    // Calls the methods, not the fields, so each subclass shows its own role and pay
    @Override
    public String toString() {
        return String.format("[%s] %s - %s: GHS %.2f", staffId, name, getRole(), calculatePay());
    }
}
