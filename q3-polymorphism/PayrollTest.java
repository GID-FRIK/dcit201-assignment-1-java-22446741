/*
Name: Doku Terhoe Angelina
Student ID: 22446741
Question 3: Polymorphism
*/

public class PayrollTest {

    public static void main(String[] args) {

        // Create employees
        Employee[] employees = {
            new Employee("Ama", "ST001", 4000.00),

            new HourlyEmployee("Kofi", "ST002", 25.00, 180),

            new CommissionEmployee("Akosua", "ST003",
                    2000.00, 10000.00, 0.05),

            new Intern("Yaw", "ST004")
        };

        // Display employee information
        System.out.println("EMPLOYEE PAYROLL");
        System.out.println("==============================");

        for (Employee employee : employees) {
            System.out.println(employee);
            System.out.println(Payroll.describe(employee));
            System.out.println("------------------------------");
        }

        // Display total payroll
        System.out.printf(
            "Total Payroll: GHS %.2f%n",
            Payroll.totalPayroll(employees)
        );

        // Display bonus calculations
        System.out.printf(
            "10%% Bonus for %s: GHS %.2f%n",
            employees[0].getName(),
            Payroll.calculateBonus(employees[0])
        );

        System.out.printf(
            "15%% Bonus for %s: GHS %.2f%n",
            employees[1].getName(),
            Payroll.calculateBonus(employees[1], 15)
        );
    }
}
