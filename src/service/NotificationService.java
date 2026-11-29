package service;

import model.Alert;
import model.Contact;
import model.Notification;

import java.util.ArrayList;

public class NotificationService {

    private ArrayList<Notification> notifications =
            new ArrayList<>();

    private int notificationCounter = 1;

    public void sendNotifications(Alert alert,
                                   ArrayList<Contact> contacts) {

        if (contacts.isEmpty()) {
            System.out.println("No emergency contacts available.");
            return;
        }

        for (Contact contact : contacts) {

            String message =
                    "EMERGENCY! " + alert.getDescription()
                    + " | Severity: " + alert.getSeverity();

            Notification notification = new Notification(
                    notificationCounter++,
                    contact.getName(),
                    contact.getPhoneNumber(),
                    alert.getAlertId(),
                    message
            );

            notification.setDeliveryStatus("SENT");

            notifications.add(notification);

            System.out.println("\nNotification sent successfully!");
            notification.displayNotification();
        }
    }

    public void displayAllNotifications() {

        if (notifications.isEmpty()) {
            System.out.println("No notifications available.");
            return;
        }

        System.out.println("\n===== NOTIFICATION HISTORY =====");

        for (Notification notification : notifications) {
            notification.displayNotification();
            System.out.println("--------------------");
        }
    }
}