/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.assignment1;

/**
 *
 * @author Humbulani
 */

/*
Name: Masithulela Humbulani
Student Number: 24011603
Module: COM1321 - Object Oriented Programming
Assignment: Assignment 1
Project:IT Products Management System
Date: 12 August 2026
*/

import java.util.Scanner;

public class Assignment1 {
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Products products = new Products();
        
        System.out.println("========================================");
        System.out.println("   BRIGHT FUTURE TECHNOLOGIES APPLICATION");
        System.out.println("========================================");
        System.out.println("Enter (1) to launch menu or any other key to exit");
        System.out.print(">> ");
        String start = input.nextLine();
        
        if (!start.equals("1")) {
            System.out.println("Exiting application...");
            input.close();
            return;
        }
        
        boolean running = true;
        
        while (running) {
            displayMenu();
            System.out.print(">> ");
            String choice = input.nextLine();
            
            switch(choice) {
                case "1":
                    products.SaveProduct(input);
                    break;
                case "2":
                    products.SearchProduct(input);
                    break;
                case "3":
                    products.UpdateProduct(input);
                    break;
                case "4":
                    products.DeleteProduct(input);
                    break;
                case "5":
                    products.PrintReport();
                    break;
                case "6":
                    running = false;
                    System.out.println("\nExiting application...");
                    System.out.println("Thank you for using the system!");
                    break;
                default:
                    System.out.println("\n❌ Invalid option! Please select 1-6");
            }
            
            if (running) {
                System.out.println("\nEnter (1) to launch menu or any other key to exit");
                System.out.print(">> ");
                String returnToMenu = input.nextLine();
                if (!returnToMenu.equals("1")) {
                    running = false;
                    System.out.println("\nExiting application...");
                    System.out.println("Thank you for using the system!");
                }
            }
        }
        
        input.close();
    }
    
    private static void displayMenu() {
        System.out.println("\n========================================");
        System.out.println("           MAIN MENU");
        System.out.println("========================================");
        System.out.println("Please select one of the following menu items:");
        System.out.println("(1) Capture a new product.");
        System.out.println("(2) Search for a product.");
        System.out.println("(3) Update a product.");
        System.out.println("(4) Delete a product.");
        System.out.println("(5) Print report.");
        System.out.println("(6) Exit Application.");
        System.out.println("========================================");
    }
}