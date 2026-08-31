/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.assignment1;

/**
 *
 * @author Humbulani
 */ 

/*
Name: Masithulela Humbulani
Student Number: 24011603
Module: COM1321 
Assignment: Assignment 1
Project:IT Products Management System
Date: 18 August 2026
*/

import java.util.ArrayList;
import java.util.Scanner;


public class Products {

    private ArrayList<String> productCodes = new ArrayList<>();
    private ArrayList<String> productNames = new ArrayList<>();
    private ArrayList<String> productCategories = new ArrayList<>();
    private ArrayList<String> productWarranties = new ArrayList<>();
    private ArrayList<Double> productPrices = new ArrayList<>();
    private ArrayList<Integer> productStock = new ArrayList<>();
    private ArrayList<String> productSuppliers = new ArrayList<>();
    
    private String getCategoryName(int choice) {
        switch(choice) {
            case 1: return "Desktop Computer";
            case 2: return "Laptop";
            case 3: return "Tablet";
            case 4: return "Printer";
            case 5: return "Gaming Console";
            default: return "Unknown";
        }
    }
    
    public void SaveProduct(Scanner input) {
        System.out.println("\n========================================");
        System.out.println("        CAPTURE A NEW PRODUCT");
        System.out.println("========================================");
        
        
        System.out.print("Enter the product code: ");
        String code = input.nextLine();
        productCodes.add(code);
        
       
        System.out.print("Enter the product name: ");
        String name = input.nextLine();
        productNames.add(name);
        
        int categoryChoice = 0;
        boolean validCategory = false;
        
        while (!validCategory) {
            System.out.println("\nSelect the product category:");
            System.out.println("Desktop Computer - 1");
            System.out.println("Laptop - 2");
            System.out.println("Tablet - 3");
            System.out.println("Printer - 4");
            System.out.println("Gaming Console - 5");
            System.out.print("Product Category >> ");
            
            try {
                categoryChoice = Integer.parseInt(input.nextLine());
                if (categoryChoice >= 1 && categoryChoice <= 5) {
                    validCategory = true;
                } else {
                    System.out.println("ERROR: Invalid category! Please select 1-5");
                }
            } catch (NumberFormatException e) {
                System.out.println("ERROR: Invalid input! Please enter a number 1-5");
            }
        }
        
        String category = getCategoryName(categoryChoice);
        productCategories.add(category);
        
        
        System.out.println("\nIndicate the product warranty.");
        System.out.print("Enter (1) for 6 months or any other key for 2 years: ");
        String warrantyChoice = input.nextLine();
        String warranty = warrantyChoice.equals("1") ? "6 months" : "2 years";
        productWarranties.add(warranty);
        
        
        double price = 0;
        boolean validPrice = false;
        while (!validPrice) {
            try {
                System.out.print("Enter the price for " + name + " >> R ");
                price = Double.parseDouble(input.nextLine());
                if (price >= 0) {
                    validPrice = true;
                } else {
                    System.out.println("ERROR: Price cannot be negative!");
                }
            } catch (NumberFormatException e) {
                System.out.println("ERROR: Please enter a valid number!");
            }
        }
        productPrices.add(price);
        
     
        int stock = 0;
        boolean validStock = false;
        while (!validStock) {
            try {
                System.out.print("Enter the stock level for " + name + " >> ");
                stock = Integer.parseInt(input.nextLine());
                if (stock >= 0) {
                    validStock = true;
                } else {
                    System.out.println("ERROR: Stock cannot be negative!");
                }
            } catch (NumberFormatException e) {
                System.out.println("ERROR: Please enter a valid number!");
            }
        }
        productStock.add(stock);
        
        
        System.out.print("Enter the supplier for " + name + " >> ");
        String supplier = input.nextLine();
        productSuppliers.add(supplier);
        
        System.out.println("\n✅ Product details has been saved successfully!!!");
        System.out.println("========================================");
    }
    
   
    public void SearchProduct(Scanner input) {
        System.out.println("\n========================================");
        System.out.println("        SEARCH FOR A PRODUCT");
        System.out.println("========================================");
        
        System.out.print("Please enter the product code to search: ");
        String searchCode = input.nextLine();
        
        int index = productCodes.indexOf(searchCode);
        
        if (index != -1) {
            System.out.println("\n========================================");
            System.out.println("        PRODUCT SEARCH RESULTS");
            System.out.println("========================================");
            System.out.println("PRODUCT CODE: " + productCodes.get(index));
            System.out.println("PRODUCT NAME: " + productNames.get(index));
            System.out.println("PRODUCT CATEGORY: " + productCategories.get(index));
            System.out.println("PRODUCT WARRANTY: " + productWarranties.get(index));
            System.out.println("PRODUCT PRICE: R " + productPrices.get(index));
            System.out.println("PRODUCT STOCK LEVELS: " + productStock.get(index));
            System.out.println("PRODUCT SUPPLIER: " + productSuppliers.get(index));
            System.out.println("========================================");
        } else {
            System.out.println("\n❌ The product cannot be located. Invalid Product");
        }
    }
    
   
    public void UpdateProduct(Scanner input) {
        System.out.println("\n========================================");
        System.out.println("        UPDATE A PRODUCT");
        System.out.println("========================================");
        
        System.out.print("Please enter the product code to update: ");
        String updateCode = input.nextLine();
        
        int index = productCodes.indexOf(updateCode);
        
        if (index != -1) {
            System.out.println("\nUpdating product: " + productNames.get(index));
            System.out.println("----------------------------------------");
            
            
            System.out.print("Update the warranty? (y) Yes, (n) No ");
            String updateWarranty = input.nextLine();
            if (updateWarranty.equalsIgnoreCase("y")) {
                System.out.print("Enter (1) for 6 months or any other key for 2 years: ");
                String warrantyChoice = input.nextLine();
                String warranty = warrantyChoice.equals("1") ? "6 months" : "2 years";
                productWarranties.set(index, warranty);
                System.out.println("✅ Warranty updated successfully!");
            }
            
            
            System.out.print("Update the product price? (y) Yes, (n) No ");
            String updatePrice = input.nextLine();
            if (updatePrice.equalsIgnoreCase("y")) {
                boolean validPrice = false;
                while (!validPrice) {
                    try {
                        System.out.print("Enter the new price for " + productNames.get(index) + " >> R ");
                        double newPrice = Double.parseDouble(input.nextLine());
                        if (newPrice >= 0) {
                            productPrices.set(index, newPrice);
                            validPrice = true;
                            System.out.println("✅ Price updated successfully!");
                        } else {
                            System.out.println("ERROR: Price cannot be negative!");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("ERROR: Please enter a valid number!");
                    }
                }
            }
            
            
            System.out.print("Update the stock level? (y) Yes, (n) No ");
            String updateStock = input.nextLine();
            if (updateStock.equalsIgnoreCase("y")) {
                boolean validStock = false;
                while (!validStock) {
                    try {
                        System.out.print("Enter the new stock level >> ");
                        int newStock = Integer.parseInt(input.nextLine());
                        if (newStock >= 0) {
                            productStock.set(index, newStock);
                            validStock = true;
                            System.out.println("✅ Stock level updated successfully!");
                        } else {
                            System.out.println("ERROR: Stock cannot be negative!");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("ERROR: Please enter a valid number!");
                    }
                }
            }
            
            System.out.println("\n✅ Product details has been updated successfully!!!");
        } else {
            System.out.println("\n❌ Product not found!");
        }
        System.out.println("========================================");
    }
    
    
    public void DeleteProduct(Scanner input) {
        System.out.println("\n========================================");
        System.out.println("        DELETE A PRODUCT");
        System.out.println("========================================");
        
        System.out.print("Please enter the product code to delete: ");
        String deleteCode = input.nextLine();
        
        int index = productCodes.indexOf(deleteCode);
        
        if (index != -1) {
            System.out.println("Product found: " + productNames.get(index));
            System.out.print("Are you sure you want to delete this product? (y/n): ");
            String confirm = input.nextLine();
            
            if (confirm.equalsIgnoreCase("y")) {
                productCodes.remove(index);
                productNames.remove(index);
                productCategories.remove(index);
                productWarranties.remove(index);
                productPrices.remove(index);
                productStock.remove(index);
                productSuppliers.remove(index);
                System.out.println("\n✅ Product deleted successfully!");
            } else {
                System.out.println("\n❌ Deletion cancelled.");
            }
        } else {
            System.out.println("\n❌ Product not found!");
        }
        System.out.println("========================================");
    }
    
   
    public void PrintReport() {
        System.out.println("\n========================================");
        System.out.println("           PRODUCT REPORT");
        System.out.println("========================================");
        
        int productCount = productCodes.size();
        
        if (productCount == 0) {
            System.out.println("No products in the system yet!");
            return;
        }
        
        double totalValue = 0;
        
        for (int i = 0; i < productCount; i++) {
            System.out.println("\n---------- PRODUCT " + (i + 1) + " ----------");
            System.out.println("PRODUCT CODE: " + productCodes.get(i));
            System.out.println("PRODUCT NAME: " + productNames.get(i));
            System.out.println("PRODUCT CATEGORY: " + productCategories.get(i));
            System.out.println("PRODUCT WARRANTY: " + productWarranties.get(i));
            System.out.println("PRODUCT PRICE: R " + productPrices.get(i));
            System.out.println("PRODUCT STOCK LEVELS: " + productStock.get(i));
            System.out.println("PRODUCT SUPPLIER: " + productSuppliers.get(i));
            
            totalValue += productPrices.get(i);
        }
        
        System.out.println("\n========================================");
        System.out.println("           REPORT SUMMARY");
        System.out.println("========================================");
        System.out.println("TOTAL PRODUCT COUNT: " + productCount);
        System.out.println("TOTAL PRODUCT VALUE: R " + totalValue);
        
        double average = productCount > 0 ? totalValue / productCount : 0;
        System.out.println("AVERAGE PRODUCT VALUE: R " + String.format("%.2f", average));
        System.out.println("========================================");
    }
    
    
    public int getProductCount() {
        return productCodes.size();
    }
}
    

