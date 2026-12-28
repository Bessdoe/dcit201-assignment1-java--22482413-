//Name: Bess Edudzi Doe-Dartey
//Index Number: 22482413
//Question Number: 3
public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Ama Mensah", "STF-001", 4500.00),
            new HourlyEmployee("Kojo Owusu", "STF-002", 25.00, 170.0),
            new CommissionEmployee("Abena Serwaa", "STF-003", 2000.00, 30000.00, 0.05),
            new Intern("Yaw Boateng", "STF-004")
        };

        System.out.println("=== Staff Payroll ===");
        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("%nTotal Payroll: GHS %.2f%n", Payroll.totalPayroll(staff));

        Employee sample = staff[0];
        System.out.printf("%nBonus for %s (default 10%%): GHS %.2f%n",
                sample.getName(), Payroll.calculateBonus(sample));
        System.out.printf("Bonus for %s (15%%): GHS %.2f%n",
                sample.getName(), Payroll.calculateBonus(sample, 15.0));

        System.out.println("\n=== Staff Descriptions ===");
        for (Employee e : staff) {
            Payroll.describe(e);
        }
    }
}