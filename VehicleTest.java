package Inheritance;
// Name: Eyiram Kofi Ashiagbor
// SID: 22470134
// Question 2:Inheritance
public class VehicleTest {
    
    public static void main(String[] args) {
        Vehicle[] vehicles = new Vehicle[4];

        vehicles[0] = new Vehicle("V001", 4, 10.0);
        vehicles[1] = new Trotro("V002", 15, 3.50, "Circle - Madina");
        vehicles[2] = new Taxi("V003", 2.00, true);
        vehicles[3] = new IntercityBus("V004", 45, 12.00, "VIP Jeoun");

        double km = 20.0;

        System.out.println("Fares for a " + km + " km trip:");
        for (int i = 0; i < vehicles.length; i++) {
            Vehicle currentVehicle = vehicles[i];
            System.out.println(currentVehicle.getDetails());
            System.out.println("Fare: GHS " + currentVehicle.calculateFare(km));
        }
    }
}