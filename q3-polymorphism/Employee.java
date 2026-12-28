/*
Name: Doku Terhoe Angelina
Student ID: 22446741
Question 3: Polymorphism
*/

public class Employee {

    private String name;
    private String staffId;
    private double monthlySalary;

    // Constructor
    public Employee(String name, String staffId, double monthlySalary) {
        this.name = name;
        this.staffId = staffId;
        this.monthlySalary = monthlySalary;
    }

    // Get employee name
    public String getName() {
        return name;
    }

    // Get staff ID
    public String getStaffId() {
        return staffId;
    }

    // Calculate employee pay
    public double calculatePay() {
        return monthlySalary;
    }

    // Get employee role
    public String getRole() {
        return "Salaried";
    }

    // Display employee information
    @Override
    public String toString() {
        return "Staff ID: " + getStaffId()
                + " | Name: " + getName()
                + " | Role: " + getRole()
                + " | Pay: GHS " + String.format("%.2f", calculatePay());
    }
}