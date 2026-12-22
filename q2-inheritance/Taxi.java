/*
 * Name: Phanuel Adote Yannick Akpabie
 * Student ID: 22487738
 * Question 2: Inheritance (Transport Fares)
 */
public class Taxi extends Vehicle {
    private static final int TAXI_CAPACITY = 4;

    private final boolean airConditioned;

    // No capacity parameter: every taxi carries 4 passengers
    public Taxi(String reg, double baseFare, boolean airConditioned) {
        super(reg, TAXI_CAPACITY, baseFare);
        this.airConditioned = airConditioned;
    }

    @Override
    public double calculateFare(double km) {
        double fare = super.calculateFare(km);
        if (airConditioned) {
            fare = fare * 1.20; // 20% more for A/C
        }
        return fare;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | A/C: " + (airConditioned ? "Yes" : "No");
    }
}
