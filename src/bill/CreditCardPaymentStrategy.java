package bill;

public class CreditCardPaymentStrategy implements  PaymentStrategy{

    @Override
    public boolean pay(Double price) {
        System.out.println("Paid using credit card:"+price);
        return true;
    }
}
