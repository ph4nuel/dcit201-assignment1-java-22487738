/*
 * Name: Phanuel Adote Yannick Akpabie
 * Student ID: 22487738
 * Question 3: Polymorphism (Staff Payroll)
 */
public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Abena Owusu", "S001", 4500),
            new HourlyEmployee("Yaw Asante", "H001", 20, 170),
            new CommissionEmployee("Efua Darko", "C001", 2000, 30000, 0.05),
            new Intern("Kojo Appiah", "I001")
        };

        System.out.println("--- Staff ---");
        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.println("--- Total payroll ---");
        System.out.printf("GHS %.2f%n", Payroll.totalPayroll(staff));

        System.out.println("--- Bonus for " + staff[0].getName() + " ---");
        System.out.printf("Default 10%%: GHS %.2f%n", Payroll.calculateBonus(staff[0]));
        System.out.printf("Custom 15%%: GHS %.2f%n", Payroll.calculateBonus(staff[0], 15));

        System.out.println("--- Descriptions ---");
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }

        // Exactly 160 hours must give no overtime: 160 * 20 = 3200
        System.out.println("--- Overtime boundary ---");
        System.out.println(new HourlyEmployee("No Overtime", "H002", 20, 160));
    }
}
