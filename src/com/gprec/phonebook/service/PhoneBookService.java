package com.gprec.phonebook.service;

import com.gprec.phonebook.model.Contact;
import java.util.HashMap;

public class PhoneBookService {

    private HashMap<String, Contact> contacts = new HashMap<>();

    public void addContact(Contact c) {
        contacts.put(c.getName(), c);
        System.out.println("Contact added.");
    }

    public void updateContact(String name, String phone) {
        if (contacts.containsKey(name)) {
            contacts.get(name).setPhone(phone);
            System.out.println("Contact updated.");
        } else {
            System.out.println("Contact not found.");
        }
    }

    public void deleteContact(String name) {
        if (contacts.remove(name) != null) {
            System.out.println("Contact deleted.");
        } else {
            System.out.println("Contact not found.");
        }
    }

    public void searchContact(String name) {
        Contact c = contacts.get(name);
        if (c != null) {
            System.out.println(c);
        } else {
            System.out.println("Contact not found.");
        }
    }

    public void viewAll() {
        if (contacts.isEmpty()) {
            System.out.println("No contacts available.");
            return;
        }
        for (Contact c : contacts.values()) {
            System.out.println(c);
        }
    }
}
