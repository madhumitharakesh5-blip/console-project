/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.madhu.contactmanagement;

import java.util.ArrayList;
import java.util.Scanner;

class Contact {
    String name;
    String phone;

    Contact(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }
}

public class ContactManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Contact> contacts = new ArrayList<>();

        while (true) {
            System.out.println("\n1.Add Contact");
            System.out.println("2.View Contacts");
            System.out.println("3.Search Contact");
            System.out.println("4.Delete Contact");
            System.out.println("5.Exit");
            System.out.print("Choose: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    sc.nextLine();
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter phone: ");
                    String phone = sc.nextLine();

                    contacts.add(new Contact(name, phone));
                    System.out.println("Contact Added!");
                    break;

                case 2:
                    for (Contact c : contacts) {
                        System.out.println(c.name + " - " + c.phone);
                    }
                    break;

                case 3:
                    sc.nextLine();
                    System.out.print("Search name: ");
                    String search = sc.nextLine();

                    for (Contact c : contacts) {
                        if (c.name.equalsIgnoreCase(search)) {
                            System.out.println(c.name + " - " + c.phone);
                        }
                    }
                    break;

                case 4:
                    sc.nextLine();
                    System.out.print("Delete name: ");
                    String delete = sc.nextLine();

                    contacts.removeIf(c -> c.name.equalsIgnoreCase(delete));
                    System.out.println("Deleted successfully!");
                    break;

                case 5:
                    System.exit(0);

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}