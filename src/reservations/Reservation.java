package reservations;

import costStrategy.CostStrategy;
import costStrategy.CostStrategyType;
import vehicle.Vehicle;

import java.time.LocalDateTime;
import java.util.UUID;

public class Reservation {
    private String id;
    private Vehicle vehicle;
    private LocalDateTime checkInTime;
    private LocalDateTime checkOutTime;
    private CostStrategy costStrategy;
    private ReservationStatus reservationStatus;
    private LocalDateTime bookingTime;

    public Reservation(Vehicle vehicle, CostStrategy costStrategy)
    {
        this.id= UUID.randomUUID().toString();
      this.vehicle=vehicle;
      this.costStrategy=costStrategy;
      this.bookingTime=LocalDateTime.now();
    }

    public void setBookingTime(LocalDateTime bookingTime)
    {
        this.bookingTime=bookingTime;
    }

    public LocalDateTime getBookingTime()
    {
        return this.bookingTime;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public LocalDateTime getCheckInTime() {
        return checkInTime;
    }

    public LocalDateTime getCheckOutTime() {
        return checkOutTime;
    }

    public CostStrategy getCostStrategy() {
        return costStrategy;
    }

    public ReservationStatus getReservationStatus() {
        return reservationStatus;
    }

    public void setCheckInTime(LocalDateTime checkInTime) {
        this.checkInTime = checkInTime;
    }

    public void setCheckOutTime(LocalDateTime checkOutTime) {
        this.checkOutTime = checkOutTime;
    }

    public void setReservationStatus(ReservationStatus reservationStatus) {
        this.reservationStatus = reservationStatus;
    }

    @Override
    public String toString() {
        return "Reservation{" +
                "id='" + id + '\'' +
                ", vehicle=" + vehicle +
                ", checkInTime=" + checkInTime +
                ", checkOutTime=" + checkOutTime +
                ", costStrategy=" + costStrategy +
                ", reservationStatus=" + reservationStatus +
                ", bookingTime=" + bookingTime +
                '}';
    }
}
