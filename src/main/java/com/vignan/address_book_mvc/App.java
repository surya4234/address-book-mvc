package com.vignan.address_book_mvc;
import controller.AddressBookController;
import model.Contact;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        AddressBookController controller = new AddressBookController();
        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n===== Address Book Menu =====");
            System.out.println("1. Add Contact");
            System.out.println("2. Delete Contact");
            System.out.println("3. Edit Contact");
            System.out.println("4. Search Contact");
            System.out.println("5. Sort Contacts");
            System.out.println("6. Show All Contacts");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Phone Number: ");
                    String phone = sc.nextLine();
                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();
                    System.out.print("Enter Address: ");
                    String address = sc.nextLine();
                    controller.addContact(new Contact(name, phone, email, address));
                    break;

                case "2":
                    System.out.print("Enter Name of Contact to Delete: ");
                    name = sc.nextLine();
                    controller.deleteContact(name);
                    break;

                case "3":
                    System.out.print("Enter Name of Contact to Edit: ");
                    name = sc.nextLine();
                    System.out.print("Enter New Phone Number: ");
                    phone = sc.nextLine();
                    System.out.print("Enter New Email: ");
                    email = sc.nextLine();
                    System.out.print("Enter New Address: ");
                    address = sc.nextLine();
                    controller.editContact(name, phone, email, address);
                    break;

                case "4":
                    System.out.print("Enter Name/Phone/Email to Search: ");
                    String keyword = sc.nextLine();
                    controller.searchContact(keyword);
                    break;

                case "5":
                    System.out.print("Sort by (name/phone/email): ");
                    String criteria = sc.nextLine();
                    controller.sortContactsBy(criteria);
                    break;

                case "6":
                    controller.sortContactsBy("name"); // Default alphabetical order
                    break;

                case "0":
                    System.out.println("📌 Exiting Address Book. Goodbye!");
                    running = false;
                    break;

                default:
                    System.out.println("⚠️ Invalid choice. Try again.");
            }
        }
        sc.close();
    }
}
