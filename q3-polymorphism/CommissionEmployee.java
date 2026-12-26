/*
 * Name: Phanuel Adote Yannick Akpabie
 * Student ID: 22487738
 * Question 3: Polymorphism (Staff Payroll)
 */
public class CommissionEmployee extends Employee {
    private final double salesTotal;
    private final double commissionRate; // as a fraction, e.g. 0.05 means 5%

    public CommissionEmployee(String name, String staffId, double baseSalary,
                              double salesTotal, double commissionRate) {
        super(name, staffId, baseSalary);
        this.salesTotal = salesTotal;
        this.commissionRate = commissionRate;
    }

    public double getSalesTotal() {
        return salesTotal;
    }

    @Override
    public double calculatePay() {
        return super.calculatePay() + salesTotal * commissionRate;
    }

    @Override
    public String getRole() {
        return "Commission";
    }
}
