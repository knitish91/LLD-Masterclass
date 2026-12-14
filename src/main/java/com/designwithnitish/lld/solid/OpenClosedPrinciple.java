// ================= BEFORE OCP =================

class BadPaymentService {

    void pay(String type) {

        if (type.equals("UPI")) {
            System.out.println("UPI Payment");
        } else if (type.equals("CARD")) {
            System.out.println("Card Payment");
        }
    }
}


// ================= AFTER OCP =================

// Payment abstraction
interface PaymentMethod {
    void pay();
}

// UPI Payment
class UpiPayment implements PaymentMethod {

    public void pay() {
        System.out.println("UPI Payment");
    }
}

// Card Payment
class CardPayment implements PaymentMethod {

    public void pay() {
        System.out.println("Card Payment");
    }
}

// New functionality: Wallet Payment
class WalletPayment implements PaymentMethod {

    public void pay() {
        System.out.println("Wallet Payment");
    }
}

// Payment Service
class PaymentService {

    void pay(PaymentMethod method) {
        method.pay();
    }
}


public class OpenClosedPrinciple {

    public static void main(String[] args) {

        System.out.println("========== BEFORE OCP ==========");

        BadPaymentService badService = new BadPaymentService();

        badService.pay("UPI");
        badService.pay("CARD");


        System.out.println("\n========== AFTER OCP ==========");

        PaymentService paymentService = new PaymentService();

        // UPI Payment
        PaymentMethod upi = new UpiPayment();
        paymentService.pay(upi);

        // Card Payment
        PaymentMethod card = new CardPayment();
        paymentService.pay(card);

        // Wallet Payment (New functionality)
        PaymentMethod wallet = new WalletPayment();
        paymentService.pay(wallet);
    }
}
