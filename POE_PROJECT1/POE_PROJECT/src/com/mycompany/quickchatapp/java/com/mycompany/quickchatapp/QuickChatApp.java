package com.mycompany.quickchatapp;

import javax.swing.JOptionPane;

public class QuickChatApp {
    
    public static void main(String[] args) {
        JOptionPane.showMessageDialog(null, "Welcome to QuickChat.");
        
        //Main Menu Loop
        boolean exit = false;
        while (!exit) {
            String menu = "Choose an option:\n"
                    + "1) Send Message\n"
                    + "2) Show recently srent messages (Coming Soon)\n"
                    + "3) Quit"; 
                   
            String input = JOptionPane.showInputDialog(menu);
            
            if (input == null) break;
             
            int choice;
            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Invalid input. Please enter 1,2, or 3.");
                continue;
            }
            switch (choice) {
                case 1:
                    String numMsgStr = JOptionPane.showInputDialog("Enter number of messages to send:");
                    if (numMsgStr == null) break;
                    
                    int numMessages;
                    try {
                        numMessages = Integer.parseInt(numMsgStr);
                    } catch (NumberFormatException e) {
                        JOptionPane.showMessageDialog(null, "Please enter a valid number.");
                        break;
                    }
                    for (int i = 0; i< numMessages; i++) {
                        String recipient = JOptionPane.showInputDialog("Enter recipient number (with international code):");
                        String messageText = JOptionPane.showInputDialog("Enter your message (max 250 characters):");
                        
                        if (recipient == null || messageText == null) {
                                JOptionPane.showMessageDialog(null, "Message cancelled.");
                                continue;
                        }
                        if (messageText.length() > 250) {
                            JOptionPane.showMessageDialog(null, "Message exceeds 20 characters by " + (messageText.length() - 250) + ". Please reduce size.");
                            i--;
                            continue;
                        }
                        Message msg = new Message(recipient, messageText);
                        
                        if ( !msg.checkRecipientCell()) {
                            JOptionPane.showMessageDialog(null, "Cell phone number is incorrectly dormatted or does not contain an international code.");
                            i--;
                            continue;
                        }
                        String result = msg.sendMessage();
                        JOptionPane.showMessageDialog(null, result);
                        
                        if(result.contains("sent")) {
                            String details = "Message ID:" + msg.getMessageID() + "\n"
                                    + "Message Hash: " + msg.getMessageHashValue() + "\n"
                                    + "Recipient: " + msg.getRecipient() + "\n"
                                    + "Message: " + msg.getMessage();
                            JOptionPane.showMessageDialog(null, details);
                        }
                    }
                    JOptionPane.showMessageDialog(null, "Total message sent: " + Message.returnTotallMessages());
                    break;           
                case 2:
                    JOptionPane.showMessageDialog(null, "Coming soon.");
                    break;
                case 3:
                    JOptionPane.showMessageDialog(null, "Exiting QuickChat. Goodbye!");
                    exit = true;
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Invalid option. Choose 1-3.");
                }
            }
        }
}   

            
                
        
        
            

