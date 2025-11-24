package vehicle;

public class Bike extends Vehicle{
    public Bike(String number, VehicleStatus vehicleStatus,Double price) {
        super(VehicleType.BIKE, number, vehicleStatus,price);
    }
}
