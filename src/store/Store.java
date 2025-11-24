package store;

import bill.Bill;
import bill.PaymentStrategyFactory;
import bill.PaymentStrategyType;
import costStrategy.CostStrategy;
import costStrategy.CostStrategyFactory;
import costStrategy.CostStrategyType;
import location.Location;
import reservations.Reservation;
import vehicle.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class Store {
    private String id;
    private Location location;
    private VehicleInventoryManagement bikeInventoryManagement;
    private VehicleInventoryManagement carInventoryManagement;
    private List<Reservation> reservations;

    public Store(Location location)
    {
        this.location=location;
        this.id= UUID.randomUUID().toString();
        this.bikeInventoryManagement=new BikeInventoryManagement();
        this.carInventoryManagement=new CarInventoryManagement();
        this.reservations= new ArrayList<>();
    }

    public void addBike(Vehicle vehicle)
    {
        bikeInventoryManagement.addVehicle(vehicle);
    }

    public void addCar(Vehicle vehicle)
    {
        carInventoryManagement.addVehicle(vehicle);
    }

    public void removeBike(Vehicle vehicle)
    {
        bikeInventoryManagement.removeVehicle(vehicle);
    }

    public void removeCar(Vehicle vehicle)
    {
        carInventoryManagement.removeVehicle(vehicle);
    }

    public List<Vehicle> getAllBike()
    {
        return bikeInventoryManagement.getAllVehicles();
    }

    public List<Vehicle> getAllCar()
    {
        return carInventoryManagement.getAllVehicles();
    }

    public List<Vehicle> getAllAvailableBikes()
    {
        return bikeInventoryManagement.getAvaliableVehicles();
    }

    public List<Vehicle> getAllAvailableCars()
    {
        return carInventoryManagement.getAvaliableVehicles();
    }


    public List<Reservation> getAllReservations()
    {
        return this.reservations;
    }

    public List<Reservation> getReservations(Vehicle vehicle)
    {
        return reservations.stream().filter(r->r.getVehicle()==vehicle).collect(Collectors.toList());
    }

    public Reservation getLatestReservation(Vehicle vehicle)
    {
        return reservations.stream()
                .filter(r -> r.getVehicle().equals(vehicle))
                .max(Comparator.comparing(Reservation::getCheckInTime))
                .orElse(null);
    }

    public Reservation bookBike(Vehicle bike, CostStrategyType costStrategyType)
    {
     bikeInventoryManagement.bookVehicle(bike);
     CostStrategy costStrategy= CostStrategyFactory.getInstance(VehicleType.BIKE,costStrategyType);
     Reservation reservation=new Reservation(bike,costStrategy);
     return reservation;
    }

    public Vehicle checkIn(Reservation reservation)
    {
        Vehicle bookedVehicle=reservation.getVehicle();
        reservation.setCheckInTime(LocalDateTime.now());
        return bookedVehicle;
    }

    public Bill checkOut(Reservation reservation)
    {
        reservation.setCheckOutTime(LocalDateTime.now());
        reservation.getVehicle().setBooked(false);
        return new Bill(reservation);
    }

    public void payBill(Bill bill, PaymentStrategyType paymentStrategyType)
    {
        PaymentStrategyFactory.getInstance(paymentStrategyType).payBill(bill);
    }

    public Location getLocation()
    {
        return location;
    }

    @Override
    public String toString() {
        return "Store{" +
                "id='" + id + '\'' +
                ", location=" + location +
                ", bikeInventoryManagement=" + bikeInventoryManagement +
                ", carInventoryManagement=" + carInventoryManagement +
                ", reservations=" + reservations +
                '}';
    }
}
