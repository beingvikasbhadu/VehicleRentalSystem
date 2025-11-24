package bill;

public class Payment {
    private PaymentStrategy paymentStrategy;


    public Payment(PaymentStrategy paymentStrategy)
    {
        this.paymentStrategy=paymentStrategy;

    }

    public boolean payBill(Bill bill)
    {
        return paymentStrategy.pay(bill.getAmount());

    }
}
