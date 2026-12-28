
/*
Name: Doku Terhoe Angelina
Student ID: 22446741
Question 4: Abstraction
*/

import java.util.ArrayList;
import java.util.List;

public class NotificationService {

    private List<Notification> notifications;

    // Constructor
    public NotificationService() {
        notifications = new ArrayList<>();
    }

    // Add notification
    public void add(Notification notification) {
        notifications.add(notification);
    }

    // Send all notifications
    public double sendAll() {

        double totalCost = 0;

        System.out.println("SENDING NOTIFICATIONS");
        System.out.println("======================");

        for (Notification notification : notifications) {

            System.out.println(notification.send());

            if (notification.isValidRecipient()) {
                totalCost += notification.getCost();
            }
        }

        return totalCost;
    }

    // Schedule valid notifications
    public void scheduleAll(String dateTime) {

        System.out.println("\nSCHEDULING NOTIFICATIONS");
        System.out.println("========================");

        for (Notification notification : notifications) {

            if (notification.isValidRecipient()
                    && notification instanceof Schedulable schedulable) {

                System.out.println(
                    schedulable.schedule(dateTime)
                );
            }
        }
    }
}