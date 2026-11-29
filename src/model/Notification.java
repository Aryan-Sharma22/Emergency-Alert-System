package model;

public class Notification {

    private int notificationId;
    private String contactName;
    private String phoneNumber;
    private int alertId;
    private String message;
    private String deliveryStatus;

    public Notification(int notificationId, String contactName,
                        String phoneNumber, int alertId,
                        String message) {

        this.notificationId = notificationId;
        this.contactName = contactName;
        this.phoneNumber = phoneNumber;
        this.alertId = alertId;
        this.message = message;
        this.deliveryStatus = "PENDING";
    }

    public void setDeliveryStatus(String deliveryStatus) {
        this.deliveryStatus = deliveryStatus;
    }

    public void displayNotification() {

        System.out.println("Notification ID: " + notificationId);
        System.out.println("Contact: " + contactName);
        System.out.println("Phone: " + phoneNumber);
        System.out.println("Alert ID: " + alertId);
        System.out.println("Message: " + message);
        System.out.println("Delivery Status: " + deliveryStatus);
    }
}