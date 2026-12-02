package _1_Creaitonal._2_Factory;

interface NotificationService {
    String sendMessage(String message);
}

class EmailNotificationService implements NotificationService {
    @Override
    public String sendMessage(String message) {
        return "Email: %s".formatted(message);
    }
}

class SMSNotificationService implements NotificationService {
    @Override
    public String sendMessage(String message) {
        return "SMS: %s".formatted(message);
    }
}

class PushNotificationService implements NotificationService {
    @Override
    public String sendMessage(String message) {
        return "Push Notification: %s".formatted(message);
    }
}

abstract class NotificationSender {
    abstract NotificationService createNotification();

    void sendNotification(String message) {
        String s = createNotification().sendMessage(message);
        IO.println(s);
    }
}

class EmailNotificationSender extends NotificationSender {
    @Override
    NotificationService createNotification() {
        return new EmailNotificationService();
    }
}

class SMSNotificationSender extends NotificationSender {
    @Override
    NotificationService createNotification() {
        return new SMSNotificationService();
    }
}

class PushNotificationSender extends NotificationSender {
    @Override
    NotificationService createNotification() {
        return new PushNotificationService();
    }
}

public class Main {
    static void main() {
        NotificationSender notificationSender = new SMSNotificationSender();
        notificationSender.sendNotification("Hello, World!");
    }
}
