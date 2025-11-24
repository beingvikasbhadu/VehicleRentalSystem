package costStrategy;

import java.time.Duration;
import java.time.LocalDateTime;

public class CarMinuteBasedCostStrategy implements CarCostStrategy{
    @Override
    public Double costCalulation(LocalDateTime checkInTime, LocalDateTime checkoutTime, Double price) {
        long minutes = Duration.between(checkInTime, checkoutTime).toMinutes();
        return minutes*price*.8;
    }
}
