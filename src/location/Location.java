package location;

import java.util.Objects;

public class Location {

  private  String city;
  private  String address;
  private  String pincode;

    public Location(String city, String address, String pincode) {
        this.city = city;
        this.address = address;
        this.pincode = pincode;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPincode() {
        return pincode;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Location location = (Location) o;
        return Objects.equals(city, location.city) && Objects.equals(address, location.address) && Objects.equals(pincode, location.pincode);
    }



    @Override
    public String toString() {
        return "Location{" +
                "city='" + city + '\'' +
                ", address='" + address + '\'' +
                ", pincode='" + pincode + '\'' +
                '}';
    }
}
