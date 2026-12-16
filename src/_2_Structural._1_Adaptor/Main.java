package _2_Structural._1_Adaptor;

interface PaymentProcessor {
    void pay(double amount);
}

class LegacyGateway {
    public void makePayment(int amountInPaise) {
        System.out.println("Paid " + amountInPaise + " paise via LegacyGateway");
    }
}

class LegacyGatewayAdapter implements PaymentProcessor {
    private final LegacyGateway legacyGateway;

    LegacyGatewayAdapter(LegacyGateway legacyGateway) {
        this.legacyGateway = legacyGateway;
    }

    @Override
    public void pay(double amount) {
        legacyGateway.makePayment((int) Math.round(amount * 100));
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
        LegacyGateway legacyGateway = new LegacyGateway();
        LegacyGatewayAdapter legacyGatewayAdapter = new LegacyGatewayAdapter(legacyGateway);
        CreditCardPaymentApp creditCardPaymentApp = new CreditCardPaymentApp(legacyGatewayAdapter);
        creditCardPaymentApp.payCreditCardBill();
    }
}