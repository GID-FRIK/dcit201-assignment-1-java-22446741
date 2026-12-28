/*
Name: Doku Terhoe Angelina
Student ID: 22446741
Question 3: Polymorphism
*/

public class Intern extends Employee {

    public static final double INTERN_STIPEND = 1200.00;

    // Constructor
    public Intern(String name, String staffId) {
        super(name, staffId, INTERN_STIPEND);
    }

    // Return employee role
    @Override
    public String getRole() {
        return "Intern";
    }
}
