
import java.util.Scanner;
import model.Alert;
import model.Contact;
import service.AlertService;
import service.ContactService;
import service.NotificationService;
import util.FileHandler;

public class Main {

    private static Scanner sc = new Scanner(System.in);

    private static ContactService contactService =
            new ContactService();

    private static AlertService alertService =
            new AlertService();

    private static NotificationService notificationService =
            new NotificationService();

    private static FileHandler fileHandler =
            new FileHandler();

    private static int contactCounter = 101;
    private static int alertCounter = 201;

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== EMERGENCY SOS SYSTEM =====");
            System.out.println("1. Register Emergency Contact");
            System.out.println("2. View All Contacts");
            System.out.println("3. Create SOS Alert");
            System.out.println("4. Process Next Alert");
            System.out.println("5. View Pending Alerts");
            System.out.println("6. View Processed Alert History");
            System.out.println("7. View Notification History");
            System.out.println("8. View Saved Alert History");
            System.out.println("0. Exit");

            System.out.print("\nEnter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
                choice = -1;
            }

            switch (choice) {

                case 1:
                    registerContact();
                    break;

                case 2:
                    contactService.displayAllContacts();
                    break;

                case 3:
                    createAlert();
                    break;

                case 4:
                    processNextAlert();
                    break;

                case 5:
                    alertService.displayPendingAlerts();
                    break;

                case 6:
                    alertService.displayAlertHistory();
                    break;

                case 7:
                    notificationService.displayAllNotifications();
                    break;

                case 8:
                    fileHandler.displaySavedAlerts();
                    break;

                case 0:
                    System.out.println("Exiting Emergency SOS System...");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 0);

        sc.close();
    }

    private static void registerContact() {

        System.out.print("Enter contact name: ");
        String name = sc.nextLine();

        System.out.print("Enter phone number: ");
        String phone = sc.nextLine();

        System.out.print("Enter relationship: ");
        String relationship = sc.nextLine();

        Contact contact = new Contact(
                contactCounter++,
                name,
                phone,
                relationship
        );

        contactService.addContact(contact);
    }

    private static void createAlert() {

        System.out.print("Enter emergency description: ");
        String description = sc.nextLine();

        System.out.println("\nChoose severity:");
        System.out.println("1. LOW");
        System.out.println("2. MEDIUM");
        System.out.println("3. HIGH");
        System.out.println("4. CRITICAL");

        System.out.print("Enter severity choice: ");

        int severityChoice;

        try {
            severityChoice = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid severity choice.");
            return;
        }

        Alert.Severity severity;

        switch (severityChoice) {

            case 1:
                severity = Alert.Severity.LOW;
                break;

            case 2:
                severity = Alert.Severity.MEDIUM;
                break;

            case 3:
                severity = Alert.Severity.HIGH;
                break;

            case 4:
                severity = Alert.Severity.CRITICAL;
                break;

            default:
                System.out.println("Invalid severity choice.");
                return;
        }

        Alert alert = new Alert(
                alertCounter++,
                description,
                severity
        );

        alertService.addAlert(alert);

        notificationService.sendNotifications(
                alert,
                contactService.getAllContacts()
        );
    }

    private static void processNextAlert() {

        Alert processedAlert = alertService.processNextAlert();

        if (processedAlert != null) {
            fileHandler.saveAlert(processedAlert);
        }
    }
}
