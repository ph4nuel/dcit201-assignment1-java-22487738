/*
 * Name: Phanuel Adote Yannick Akpabie
 * Student ID: 22487738
 * Question 3: Polymorphism (Staff Payroll)
 */
public class Payroll {

    public static double totalPayroll(Employee[] staff) {
        double total = 0;
        for (Employee e : staff) {
            total += e.calculatePay();
        }
        return total;
    }

    // Overload 1: default bonus of 10%
    public static double calculateBonus(Employee e) {
        return calculateBonus(e, 10);
    }

    // Overload 2: percent is a whole-number percentage, e.g. 15 means 15%
    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent / 100;
    }

    public static String describe(Employee e) {
        // Pattern matching: tests the type and declares h (or c) in one step
        if (e instanceof HourlyEmployee h) {
            return h.getName() + " worked " + h.getHoursWorked() + " hours";
        } else if (e instanceof CommissionEmployee c) {
            return String.format("%s sold goods worth GHS %.2f", c.getName(), c.getSalesTotal());
        } else {
            return String.format("%s is on a fixed amount of GHS %.2f", e.getName(), e.calculatePay());
        }
    }
}
