package costStrategy;

import vehicle.VehicleType;

import static costStrategy.CostStrategyType.HOUR;

public class CostStrategyFactory {

    public static CostStrategy getInstance(VehicleType vehicleType, CostStrategyType costStrategyType)
    {
        switch(vehicleType)
        {
            case BIKE:
            switch(costStrategyType) {

                case MINUTE:
                    return new BikeMinuteBasedCostStrategy();
                case HOUR:
                    return new BikeHoursBasedCostStrategy();
                default:
                    return null;

            }
            case CAR:
                switch (costStrategyType)
                {
                    case MINUTE:
                        return new CarMinuteBasedCostStrategy();
                    case HOUR:
                        return new CarHoursBasedCostStrategy();
                    default:
                        return null;
                }
            default:
                return null;

        }
    }
}
