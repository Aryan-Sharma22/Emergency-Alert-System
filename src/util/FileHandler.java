package util;

import model.Alert;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.BufferedWriter;

public class FileHandler {

    private final String filePath = "data/alert_history.txt";

    public void saveAlert(Alert alert) {

        File file = new File(filePath);

        try {
            file.getParentFile().mkdirs();

            BufferedWriter writer =
                    new BufferedWriter(new FileWriter(file, true));

            writer.write(
                    "Alert ID: " + alert.getAlertId()
                    + " | Description: " + alert.getDescription()
                    + " | Severity: " + alert.getSeverity()
                    + " | Status: " + alert.getStatus()
            );

            writer.newLine();
            writer.close();

            System.out.println("Alert saved to file successfully!");

        } catch (IOException e) {

            System.out.println("Error saving alert: " + e.getMessage());
        }
    }

    public void displaySavedAlerts() {

        File file = new File(filePath);

        if (!file.exists()) {
            System.out.println("No saved alert history found.");
            return;
        }

        try {
            java.util.Scanner scanner =
                    new java.util.Scanner(file);

            System.out.println("\n===== SAVED ALERT HISTORY =====");

            while (scanner.hasNextLine()) {
                System.out.println(scanner.nextLine());
            }

            scanner.close();

        } catch (IOException e) {

            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}