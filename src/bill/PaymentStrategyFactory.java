package bill;

public class PaymentStrategyFactory {

    public static Payment getInstance(PaymentStrategyType paymentStrategyType)
    {
        switch(paymentStrategyType)
        {
            case CASH:
                return new Payment(new CashPaymentStrategy());
            case CREDIT:
                return new Payment(new CreditCardPaymentStrategy());
            default:
                return null;
        }
    }
}
