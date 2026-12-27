// Name: Ralph Caesar Johnson Jnr.
// Student ID: 22479745
// Question 3: Polymorphism

public class PayrollTest {

    public static void main(String[] args) {

        Employee[] staff = {

                new Employee("Ama", "E01", 4000),

                new HourlyEmployee("Kojo", "E02", 20, 170),

                new CommissionEmployee(
                        "Esi", "E03", 2000, 10000, 0.05
                ),

                new Intern("Yaw", "E04")
        };

        for (Employee e : staff) {

            System.out.println(e);

            System.out.println(Payroll.describe(e));

            System.out.println();
        }

        System.out.printf(
                "Total payroll: GHS %.2f%n",
                Payroll.totalPayroll(staff)
        );

        System.out.printf(
                "Default bonus: GHS %.2f%n",
                Payroll.calculateBonus(staff[0])
        );

        System.out.printf(
                "15%% bonus: GHS %.2f%n",
                Payroll.calculateBonus(staff[0], 15)
        );
    }
}