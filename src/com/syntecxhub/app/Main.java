package com.syntecxhub.app;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		Restaurant restaurant = new Restaurant();

		Bill bill = new Bill();

		  // Initial menu items
        restaurant.addMenuItem(1, "Burger", 120);
        restaurant.addMenuItem(2, "Pizza", 250);
        restaurant.addMenuItem(3, "Pasta", 180);
        restaurant.addMenuItem(4, "Coffee", 80);

        int choice = -1;

        while (choice != 0) {
            try {
                System.out.println("\n1. Show Menu");
                System.out.println("2. Add Item to Bill");
                System.out.println("3. Remove Item from Bill");
                System.out.println("4. Print Receipt");
                System.out.println("0. Exit");
                System.out.print("Enter choice: ");

                choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        restaurant.displayMenu();
                        break;

                    case 2:
                        restaurant.displayMenu();
                        System.out.print("Enter item ID: ");
                        int id = sc.nextInt();

                        System.out.print("Enter quantity: ");
                        int qty = sc.nextInt();

                        bill.addItem(restaurant.getMenuItem(id), qty);
                        System.out.println("Item added successfully!");
                        break;

                    case 3:
                        System.out.print("Enter item ID to remove: ");
                        int removeId = sc.nextInt();
                        bill.removeItem(removeId);
                        System.out.println("Item removed.");
                        break;

                    case 4:
                        bill.printReceipt();
                        break;

                    case 0:
                    	System.out.println("----------------------------------");
                        System.out.println("Thank you! Visit again.");
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }

            } catch (InputMismatchException e) {
                System.out.println("Error: Please enter valid numeric input.");
                sc.nextLine(); // clear buffer

            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());

            } catch (Exception e) {
                System.out.println("Unexpected error occurred.");
            }
        }

        sc.close();
	}
}