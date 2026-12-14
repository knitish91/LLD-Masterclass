// ================= BEFORE DIP =================

class BadEmailNotification {

    void send(String message) {
        System.out.println("Email: " + message);
    }
}

class BadOrderService {

    private final BadEmailNotification notification
            = new BadEmailNotification();

    void placeOrder() {
        notification.send("Order placed");
    }
}


// ================= AFTER DIP =================

// Abstraction
interface NotificationService {

    void send(String message);
}

// Email implementation
class EmailNotification implements NotificationService {

    public void send(String message) {
        System.out.println("Email: " + message);
    }
}

// SMS implementation
class SmsNotification implements NotificationService {

    public void send(String message) {
        System.out.println("SMS: " + message);
    }
}

// High-level module
class OrderService {

    private final NotificationService notification;

    // Constructor Injection
    OrderService(NotificationService notification) {
        this.notification = notification;
    }

    void placeOrder() {
        notification.send("Order placed");
    }
}


public class DependencyInversionPrinciple {

    public static void main(String[] args) {

        System.out.println("========== BEFORE DIP ==========");

        BadOrderService badOrderService = new BadOrderService();

        badOrderService.placeOrder();


        System.out.println("\n========== AFTER DIP ==========");

        // Email Notification
        NotificationService emailNotification =
                new EmailNotification();

        OrderService emailOrderService =
                new OrderService(emailNotification);

        emailOrderService.placeOrder();


        // SMS Notification
        NotificationService smsNotification =
                new SmsNotification();

        OrderService smsOrderService =
                new OrderService(smsNotification);

        smsOrderService.placeOrder();
    }
}

