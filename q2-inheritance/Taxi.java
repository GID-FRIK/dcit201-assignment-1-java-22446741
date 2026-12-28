/*
Name: Doku Terhoe Angelina
Student ID: 22446741
Question 2: Inheritance
*/

public class Taxi extends Vehicle {

    private boolean airConditioned;

    // Constructor
    public Taxi(String registrationNumber, double baseFare,
                boolean airConditioned) {
        super(registrationNumber, 4, baseFare);
        this.airConditioned = airConditioned;
    }

    // Calculate taxi fare
    @Override
    public double calculateFare(double km) {
        double fare = super.calculateFare(km);

        if (airConditioned) {
            fare = fare * 1.20;
        }

        return fare;
    }

    // Display taxi details
    @Override
    public String getDetails() {
        return super.getDetails()
                + " | Air Conditioned: " + airConditioned;
    }
}
