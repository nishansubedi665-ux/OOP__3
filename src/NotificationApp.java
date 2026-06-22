interface Notification {
    void send(String msg);
}

class EmailNotification implements Notification {
    public void send(String msg) {
        System.out.println("Email: " + msg);
    }
}

class SMSNotification implements Notification {
    public void send(String msg) {
        System.out.println("SMS: " + msg);
    }
}

public class NotificationApp {
    public static void main(String[] args) {
        Notification n1 = new EmailNotification();
        Notification n2 = new SMSNotification();

        n1.send("Hello via Email");
        n2.send("Hello via SMS");
    }
}