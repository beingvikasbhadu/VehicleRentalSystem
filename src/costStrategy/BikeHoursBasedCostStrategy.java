package costStrategy;

import java.time.Duration;
import java.time.LocalDateTime;

public class BikeHoursBasedCostStrategy implements  BikeCostStrategy {

    @Override
    public Double costCalulation(LocalDateTime checkInTime, LocalDateTime checkoutTime, Double price) {
        long hours = Duration.between(checkInTime, checkoutTime).toHours();
        return hours * price*.6;
    }
}
