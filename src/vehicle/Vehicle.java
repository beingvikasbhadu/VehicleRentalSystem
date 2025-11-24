package vehicle;

import java.util.Objects;

public class Vehicle {
    private VehicleType vehicleType;
    private String number;
    private VehicleStatus vehicleStatus;
    private Double price;
    private Boolean isBooked;

    public Vehicle(VehicleType vehicleType, String number, VehicleStatus vehicleStatus, Double price) {
        this.vehicleType = vehicleType;
        this.number = number;
        this.vehicleStatus = vehicleStatus;
        this.price = price;
        this.isBooked = false;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public String getNumber() {
        return number;
    }

    public void bookVehicle() {
        this.isBooked = true;
    }

    public VehicleStatus getVehicleStatus() {
        return vehicleStatus;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Boolean isBooked() {
        return isBooked;
    }

    public void setBooked(Boolean booked) {
        isBooked = booked;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Vehicle vehicle = (Vehicle) o;
        return vehicleType == vehicle.vehicleType && Objects.equals(number, vehicle.number) && vehicleStatus == vehicle.vehicleStatus && Objects.equals(price, vehicle.price) && Objects.equals(isBooked, vehicle.isBooked);
    }

    @Override
    public String toString() {
        return "Vehicle{" +
                "vehicleType=" + vehicleType +
                ", number='" + number + '\'' +
                ", vehicleStatus=" + vehicleStatus +
                ", price=" + price +
                ", isBooked=" + isBooked +
                '}';
    }
}
