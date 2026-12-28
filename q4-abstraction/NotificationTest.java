/*
Name: Doku Terhoe Angelina
Student ID: 22446741
Question 4: Abstraction
*/

public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        // Create valid SMS notification
        Notification sms = new SmsNotification(
                "0241234567",
                "Your registration has been confirmed. Thank you for using our service."
        );

        // Create valid email notification
        Notification email = new EmailNotification(
                "student@gmail.com",
                "Your examination timetable is now available."
        );

        // Create valid push notification
        Notification push = new PushNotification(
                "tok_123456789",
                "You have received a new notification."
        );

        // Create invalid SMS notification
        Notification invalidSms = new SmsNotification(
                "12345",
                "This notification has an invalid phone number."
        );

        // Create SMS longer than 160 characters
        Notification longSms = new SmsNotification(
                "0551234567",
                "This is a very long SMS message designed to demonstrate how the notification system calculates charges for messages that contain more than one hundred and sixty characters."
        );

        // Add notifications to the service
        service.add(sms);
        service.add(email);
        service.add(push);
        service.add(invalidSms);
        service.add(longSms);

        // Send all notifications
        double totalCost = service.sendAll();

        // Display total cost
        System.out.printf(
                "\nTotal notification cost: GHS %.2f%n",
                totalCost
        );

        // Schedule valid notifications
        service.scheduleAll("2026-12-30 10:00 AM");
    }
}
