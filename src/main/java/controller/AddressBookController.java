package controller;

import model.Contact;
import view.AddressBookView;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class AddressBookController {
    private final List<Contact> contacts = new ArrayList<>();
    private final AddressBookView view = new AddressBookView();

    public void addContact(Contact contact) {
        contacts.add(contact);
        view.showMessage("✅ Contact added: " + contact.getName());
    }

    public void deleteContact(String name) {
        boolean removed = contacts.removeIf(c -> c.getName().equalsIgnoreCase(name));
        view.showMessage(removed ? "🗑️ Deleted contact: " + name : "⚠️ Contact not found: " + name);
    }

    public void editContact(String name, String newPhone, String newEmail, String newAddress) {
        for (Contact c : contacts) {
            if (c.getName().equalsIgnoreCase(name)) {
                c.setPhoneNumber(newPhone);
                c.setEmail(newEmail);
                c.setAddress(newAddress);
                view.showMessage("✏️ Contact updated: " + name);
                return;
            }
        }
        view.showMessage("⚠️ Contact not found: " + name);
    }

    public void searchContact(String keyword) {
        List<Contact> results = contacts.stream()
                .filter(c -> c.getName().equalsIgnoreCase(keyword) ||
                             c.getPhoneNumber().equalsIgnoreCase(keyword) ||
                             c.getEmail().equalsIgnoreCase(keyword))
                .collect(Collectors.toList());
        view.showContacts(results);
    }

    public void sortContactsBy(String criteria) {
        switch (criteria.toLowerCase()) {
            case "name" : contacts.sort(Comparator.comparing(Contact::getName, String.CASE_INSENSITIVE_ORDER));
            case "phone" : contacts.sort(Comparator.comparing(Contact::getPhoneNumber));
            case "email" : contacts.sort(Comparator.comparing(Contact::getEmail, String.CASE_INSENSITIVE_ORDER));
            default : view.showMessage("⚠️ Invalid sort criteria: " + criteria);
        }
        view.showContacts(contacts);
    }
}
