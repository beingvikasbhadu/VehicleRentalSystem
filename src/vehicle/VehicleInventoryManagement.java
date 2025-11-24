package vehicle;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class VehicleInventoryManagement {
    List<Vehicle> vehicles=new ArrayList<>();

    public void bookVehicle(Vehicle vehicle)
    {
        vehicle.bookVehicle();
    }
    public void addVehicle(Vehicle vehicle)
    {
        this.vehicles.add(vehicle);
    }

    public void removeVehicle(Vehicle vehicle)
    {
        this.vehicles.remove(vehicle);
    }

    public List<Vehicle> getAllVehicles()
    {
        return vehicles;
    }

    public List<Vehicle> getAvaliableVehicles()
    {
        return vehicles.stream().filter(v->v.getVehicleStatus()==VehicleStatus.ACTIVE && v.isBooked()==false).collect(Collectors.toList());
    }

}
