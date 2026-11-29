package model;
public class Alert {
    // Severity levels
    public enum Severity {
        LOW, MEDIUM, HIGH, CRITICAL
    }
    // Properties
    private int alertId;
    private String description;
    private Severity severity;
    private String status;
    // Constructor
    public Alert(int alertId, String description,
                 Severity severity) {

        this.alertId = alertId;
        this.description = description;
        this.severity = severity;
        this.status = "PENDING";
    }
    // Getter methods
    public int getAlertId() {
        return alertId;
    }
    public String getDescription() {
        return description;
    }
    public Severity getSeverity() {
        return severity;
    }
    public String getStatus() {
        return status;
    }
    // Update alert status
    public void setStatus(String status) {
        this.status = status;
    }
    // Display alert details
    public void displayAlert() {

        System.out.println("Alert ID: " + alertId);
        System.out.println("Description: " + description);
        System.out.println("Severity: " + severity);
        System.out.println("Status: " + status);
    }
}