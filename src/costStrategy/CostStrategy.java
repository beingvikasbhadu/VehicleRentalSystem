package costStrategy;

import java.time.LocalDateTime;

public interface CostStrategy {
    public Double costCalulation(LocalDateTime checkInTime, LocalDateTime checkoutTime, Double price);
}
