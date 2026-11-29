
package service;

import model.Alert;
import java.util.PriorityQueue;
import java.util.ArrayList;
import java.util.Comparator;

public class AlertService {

    // Store pending alerts according to priority
    private PriorityQueue<Alert> pendingAlerts =
        new PriorityQueue<>(new Comparator<Alert>() {

            @Override
            public int compare(Alert a1, Alert a2) {

                return getPriority(a1.getSeverity())
                     - getPriority(a2.getSeverity());
            }
        });

    // Store processed alert history
    private ArrayList<Alert> alertHistory = new ArrayList<>();

    // Assign priority values
    private int getPriority(Alert.Severity severity) {

        switch (severity) {

            case CRITICAL:
                return 1;

            case HIGH:
                return 2;

            case MEDIUM:
                return 3;

            case LOW:
                return 4;

            default:
                return 5;
        }
    }

    // Add a new alert
    public void addAlert(Alert alert) {

        pendingAlerts.add(alert);

        System.out.println("SOS Alert added successfully!");
    }

    // Process the highest priority alert
    public Alert processNextAlert() {

        if (pendingAlerts.isEmpty()) {
            System.out.println("No pending alerts.");
            return null;
        }

        Alert alert = pendingAlerts.poll();

        alert.setStatus("PROCESSED");

        alertHistory.add(alert);

        System.out.println("\nProcessing Emergency Alert...");
        alert.displayAlert();

        return alert;
    }

    // Display pending alerts
    public void displayPendingAlerts() {

        if (pendingAlerts.isEmpty()) {
            System.out.println("No pending alerts.");
            return;
        }

        PriorityQueue<Alert> temp =
            new PriorityQueue<>(pendingAlerts);

        System.out.println("\n===== PENDING ALERTS =====");

        while (!temp.isEmpty()) {
            temp.poll().displayAlert();
            System.out.println("--------------------");
        }
    }

    // Display processed alert history
    public void displayAlertHistory() {

        if (alertHistory.isEmpty()) {
            System.out.println("No alert history available.");
            return;
        }

        System.out.println("\n===== ALERT HISTORY =====");

        for (Alert alert : alertHistory) {
            alert.displayAlert();
            System.out.println("--------------------");
        }
    }
}
