//Name: Bess Edudzi Doe-Dartey
//Index Number: 22482413
//Question Number: 2
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.00, "Madina - Circle"),
            new Taxi("GW-5678-23", 10.00, true),
            new IntercityBus("AS-9012-22", 45, 25.00, "OA Travel & Tours"),
            new VipBus("GT-3456-25", 32, 40.00, "VIP Jeoun", true)
        };

        double tripKm = 20.0;
        for (Vehicle v : vehicles) {
            System.out.printf("%s | 20 km Fare: GHS %.2f%n", v.getDetails(), v.calculateFare(tripKm));
        }
    }
}