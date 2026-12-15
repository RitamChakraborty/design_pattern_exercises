package _2_Structural._1_Adaptor;

interface PaymentProcessor {
    void pay(double amount);
}

class LegacyGateway {
    public void makePayment(int amountInPaise) {
        System.out.println("Paid " + amountInPaise + " paise via LegacyGateway");
    }
}

class LegacyGatewayAdapter extends LegacyGateway implements PaymentProcessor {
    @Override
    public void pay(double amount) {
        super.makePayment((int) Math.round(amount * 100));
    }
}

class CreditCardPaymentApp {
    private final PaymentProcessor paymentProcessor;
    private final double bill;

    CreditCardPaymentApp(PaymentProcessor paymentProcessor) {
        this.paymentProcessor = paymentProcessor;
        this.bill = 1512.12;
    }

    public void payCreditCardBill() {
        paymentProcessor.pay(bill);
    }
}

public class Main {
    static void main() {
        LegacyGatewayAdapter legacyGatewayAdapter = new LegacyGatewayAdapter();
        CreditCardPaymentApp creditCardPaymentApp = new CreditCardPaymentApp(legacyGatewayAdapter);
        creditCardPaymentApp.payCreditCardBill();
    }
}