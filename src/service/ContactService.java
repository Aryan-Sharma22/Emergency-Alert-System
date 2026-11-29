
package service;

import model.Contact;
import java.util.ArrayList;

public class ContactService {

    private ArrayList<Contact> contacts = new ArrayList<>();

    // Register a new emergency contact
    public void addContact(Contact contact) {

        contacts.add(contact);

        System.out.println("Contact registered successfully!");
    }

    // Display all registered contacts
    public void displayAllContacts() {

        if (contacts.isEmpty()) {
            System.out.println("No contacts registered.");
            return;
        }

        for (Contact contact : contacts) {

            System.out.println("--------------------");
            contact.displayContact();
        }
    }

    // Find contact using contact ID
    public Contact findContact(int contactId) {

        for (Contact contact : contacts) {

            if (contact.getContactId() == contactId) {
                return contact;
            }
        }

        return null;
    }

    // Return all registered contacts
    public ArrayList<Contact> getAllContacts() {

        return contacts;
    }
}
