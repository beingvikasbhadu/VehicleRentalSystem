package bill;

public class CashPaymentStrategy implements  PaymentStrategy{
    @Override
    public boolean pay(Double price) {
        System.out.println("Paid using cash:"+price);
        return true;
    }
}
