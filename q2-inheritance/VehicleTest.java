/*
 * Name: Phanuel Adote Yannick Akpabie
 * Student ID: 22487738
 * Question 2: Inheritance (Transport Fares)
 */
public class VehicleTest {
    public static void main(String[] args) {
        double km = 20;

        Vehicle[] vehicles = {
            new Vehicle("GR-1234-24", 15, 5.00),
            new Trotro("GT-4521-22", 15, 3.00, "Madina - Circle"),
            new Taxi("GW-7788-23", 10.00, true),
            new Taxi("GE-3310-21", 10.00, false),
            new IntercityBus("AS-9012-23", 50, 40.00, "Metro Mass"),
            new VipBus("GN-5566-24", 32, 40.00, "VIP Jeoun", true)
        };

        for (Vehicle v : vehicles) {
            System.out.println(v.getClass().getSimpleName() + " -> " + v.getDetails());
            System.out.printf("   Fare for %.0f km: GHS %.2f%n", km, v.calculateFare(km));
        }

        // Inherited and subclass-only getters
        IntercityBus bus = new IntercityBus("AS-1000-24", 48, 35.00, "STC");
        System.out.println("Inherited getters: " + bus.getRegistrationNumber() + ", " + bus.getCapacity());
        System.out.println("Company: " + bus.getCompany());
    }
}
