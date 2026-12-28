/*
Name: Doku Terhoe Angelina
Student ID: 22446741
Question 3: Polymorphism
*/

public class Payroll {

    // Calculate total payroll for all employees
    public static double totalPayroll(Employee[] employees) {

        double total = 0;

        for (Employee employee : employees) {
            total += employee.calculatePay();
        }

        return total;
    }

    // Calculate bonus of 10%
    public static double calculateBonus(Employee employee) {
        return employee.calculatePay() * 0.10;
    }

    // Calculate bonus using a given percentage
    public static double calculateBonus(Employee employee, double percent) {
        return employee.calculatePay() * (percent / 100);
    }

    // Describe employee details
    public static String describe(Employee employee) {

        if (employee instanceof HourlyEmployee hourly) {
            return employee.getName()
                    + " worked " + hourly.getHoursWorked() + " hours.";
        }

        if (employee instanceof CommissionEmployee commission) {
            return employee.getName()
                    + " made sales of GHS "
                    + String.format("%.2f", commission.getSalesTotal()) + ".";
        }

        if (employee instanceof Intern) {
            return employee.getName()
                    + " receives a fixed stipend of GHS 1200.00.";
        }

        return employee.getName() + " is a salaried employee.";
    }
}