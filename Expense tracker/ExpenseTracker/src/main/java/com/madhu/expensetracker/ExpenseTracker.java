/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.madhu.expensetracker;
import java.util.ArrayList;
import java.util.Scanner;

class Expense {
    String category;
    double amount;

    Expense(String category, double amount) {
        this.category = category;
        this.amount = amount;
    }
}

public class ExpenseTracker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Expense> expenses = new ArrayList<>();

        while (true) {
            System.out.println("\n1.Add Expense");
            System.out.println("2.View Expenses");
            System.out.println("3.Total Expense");
            System.out.println("4.Exit");
            System.out.print("Choose: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Please enter valid number!");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter category: ");
                    String category = sc.nextLine();

                    System.out.print("Enter amount: ");
                    double amount;
                    try {
                        amount = Double.parseDouble(sc.nextLine());
                    } catch (Exception e) {
                        System.out.println("Invalid amount!");
                        break;
                    }

                    expenses.add(new Expense(category, amount));
                    System.out.println("Expense Added!");
                    break;

                case 2:
                    if (expenses.isEmpty()) {
                        System.out.println("No expenses found");
                    } else {
                        for (Expense e : expenses) {
                            System.out.println(e.category + " - ₹" + e.amount);
                        }
                    }
                    break;

                case 3:
                    double total = 0;
                    for (Expense e : expenses) {
                        total += e.amount;
                    }
                    System.out.println("Total Expense: ₹" + total);
                    break;

                case 4:
                    System.out.println("Exiting...");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}