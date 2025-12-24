package com.gprec.phonebook.main;

import com.gprec.phonebook.model.Contact;
import com.gprec.phonebook.service.PhoneBookService;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        PhoneBookService service = new PhoneBookService();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1.Add 2.Update 3.Delete 4.Search 5.View 6.Exit");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Phone: ");
                    String phone = sc.nextLine();
                    service.addContact(new Contact(name, phone));
                    break;

                case 2:
                    System.out.print("Name: ");
                    name = sc.nextLine();
                    System.out.print("New Phone: ");
                    phone = sc.nextLine();
                    service.updateContact(name, phone);
                    break;

                case 3:
                    System.out.print("Name: ");
                    service.deleteContact(sc.nextLine());
                    break;

                case 4:
                    System.out.print("Name: ");
                    service.searchContact(sc.nextLine());
                    break;

                case 5:
                    service.viewAll();
                    break;

                case 6:
                    System.exit(0);
            }
        }
    }
}
