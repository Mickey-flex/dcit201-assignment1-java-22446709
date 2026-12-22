//NAME: MICHAEL GYAMENA
//STUDENT ID: 22446709
//QUESTION2: INHERITANCE

public class VehicleTest {
    public static void main(String[] args){
        Vehicle[] vehicles = {
                new Trotro("GW-6456-26", 18, 8.0, "Lapaz-Madina" ),
                new Taxi("GS-0233-12", 25.0, true ),
                new IntercityBus("GA-2334-25", 50, 20.0, "AYALOLO" ),
                new VipBus("GR-0002-26", 50, 150.0, "Nagode Transport",true ),
        };

        for (Vehicle vehicle : vehicles){
            System.out.println(vehicle.getDetails());
            System.out.println("Fare for 20km: GHS " + vehicle.calculateFare(20));
            System.out.println("----------------------------------------------------------------------");
        }
    }
}
