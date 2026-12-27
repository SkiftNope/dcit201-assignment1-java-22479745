// Name: Ralph Caesar Johnson Jnr.
// Student ID: 22479745
// Question 2: Inheritance

public class VehicleTest {

    public static void main(String[] args) {

        Vehicle[] vehicles = {

                new Vehicle("GR-1234-24", 15, 5),

                new Trotro("GT-2222-24", 15, 4,
                        "Legon to Madina"),

                new Taxi("GW-3333-24", 10, true),

                new IntercityBus("AS-4444-24", 45, 20,
                        "STC"),

                new VipBus("ER-5555-24", 40, 25,
                        "VIP", true)
        };

        for (Vehicle v : vehicles) {

            System.out.println(v.getDetails());

            System.out.printf(
                    "Fare for 20 km: GHS %.2f%n",
                    v.calculateFare(20)
            );

            System.out.println();
        }
    }
}