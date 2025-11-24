package bill;

import reservations.Reservation;

import java.util.UUID;

public class Bill {
    private String id;
    private Reservation reservation;
    private Double amount;
    private Boolean isPaid;

    public Bill(Reservation reservation)
    {
        this.id= UUID.randomUUID().toString();
        this.reservation=reservation;
        this.amount=reservation.getCostStrategy().costCalulation(reservation.getCheckInTime(),reservation.getCheckOutTime(),reservation.getVehicle().getPrice());
//        this.amount=0.0;
        this.isPaid=false;
    }

    public Double getAmount() {
        return amount;
    }

    public Reservation getReservation() {
        return reservation;
    }

    public Boolean getPaid() {
        return isPaid;
    }

    public void setPaid(Boolean paid) {
        isPaid = paid;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    @Override
    public String toString() {
        return "Bill{" +
                "id='" + id + '\'' +
                ", reservation=" + reservation +
                ", amount=" + amount +
                ", isPaid=" + isPaid +
                '}';
    }
}
