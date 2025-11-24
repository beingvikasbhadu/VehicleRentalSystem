import bill.Bill;
import bill.PaymentStrategyType;
import costStrategy.CostStrategyType;
import location.Location;
import rentManagement.RentManagement;
import reservations.Reservation;
import store.Store;
import vehicle.Bike;
import vehicle.Vehicle;
import vehicle.VehicleStatus;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        RentManagement rentManagement=new RentManagement();


        Location location=new Location("Jodhpur","Mandore","342901");

        Store store =new Store(location);

        rentManagement.addStore(store);
        Store nearestStore=rentManagement.getNearestStoreToLocation(location);

        store.addBike(new Bike("1234", VehicleStatus.ACTIVE,100.0));
        System.out.println(store);
       Vehicle bike= nearestStore.getAllAvailableBikes().get(0);

       Reservation reservation=store.bookBike(bike, CostStrategyType.HOUR);
       Vehicle vehicle=store.checkIn(reservation);
       Bill bill=store.checkOut(reservation);
       System.out.println(reservation);
       System.out.println(bill);
       store.payBill(bill, PaymentStrategyType.CREDIT);


    }
}