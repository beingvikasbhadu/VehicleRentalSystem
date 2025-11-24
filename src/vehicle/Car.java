package vehicle;

public class Car extends Vehicle{
    public Car(String number, VehicleStatus vehicleStatus,Double price) {
        super(VehicleType.CAR, number, vehicleStatus,price);
    }
}
