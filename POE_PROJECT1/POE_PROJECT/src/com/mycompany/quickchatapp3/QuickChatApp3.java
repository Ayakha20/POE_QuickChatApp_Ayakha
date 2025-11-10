package com.mycompany.quickchatapp3;

import java.util.List;
import java.util.Scanner;

public class QuickChatApp3 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        MessageManager manager = new MessageManager();
        
        boolean running = true;
        
        System.out.println("=== Welcome to QuickChatApp ===");
        
        while (running) {
            //Menu
            System.out.println("\nSelect an option:");
            System.out.println("1. Display Sent Message Details");
            System.out.println("2. Display Longest Message");
            System.out.println("3. Search by Message ID");
            System.out.println("4. Search Messages by Recipient");
            System.out.println("5. Delete Message by Hash");
            System.out.println("6. Display Full Report");
            System.out.println("7. Exit");
            
            System.out.println("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            switch (choice) {
                case 1:
                    System.out.println("\n--- Sent Message Detsils ---");
                    manager.displaySentMessageDetails();
                    break;
                case 2:
                    System.out.println("\n--- Longest Message ---");
                    System.out.println(manager.getLongestMessage());
                    break;
                case 3:
                    System.out.println("\nEnter Message ID to search: ");
                    String id = scanner.nextLine();
                    String result = manager.searchByMessageID(id);
                    if (result != null) {
                        System.out.println(result);
                    } else {
                        System.out.println("Message ID not found.");
                    }
                    break;
                case 4:
                  System.out.println("\nEnter recipient number to search: ");
                    String recipient = scanner.nextLine();
                    List<String> results= manager.searchByRecipient(recipient);
                    if (!results.isEmpty()) {
                        System.out.println("Messages found: ");
                        for(String msg : results) {
                            System.out.println("- " + msg);
                        }
                    } else {
                        System.out.println("No messages found for this recipient.");
                    }
                    break;  
                case 5:
                    System.out.println("\nEbter message hash to delete: ");
                    String hash = scanner.nextLine();
                    System.out.println(manager.deleteByHash(hash));
                    break;
                case 6:
                    System.out.println("\n--- Full Message Report ---");
                    manager.displayReport();
                    break;
                case 7:
                    System.out.println("Exiting QuickChatApp. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
