
package model;

public class Contact {

    // Properties
    private int contactId;
    private String name;
    private String phoneNumber;
    private String relationship;

    // Constructor
    public Contact(int contactId, String name,String phoneNumber, String relationship) {

        this.contactId = contactId;
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.relationship = relationship;
    }

    // Getter methods
    public int getContactId() {
        return contactId;
    }

    public String getName() {
        return name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getRelationship() {
        return relationship;
    }

    // Display contact details
    public void displayContact() {

        System.out.println("Contact ID: " + contactId);
        System.out.println("Name: " + name);
        System.out.println("Phone: " + phoneNumber);
        System.out.println("Relationship: " + relationship);
    }
}
