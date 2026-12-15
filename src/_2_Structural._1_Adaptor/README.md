# Structural: Adapter

Structural patterns focus on how classes and objects compose into larger structures while staying flexible. The Adapter
pattern translates one interface into another interface that a client expects, without changing the adaptee class.

## Problem

Your app expects PaymentProcessor with pay(double amount), while LegacyGateway exposes makePayment(int amountInPaise)
and cannot be modified:

```java
interface PaymentProcessor {
    void pay(double amount);
}

class LegacyGateway {
    public void makePayment(int amountInPaise) {
        System.out.println("Paid " + amountInPaise + " paise via LegacyGateway");
    }
}
```