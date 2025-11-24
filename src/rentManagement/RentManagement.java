package rentManagement;

import location.Location;
import store.Store;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class RentManagement {
    List<Store> stores=new ArrayList<>();

    public void addStore(Store store)
    {
        stores.add(store);
    }
    public void removeStore(Store store)
    {
        stores.remove(store);
    }

    public List<Store> getAllStoreOnLocation(Location location)
    {
        return stores.stream().filter(store->store.equals(store.getLocation())).collect(Collectors.toList());
    }

    public Store getNearestStoreToLocation(Location location)
    {
        System.out.println("stores.size:"+stores.size());
          // some logic for nearest
        return stores.stream().filter(store->location.equals(store.getLocation())).collect(Collectors.toList()).get(0);
    }
}
